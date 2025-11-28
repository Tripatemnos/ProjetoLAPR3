package ESINF.Tree;

import java.util.ArrayList;
import java.util.List;

public class BST <K extends Comparable<K>, V> {
    BSTNode<K,V> root = null;

    public BST(){
    }

    public void insert(BSTNode<K,V> node){
        if (root == null) {
            root = node;
            return;
        }

        insert(root, node);
    }

    private void insert(BSTNode<K,V> node, BSTNode<K,V> newNode) {
        if (newNode.getKey().equals(node.getKey())){
            node.setValue(newNode.getValue());
        } else if (newNode.getKey().compareTo(node.getKey()) > 0){
            if (node.getRight() == null){
                node.setRight(newNode);
            }else{
                insert(node.getRight(), newNode);
            }
        }else{
            if (node.getLeft() == null){
                node.setLeft(newNode);
            }else{
                insert(node.getLeft(), newNode);
            }
        }
    }

    public V find(K key){
        return find(root, key);
    }

    private V find(BSTNode<K, V> node, K key) {
        if (node == null){
            return null;
        }
        if (node.getKey().equals(key)){
            return node.getValue();
        }
        if (key.compareTo(node.getKey()) >0 ){
            return find(node.getRight(), key);
        } else {
            return find(node.getLeft(), key);
        }
    }

    public List<V> list() {
        List<V> list = new ArrayList<>();
        inOrder(root, list);
        return list;
    }

    private void inOrder(BSTNode<K,V> node, List<V> list) {
        if (node==null)
            return;

        inOrder(node.getLeft(), list);
        list.add(node.getValue());
        inOrder(node.getRight(), list);
    }
}
