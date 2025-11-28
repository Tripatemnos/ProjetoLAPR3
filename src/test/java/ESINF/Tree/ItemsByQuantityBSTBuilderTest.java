package ESINF.Tree;

import ESINF.domain.Item;
import ESINF.domain.ItemDetails;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItemsByQuantityBSTBuilderTest {

    List<ItemDetails> items;
    @BeforeEach
    void setup(){
        items = new ArrayList<>();
        items.add(new ItemDetails(new Item(1, "wood"), 10, null));
        items.add(new ItemDetails(new Item(2, "metal"), 20, null));
        items.add(new ItemDetails(new Item(3, "plastic"), 30, null));
        items.add(new ItemDetails(new Item(4, "bolt"), 10, null));
        items.add(new ItemDetails(new Item(5, "nut"), 20, null));
    }

    @Test
    void testBuildBST() {
        ItemsByQuantityBSTBuilder.buildBST(items);
        BST<Double, List<ItemDetails>> bst = ItemsByQuantityBSTBuilder.itemsByQuantityBST;

        List<ItemDetails> itemFound = bst.find(30.0);
        assertEquals(1, itemFound.size());
        assertEquals("plastic", itemFound.get(0).getItem().getItemName());

        itemFound = bst.find(10.0);
        assertEquals(2, itemFound.size());
        List<String> names = new ArrayList<>();
        itemFound.forEach(i -> names.add(i.getItem().getItemName()));
        assertTrue(names.contains("wood"));
        assertTrue(names.contains("bolt"));
    }
}