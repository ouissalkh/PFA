package ma.optitime.backend.mapper;

import ma.optitime.backend.dto.request.GroupRequest;
import ma.optitime.backend.dto.request.GroupUpdateRequest;
import ma.optitime.backend.dto.response.GroupResponse;
import ma.optitime.backend.entity.Group;
import ma.optitime.backend.entity.Major;
import org.springframework.stereotype.Component;

@Component
public class GroupMapper {

    public Group toEntity(GroupUpdateRequest request, Major major, Group parent) {
        if (request == null) return null;

        Group group = new Group();
        group.setName(request.name());
        group.setSize(request.size());
        group.setMajor(major);
        group.setParentGroup(parent);
        return group;
    }

//    public void updateEntity(Group group, GroupRequest request, Major major, Group parent) {
//        if (group == null || request == null) return;
//
//        group.setName(request.name());
//        group.setSize(request.size());
//        group.setMajor(major);
//        group.setParentGroup(parent);
//    }


    public GroupResponse toResponse(Group group) {
        if (group == null) return null;

        return new GroupResponse(
                group.getId(),
                group.getName(),
                group.getSize(),
                group.getMajor() != null ? group.getMajor().getName() : null,
                group.getParentGroup() != null ? group.getParentGroup().getName() : null,
                group.getCreatedAt(),
                group.getUpdatedAt()
        );
    }
}