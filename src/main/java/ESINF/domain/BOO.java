package ESINF.domain;

import java.util.Arrays;
import java.util.List;

public class BOO {

    public int operationId;
    public int itemID;
    public int itemQuantity;
    public List<Integer> operation;
    public List<Integer> operationQuantity;
    public List<Integer> nextItemID;
    public List<Double> nextItemQuantity;

    public BOO(int operationId, int itemID, int itemQuantity, List<Integer> operation, List<Integer> operationQuantity, List<Integer> nextItemID, List<Double> nextItemQuantity) {
        this.operationId = operationId;
        this.itemID = itemID;
        this.itemQuantity = itemQuantity;
        this.operation = operation;
        this.operationQuantity = operationQuantity;
        this.nextItemID = nextItemID;
        this.nextItemQuantity = nextItemQuantity;
    }

    public int getOperationId() {
        return operationId;
    }

    public void setOperationId(int operationId) {
        this.operationId = operationId;
    }

    public int getItemID() {
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public List<Integer> getOperation() {
        return operation;
    }

    public void setOperation(List<Integer> operation) {
        this.operation = operation;
    }

    public List<Integer> getOperationQuantity() {
        return operationQuantity;
    }

    public void setOperationQuantity(List<Integer> operationQuantity) {
        this.operationQuantity = operationQuantity;
    }

    public List<Integer> getNextItemID() {
        return nextItemID;
    }

    public void setNextItemID(List<Integer> nextItemID) {
        this.nextItemID = nextItemID;
    }

    public List<Double> getNextItemQuantity() {
        return nextItemQuantity;
    }
    public Double getNextItemQuantity(int nextItemID) {
        return nextItemQuantity.get(nextItemID);
    }

    public void setNextItemQuantity(List<Double> nextItemQuantity) {
        this.nextItemQuantity = nextItemQuantity;
    }




    @Override
    public String toString() {
        return "BOO{" +
                "operationId=" + operationId +
                ", itemID=" + itemID +
                ", itemQuantity=" + itemQuantity +
                ", operation=" + operation +
                ", operationQuantity=" + operationQuantity +
                ", nextItemID=" + nextItemID +
                ", nextItemQuantity=" + nextItemQuantity +
                '}';
    }

    public static void printBOOList(List<BOO> booList) {
        for (BOO boo : booList) {
            System.out.println(boo);
        }
    }

}
