package models;

public abstract class InventoryItem {
    protected int id;
    protected String name;
    protected boolean available = true;

    public InventoryItem(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
