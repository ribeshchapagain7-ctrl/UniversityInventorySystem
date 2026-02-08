package models;

import java.util.ArrayList;
import java.util.List;

public class StaffMember {
    private int id;
    private String name;
    private List<InventoryItem> assignedItems = new ArrayList<>();

    public StaffMember(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public List<InventoryItem> getAssignedItems() {
        return assignedItems;
    }
}
