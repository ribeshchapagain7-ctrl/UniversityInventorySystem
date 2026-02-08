package managers;

import models.*;

import java.util.List;

public class InventoryReports {

    private List<InventoryItem> items;

    public InventoryReports(List<InventoryItem> items) {
        this.items = items;
    }

    public InventoryReports(InventoryItem[] inventory, StaffMember[] staffList) {
		// TODO Auto-generated constructor stub
	}

	public void generateInventoryReport() {
        for (int i = 0; i < items.size(); i++) {
            InventoryItem item = items.get(i);
            System.out.println(item.getId() + " - " + item.getName() +
                    " - " + (item.isAvailable() ? "Available" : "Assigned"));
        }
    }

    public void findExpiredWarranties() {
        int i = 0;
        while (i < items.size()) {
            if (items.get(i) instanceof Equipment) {
                Equipment e = (Equipment) items.get(i);
                if (e.getWarrantyMonths() == 0) {
                    System.out.println("Expired: " + e.getName());
                }
            }
            i++;
        }
    }

    public void displayAssignmentsByDepartment(List<StaffMember> staff) {
        for (StaffMember s : staff) {
            System.out.println("Staff: " + s.getName());
            for (InventoryItem item : s.getAssignedItems()) {
                System.out.println("  - " + item.getName());
            }
        }
    }

    public void calculateUtilisationRate() {
        int assigned = 0;
        for (InventoryItem item : items) {
            if (!item.isAvailable()) {
                assigned++;
            }
        }
        System.out.println("Utilisation Rate: " +
                (assigned * 100.0 / items.size()) + "%");
    }

    public void generateMaintenanceSchedule() {
        int i = 0;
        do {
            System.out.println("Maintenance check week " + (i + 1));
            i++;
        } while (i < 3);
    }
}
