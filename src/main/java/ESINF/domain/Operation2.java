package ESINF.domain;

public class Operation2 {

    public int operationId;

    public String operationName;
    public double quantity;

    public Operation2(int operationId, String operationName,double quantity) {
        this.operationId = operationId;
        this.operationName = operationName;
        this.quantity = quantity;
    }

    public int getOperationId() {
        return operationId;
    }

    public void setOperationId(int operationId) {
        this.operationId = operationId;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
    @Override
    public String toString() {
        return "Operation " +
                "operationId: " + operationId +
                ", operationName: " + operationName
                + ", quantity: " + quantity;
    }
}
