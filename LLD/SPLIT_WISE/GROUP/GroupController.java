package LLD.SPLIT_WISE.GROUP;


import java.util.HashMap;
import java.util.Map;
import LLD.SPLIT_WISE.USER.User;

public class GroupController {

    private final Map<String, Group> groups = new HashMap<>();

    // Create a new group
    public Group createGroup(String groupId) {
        groups.putIfAbsent(groupId, new Group(groupId));
        return groups.get(groupId);
    }

    // Add user to group
    public void addUserToGroup(String groupId, User user) {
        Group group = groups.get(groupId);
        if (group == null) {
            throw new RuntimeException("Group not found");
        }
        group.addMember(user);
    }

    // Get group by id
    public Group getGroup(String groupId) {
        return groups.get(groupId);
    }

    // Get all groups
    public Map<String, Group> getAllGroups() {
        return groups;
    }
}
