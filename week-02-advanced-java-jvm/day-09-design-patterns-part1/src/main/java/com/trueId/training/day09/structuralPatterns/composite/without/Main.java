package com.trueId.training.day09.structuralPatterns.composite.without;

class FileItem {
    int size;
    FileItem(int size) { this.size = size; }
}

class FolderItem {
    java.util.List<FileItem> files = new java.util.ArrayList<>();
    int totalSize() {
        int sum = 0;
        for (FileItem f : files) sum += f.size;
        return sum;
    }
}

public class Main {
    public static void main(String[] args) {
        FileItem f = new FileItem(10);
        FolderItem folder = new FolderItem();
        folder.files.add(f);
        System.out.println(f.size + ", " + folder.totalSize()); // different methods
    }
}