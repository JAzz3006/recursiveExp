package org.example;
import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String[] args){

        TreeNode root = StructureGenerator.generate(4);
        Long sum = new ForkJoinPool().invoke(new NodeValueSumCalculator(root));
        System.out.println(sum);
        Visualiser.printStructure1(root, "", true);
//        Visualiser.simpleDottedPrint(root,"");
//        FileSaver.saveIntoFile(root);
    }

}