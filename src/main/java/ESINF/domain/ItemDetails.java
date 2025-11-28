package ESINF.domain;

public class ItemDetails {
    private final Item item;
    private final double quantity;
    private final Operation parent;
    public ItemDetails(Item item, double quantity, Operation parent) {
        this.item = item;
        this.quantity = quantity;
        this.parent = parent;
    }

    public Item getItem() {
        return item;
    }

    public double getQuantity() {
        return quantity;
    }

    public Operation getParent() {
        return parent;
    }
}

