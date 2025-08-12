package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TreeNode implements Node{
    private final Long value;
    private List<Node> children = new ArrayList<>();

    public TreeNode (Long value){
        this.value = value;
    }

    public boolean addChild(Node node){
        if (node == null) return false;
        return children.add(node);
    }

    @Override
    public Collection<Node> getChildren() {
        return children;
    }

    @Override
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
