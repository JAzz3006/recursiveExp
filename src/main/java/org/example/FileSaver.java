package org.example;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.List;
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
            recursiveWriteIterator(root, writer, "", true);
        }catch (IOException e){
            System.out.println("Error while creating a file " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void recursiveWrite(TreeNode node, BufferedWriter writer, String indent, boolean isLast){
        try {
            writer.write(indent + (isLast ? "└──" : "├──") + node);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error writing into file " + e.getMessage());
        }
        List<TreeNode> current = node.getChildren();
        for (int i = 0; i < current.size(); i++){
            boolean last = (i == current.size() - 1);
            recursiveWrite(current.get(i), writer, indent + (isLast ? "    " : "│   "), last);
        }
    }

    public static void recursiveWriteIterator(TreeNode node, BufferedWriter writer, String indent, boolean isLast){
        try {
            writer.write(indent + (isLast ? "└──" : "├──") + node);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error writing into file " + e.getMessage());
        }
        Iterator<TreeNode> iterator = node.getChildren().iterator();
        while (iterator.hasNext()){
            TreeNode child = iterator.next();
            boolean last = !iterator.hasNext();
            recursiveWrite(child, writer, indent + (isLast ? "    " : "│   "), last);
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
