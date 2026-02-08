package models;

public class Furniture extends InventoryItem {

    private String type;

    public Furniture(int id, String name, String type) {
        super(id, name);
        this.type = type;
    }

    public String getType() { return type; }
}
