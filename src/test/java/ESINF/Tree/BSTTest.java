package ESINF.Tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BSTTest {
    BST<String,String> bst;

    @BeforeEach
    void setup(){
        bst = new BST<>();
        bst.insert(new BSTNode<>("k","K"));
        bst.insert(new BSTNode<>("j","J"));
        bst.insert(new BSTNode<>("z","Z"));
        bst.insert(new BSTNode<>("r","R"));
        bst.insert(new BSTNode<>("u","U"));
    }

    @Test
    void testfind() {
        assertEquals("Z", bst.find("z"));
        assertEquals("R", bst.find("r"));
        assertEquals(null, bst.find("a"));
    }

    @Test
    void testList() {
        List<String> expected = List.of("J", "K", "R","U","Z");
        assertIterableEquals(expected, bst.list());

        bst.insert(new BSTNode<>("a", "A"));
        expected = List.of("A", "J", "K", "R","U","Z");
        assertIterableEquals(expected, bst.list());
    }
}