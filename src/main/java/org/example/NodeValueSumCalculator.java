package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RecursiveTask;

public class NodeValueSumCalculator extends RecursiveTask<Long> {
    private TreeNode node;

    public NodeValueSumCalculator (TreeNode node){
        this.node = node;
    }
    @Override
    protected Long compute() {
        long sum = node.getValue();
        List<NodeValueSumCalculator> taskList = new ArrayList<>();
        for (TreeNode child : node.getChildren()){
            NodeValueSumCalculator task = new NodeValueSumCalculator(child);
            task.fork();
            taskList.add(task);
        }
        for (NodeValueSumCalculator task : taskList){
            sum += task.join();
        }
        return sum;
    }
}
