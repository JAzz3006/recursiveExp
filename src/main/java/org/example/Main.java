package org.example;
import java.util.ArrayList;
import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String[] args) {
        Node root = StructureGenerator.generateStructure(4);
        Long sum = new ForkJoinPool().invoke(new NodeValueSumCalculator(root));
        System.out.println(sum);
        Visualiser.printStructure1(root, "", true);
    }
}