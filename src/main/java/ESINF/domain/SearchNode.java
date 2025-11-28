package ESINF.domain;

import ESINF.Tree.TreeNode;

public class SearchNode {
    private final TreeNode node;
    private final Operation parent;

    public SearchNode(TreeNode node, Operation parent) {
        this.node = node;
        this.parent = parent;
    }

    public TreeNode getNode() {
        return node;
    }

    public Operation getParent() {
        return parent;
    }
}
