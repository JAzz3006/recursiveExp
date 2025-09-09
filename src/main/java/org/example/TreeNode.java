package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TreeNode{
    private final Long value;
    private List<TreeNode> children = new ArrayList<>();

    public TreeNode (Long value){
        this.value = value;
    }

    public boolean addChild(TreeNode node){
        if (node == null) return false;
        return children.add(node);
    }

    public Collection<TreeNode> getChildren() {
        return children;
    }

    public Long getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "value=" + value  +
                '}';
    }
}
