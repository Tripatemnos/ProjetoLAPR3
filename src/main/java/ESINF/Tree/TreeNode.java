package ESINF.Tree;

import ESINF.domain.QualityCheck;

import java.util.ArrayList;
import java.util.List;

public class TreeNode {
    private String name;
    private double quantity;
    private List<TreeNode> children;
    private QualityCheck qualityCheck;

    public TreeNode(String name, double quantity) {
        this.name = name;
        this.quantity = quantity;
        this.children = new ArrayList<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setChildren(List<TreeNode> children) {
        this.children = children;
    }

    public String getName() {
        return name;
    }

    public Double getQuantity() {
        return quantity;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    public void addChild(TreeNode child) {
        this.children.add(child);
    }

    public QualityCheck getQualityCheck() {
        return qualityCheck;
    }

    public void setQualityCheck(QualityCheck qualityCheck) {
        this.qualityCheck = qualityCheck;
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "name='" + name + '\'' +
                ", quantity=" + quantity +
                ", children=" + children +
                ", qualityCheck=" + qualityCheck +
                '}';
    }
}
