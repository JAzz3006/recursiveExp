package org.example;
import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String[] args){

//        TreeNode root = StructureGenerator.generate(4);
//        Long sum = new ForkJoinPool().invoke(new NodeValueSumCalculator(root));
//        System.out.println(sum);
//        Visualiser.printStructure1(root, "", true);
////        Visualiser.simpleDottedPrint(root,"");
//        FileSaver.saveIntoFile(root);
        String oneMoreString = "http://www.defenceimagery.mod.uk/fotoweb/archives/5046-all news - stock/purged/archpurged/raf/2018/june/135eaw-official-20180427-0008-0331.jpg";
        System.out.println(oneMoreString.replaceAll(" ", "%20"));
    }

}