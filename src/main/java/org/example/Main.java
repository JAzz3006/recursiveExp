package org.example;

import java.util.concurrent.ForkJoinPool;
import java.util.stream.Stream;

public class Main {
    public static final long MAX_FAMILY = 5;
    public static final Long MAX_VALUE = 1000L;



    public static void main(String[] args) {
        Node root = structureGenerator(5);
        Long sum = new ForkJoinPool().invoke(new NodeValueSumCalculator(root));
        System.out.println(sum);
        root.getChildren().forEach(System.out::println);
    }

    public static TreeNode structureGenerator(int depth){
        if (depth <= 0) throw new IllegalArgumentException("Нулевая глубина не допускается");
        TreeNode root = new TreeNode(getRandomLong(MAX_VALUE));
        addChildren(root, depth);
        return root;
    }

    public static void addChildren (TreeNode treeNode, int depth){
        if (depth > 0){
            Stream.generate( () -> new TreeNode(getRandomLong(MAX_VALUE)) )
                    .limit(getRandomLong(MAX_FAMILY))
                    .forEach(treeNode::addChild);
            treeNode.getChildren().forEach(node -> addChildren((TreeNode) node, depth - 1 ));
        }
    }

    public static Long getRandomLong(Long limit){
        return Math.round(Math.random() * limit);
    }

}