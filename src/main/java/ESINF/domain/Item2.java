package ESINF.domain;

/**
 * Represents an item with an ID, priority, and a list of operations.
 * Each item has an entry time and tracks the current operation in the list of operations.
 */
public class Item2 {

    public int itemId;

    public String itemName;

    public double quantity;

    public Item2(int itemId, String itemName, double quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Item " +
                "itemId: " + itemId +
                ", itemName: '" + itemName
                + ", quantity: " + quantity;
    }
}
