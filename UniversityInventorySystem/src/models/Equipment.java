package models;

public class Equipment extends InventoryItem {

    private String category;
    private int warrantyMonths;

    public Equipment(int id, String name, String category, int warrantyMonths) {
        super(id, name);
        this.category = category;
        this.warrantyMonths = warrantyMonths;
    }

    public String getCategory() { return category; }
    public int getWarrantyMonths() { return warrantyMonths; }
}
