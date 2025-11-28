
package ESINF.domain;

import java.util.Arrays;
import java.util.List;

public class BOO2 {

    public Operation2 operation;
    public Item2 itemID;
    public List<Operation2> operations;
    public List<Item2> itens;

    public BOO2(Operation2 operation, Item2 itemID, List<Operation2> operations, List<Item2> itens) {
        this.operation = operation;
        this.itemID = itemID;
        this.operations = operations;
        this.itens = itens;
    }

    public Operation2 getOperation() {
        return operation;
    }

    public void setOperation(Operation2 operation) {
        this.operation = operation;
    }

    public Item2 getItemID() {
        return itemID;
    }

    public void setItemID(Item2 itemID) {
        this.itemID = itemID;
    }

    public List<Operation2> getOperations() {
        return operations;
    }

    public void setOperations(List<Operation2> operations) {
        this.operations = operations;
    }

    public List<Item2> getItens() {
        return itens;
    }

    public void setItens(List<Item2> itens) {
        this.itens = itens;
    }

    public static void printBOOList(List<BOO> booList) {
        for (BOO boo : booList) {
            System.out.println(boo);
        }
    }

}
