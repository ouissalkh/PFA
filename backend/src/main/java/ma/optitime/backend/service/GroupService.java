package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.AuditLogRequest;
import ma.optitime.backend.dto.request.GroupUpdateRequest;
import ma.optitime.backend.dto.response.GroupResponse;
import ma.optitime.backend.entity.Group;
import ma.optitime.backend.entity.Major;

import ma.optitime.backend.exception.DuplicateGroupException;
import ma.optitime.backend.exception.GroupNotFoundException;
import ma.optitime.backend.exception.InvalidGroupSizeException;
import ma.optitime.backend.exception.MajorNotFoundException;
import ma.optitime.backend.mapper.GroupMapper;
import ma.optitime.backend.repository.GroupRepository;
import ma.optitime.backend.repository.MajorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService implements IGroupService {

    private final GroupRepository groupRepository;
    private final MajorRepository majorRepository;
    private final GroupMapper groupMapper;
    private final IAuditLogService auditLogService;
    //private final RoomRepository roomRepository;



    //Retrieves all groups and maps them to Response DTOs.
    @Override
    public List<GroupResponse> getAllGroups() {
        return groupRepository.findAll()
                .stream()
                .map(groupMapper::toResponse)
                .toList();
    }

    //Retrieves a single group by its ID.
    @Override
    public GroupResponse getGroupById(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new GroupNotFoundException("Group not found with id: " + id));
        return groupMapper.toResponse(group);
    }


    //Creates a new group.
    //Validates if the Major exists and links a parent group if provided.

    @Transactional
    @Override
    public GroupResponse createGroup(GroupUpdateRequest request) {
        if (groupRepository.existsByName(request.name())) {
            throw new DuplicateGroupException("with name", request.name());
        }
        Major major = majorRepository.findById(request.majorId())
                .orElseThrow(() -> new MajorNotFoundException(request.majorId()));
        Group parent = resolveParent(request.parentId());

        if (parent != null && request.size() > parent.getSize()) {
            throw new InvalidGroupSizeException(request.size(), parent.getSize());
        }
        Group saved = groupRepository.save(groupMapper.toEntity(request, major, parent));
        GroupResponse response = groupMapper.toResponse(saved);
        auditLogService.createLog(new AuditLogRequest(1L, "CREATE", "Group", "Création: " + request.name()));
        return response;
    }

    @Transactional
    @Override
    public GroupResponse updateGroup(Long id, GroupUpdateRequest request) {
        Group existing = groupRepository.findById(id)
                .orElseThrow(() -> new GroupNotFoundException(id));

        if (request.name() != null) {
            if (!existing.getName().equals(request.name()) &&
                    groupRepository.existsByName(request.name())) {
                throw new DuplicateGroupException("with name", request.name());
            }
            existing.setName(request.name());
        }

        if (request.size() != null) {
            existing.setSize(request.size());
        }

        if (request.majorId() != null) {
            Major major = majorRepository.findById(request.majorId())
                    .orElseThrow(() -> new MajorNotFoundException(request.majorId()));
            existing.setMajor(major);
        }

        if (request.parentId() != null) {
            Group parent = resolveParent(request.parentId());
            int currentSize = request.size() != null ? request.size() : existing.getSize();
            if (currentSize > parent.getSize()) {
                throw new InvalidGroupSizeException(currentSize, parent.getSize());
            }
            existing.setParentGroup(parent);
        }

        GroupResponse response = groupMapper.toResponse(groupRepository.save(existing));
        auditLogService.createLog(new AuditLogRequest(1L, "UPDATE", "Group", "Mise à jour ID: " + id));
        return response;
    }
    //Deletes a group by ID.
    @Transactional
    @Override
    public void deleteGroup(Long id) {
        if (!groupRepository.existsById(id)) {
            throw new GroupNotFoundException(id);
        }
        groupRepository.deleteById(id);
        auditLogService.createLog(new AuditLogRequest(1L, "DELETE", "Group", "Suppression ID: " + id));

    }

    private Group resolveParent(Long parentId) {
        if (parentId == null) return null;
        return groupRepository.findById(parentId)
                .orElseThrow(() -> new GroupNotFoundException("Parent group not found with ID: " + parentId));
    }




}