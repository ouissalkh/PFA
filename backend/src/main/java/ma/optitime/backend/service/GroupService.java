package ma.optitime.backend.service;

import lombok.RequiredArgsConstructor;
import ma.optitime.backend.dto.request.GroupRequest;
import ma.optitime.backend.dto.response.GroupResponse;
import ma.optitime.backend.entity.Group;
import ma.optitime.backend.entity.Major;
import ma.optitime.backend.exception.GroupNotFoundException;
import ma.optitime.backend.mapper.GroupMapper;
import ma.optitime.backend.repository.GroupRepository;
import ma.optitime.backend.repository.MajorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupService implements IGroupService {

    private final GroupRepository groupRepository;
    private final MajorRepository majorRepository;
    private final GroupMapper groupMapper;
    private final IGroupService iGroupService;


    //Retrieves all groups and maps them to Response DTOs.
    @Override
    public List<GroupResponse> getAllGroups() {
        return groupRepository.findAll()
                .stream()
                .map(groupMapper::toResponse)
                .collect(Collectors.toList());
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
    public GroupResponse createGroup(GroupRequest request) {
        // Check if group name already exists to avoid duplicates
        if (groupRepository.existsByName(request.name())) {
            throw new RuntimeException("Group name '" + request.name() + "' already exists");
        }

        // Fetch the Major (Field) - using the name "Major" as per your Group entity
        Major major = majorRepository.findById(request.majorId())
                .orElseThrow(() -> new RuntimeException("Major not found with id: " + request.majorId()));

        // Build the new Group entity
        Group group = Group.builder()
                .name(request.name())
                .size(request.size())
                .major(major)
                .build();

        // Handle recursive parent relationship
        if (request.parentId() != null) {
            Group parent = groupRepository.findById(request.parentId())
                    .orElseThrow(() -> new GroupNotFoundException("Parent group not found with id: " + request.parentId()));
            group.setParentGroup(parent);
        }

        Group savedGroup = groupRepository.save(group);
        return groupMapper.toResponse(savedGroup);
    }

    //Updates an existing group.
    @Override
    @Transactional
    public GroupResponse updateGroup(Long id, GroupRequest request) {
        Group existingGroup = groupRepository.findById(id)
                .orElseThrow(() -> new GroupNotFoundException("Group not found with id: " + id));

        Major major = majorRepository.findById(request.majorId())
                .orElseThrow(() -> new RuntimeException("Major not found with id: " + request.majorId()));

        existingGroup.setName(request.name());
        existingGroup.setSize(request.size());
        existingGroup.setMajor(major);

        if (request.parentId() != null) {
            Group parent = groupRepository.findById(request.parentId())
                    .orElseThrow(() -> new GroupNotFoundException("Parent group not found with id: " + request.parentId()));
            existingGroup.setParentGroup(parent);
        } else {
            existingGroup.setParentGroup(null);
        }

        return groupMapper.toResponse(groupRepository.save(existingGroup));
    }

    //Deletes a group by ID.
    @Transactional
    @Override
    public void deleteGroup(Long id) {
        if (!groupRepository.existsById(id)) {
            throw new GroupNotFoundException("Cannot delete. Group not found with id: " + id);
        }
        groupRepository.deleteById(id);
    }

}