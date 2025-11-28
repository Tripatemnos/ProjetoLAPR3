package ESINF.Tree;

import ESINF.domain.Item;
import ESINF.domain.ItemDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ItemsByQuantityBSTBuilder {
    public static BST<Double, List<ItemDetails>> itemsByQuantityBST = null;
    public static void buildBST(Collection<ItemDetails> items) {
        itemsByQuantityBST = new BST<>();

        for(ItemDetails itemDetails: items){
            List<ItemDetails> qty = itemsByQuantityBST.find(itemDetails.getQuantity());
            if (qty==null){
                itemsByQuantityBST.insert(new BSTNode<>(itemDetails.getQuantity(), new ArrayList(List.of(itemDetails))));
            }else{
                qty.add(itemDetails);
            }
        }
    }

    public static void displayBST(String order) {
        List<List<ItemDetails>> list = itemsByQuantityBST.list();
        List<ItemDetails> sortedList = new ArrayList<>();
        for(List<ItemDetails> l: list){
            sortedList.addAll(l);
        }
        if (order.equals("Descending"))
            Collections.reverse(sortedList);

        for(ItemDetails itemDetails: sortedList){
            System.out.println(itemDetails.getItem().itemName + ": " + itemDetails.getQuantity());
        }
    }
}
