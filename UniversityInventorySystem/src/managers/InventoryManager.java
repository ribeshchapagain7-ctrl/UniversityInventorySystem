package managers;

import models.*;
import exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {

    private List<InventoryItem> inventory = new ArrayList<>();
    private List<StaffMember> staffMembers = new ArrayList<>();

    public void addInventoryItem(InventoryItem item) {
        inventory.add(item);
    }

    public void addStaffMember(StaffMember staff) {
        staffMembers.add(staff);
    }

    public List<InventoryItem> getInventory() {
        return inventory;
    }

    public void assignEquipment(StaffMember staff, Equipment equipment)
            throws AssignmentLimitExceededException, EquipmentNotAvailableException {

        if (!equipment.isAvailable()) {
            throw new EquipmentNotAvailableException("Equipment not available");
        } else if (staff.getAssignedItems().size() >= 2) {
            throw new AssignmentLimitExceededException("Assignment limit reached");
        } else {
            equipment.setAvailable(false);
            staff.getAssignedItems().add(equipment);
        }
    }

    public void returnEquipment(StaffMember staff, int itemId) {
        for (InventoryItem item : staff.getAssignedItems()) {
            if (item.getId() == itemId) {
                item.setAvailable(true);
                staff.getAssignedItems().remove(item);
                break;
            }
        }
    }

    public double calculateMaintenanceFee(Equipment equipment, int daysOverdue) {
        switch (equipment.getCategory()) {
            case "IT":
                return daysOverdue * 5.0;
            case "Lab":
                return daysOverdue * 10.0;
            default:
                return daysOverdue * 3.0;
        }
    }

    // Overloaded search methods
    public void searchEquipment(String name) {
        for (InventoryItem item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                System.out.println(item.getName());
            }
        }
    }

    public void searchEquipment(String category, boolean availableOnly) {
        for (InventoryItem item : inventory) {
            if (item instanceof Equipment) {
                Equipment eq = (Equipment) item;
                if (eq.getCategory().equalsIgnoreCase(category)
                        && (!availableOnly || eq.isAvailable())) {
                    System.out.println(eq.getName());
                }
            }
        }
    }

    public void searchEquipment(int minWarranty, int maxWarranty) {
        for (InventoryItem item : inventory) {
            if (item instanceof Equipment) {
                Equipment eq = (Equipment) item;
                if (eq.getWarrantyMonths() >= minWarranty
                        && eq.getWarrantyMonths() <= maxWarranty) {
                    System.out.println(eq.getName());
                }
            }
        }
    }
}
