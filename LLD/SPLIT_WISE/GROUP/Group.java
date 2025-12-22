package LLD.SPLIT_WISE.GROUP;

import java.util.HashSet;
import java.util.Set;
import LLD.SPLIT_WISE.USER.User;

public class Group {

    private final String id;
    private final Set<User> members = new HashSet<>();

    public Group(String id) {
        this.id = id;
    }

    public void addMember(User user) {
        members.add(user);
    }

    public Set<User> getMembers() {
        return members;
    }

    public String getId() {
        return id;
    }
}
