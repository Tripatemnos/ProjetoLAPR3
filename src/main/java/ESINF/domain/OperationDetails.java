package ESINF.domain;

public class OperationDetails {
    private final Operation operation;
    private final double quantity;
    private final Operation parent;

    public OperationDetails(Operation operation, double quantity, Operation parent) {
        this.operation = operation;
        this.quantity = quantity;
        this.parent = parent;
    }

    public Operation getOperation() {
        return operation;
    }

    public double getQuantity() {
        return quantity;
    }

    public Operation getParent() {
        return parent;
    }
}
