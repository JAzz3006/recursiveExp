package org.example;

import java.util.ArrayList;

public class Visualiser {
    public static void printStructure(Node root, String indent){
        System.out.println(indent + root);
        if (root.getChildren().isEmpty()) return;
        root.getChildren().forEach(node -> printStructure(node, " " + indent));
    }

    public static void printStructure1(Node node, String indent, boolean isLast){
        System.out.println( indent + (isLast ? "└──" : "├──") + node );

        ArrayList<Node> children = (ArrayList<Node>) node.getChildren();
        for (int i = 0; i < children.size(); i++){
            boolean last = (i == children.size() - 1);
            printStructure1(children.get(i), indent + (isLast ? "    " : "│   "), last);
        }
    }

}
