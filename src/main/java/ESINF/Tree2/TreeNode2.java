package ESINF.Tree2;
import java.util.ArrayList;
import java.util.List;

// Classe que representa um nó da árvore genérica
public class TreeNode2<T> {
    public T data;
    public List<TreeNode2<T>> children;

    public TreeNode2(T data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    public void addChild(TreeNode2<T> child) {
        children.add(child);
    }

    public void removeChild(TreeNode2<T> child) {
        children.remove(child);
    }

    public void printTree(String prefix) {
        System.out.println(prefix + data);
        for (TreeNode2<T> child : children) {
            child.printTree(prefix + "--");
        }
    }
}

