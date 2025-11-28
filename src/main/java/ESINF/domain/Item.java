package ESINF.domain;

import com.sun.jdi.event.StepEvent;

import java.util.List;

/**
 * Represents an item with an ID, priority, and a list of operations.
 * Each item has an entry time and tracks the current operation in the list of operations.
 */
public class Item {

    public int itemId;

    public String itemName;

    public Item (int itemId, String itemName) {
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

    @Override
    public String toString() {
        return "Item " +
                "itemId: " + itemId +
                ", itemName: '" + itemName;
    }
}
