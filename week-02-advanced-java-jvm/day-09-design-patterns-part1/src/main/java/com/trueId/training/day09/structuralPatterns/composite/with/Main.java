package com.trueId.training.day09.structuralPatterns.composite.with;

import java.util.*;

interface FileSystemNode {
    int getSize();
}

class FileNode implements FileSystemNode {
    private final int size;
    FileNode(int size) { this.size = size; }
    public int getSize() { return size; }
}

class FolderNode implements FileSystemNode {
    private final List<FileSystemNode> children = new ArrayList<>();

    void add(FileSystemNode node) { children.add(node); }

    public int getSize() {
        int total = 0;
        for (FileSystemNode node : children) {
            total += node.getSize(); // leaf ayina folder ayina same call
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        FileNode f1 = new FileNode(10);
        FileNode f2 = new FileNode(20);
        FolderNode subFolder = new FolderNode();
        subFolder.add(f1);
        subFolder.add(f2);

        System.out.println(f1.getSize());        // 10 (single)
        System.out.println(subFolder.getSize()); // 30 (group)
    }
}