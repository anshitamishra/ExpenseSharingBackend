package models;

import java.util.ArrayList;
import java.util.List;

public class Group {

    public String groupId;
    public String groupName;
    public List<User> users = new ArrayList<>();

    public Group(String groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
    }
}

