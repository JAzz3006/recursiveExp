package org.example;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileSaver {
    public static void saveIntoFile(TreeNode root) {
        Path path = Paths.get(System.getProperty("user.dir"), "output");
        try{
            Files.createDirectories(path);
            path = path.resolve(getFileName());
        }catch (IOException e){
            System.out.println("Cannot create directory " + e.getMessage());
        }catch (InvalidPathException e){
            System.out.println("Illegal character in your file name");
            path = path.resolve(getFileName());
        }
        try(BufferedWriter writer = Files.newBufferedWriter(path)){
            recursiveWrite(root, writer, 0);
        }catch (IOException e){
            System.out.println("Error while creating a file " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void recursiveWrite(TreeNode node, BufferedWriter writer, int depth){
        try {
            writer.write(".".repeat(depth) + node);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing into file " + e.getMessage());
        }
        for (TreeNode n : node.getChildren()){
            recursiveWrite(n, writer, depth + 1);
        }
    }

    public static String getFileName(){
        System.out.println("Enter file name:\n");
        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.nextLine();
        try {
            if (fileName.isBlank()) {
                System.out.println("Illegal filename");
                getFileName();
            }
        }catch (InvalidPathException e){
            System.out.println("Illegal symbol in file name");
            getFileName();
        }
        return fileName;
    }
}
