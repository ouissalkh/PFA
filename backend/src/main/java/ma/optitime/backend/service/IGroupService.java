package ma.optitime.backend.service;

import ma.optitime.backend.dto.request.GroupRequest;
import ma.optitime.backend.dto.request.GroupUpdateRequest;
import ma.optitime.backend.dto.response.GroupResponse;

import java.util.List;

public interface IGroupService {
    List<GroupResponse> getAllGroups();
    GroupResponse getGroupById(Long id);
    GroupResponse createGroup(GroupUpdateRequest groupUpdateRequest);
    GroupResponse updateGroup(Long id , GroupUpdateRequest groupRequest);
    void deleteGroup(Long id);

}

