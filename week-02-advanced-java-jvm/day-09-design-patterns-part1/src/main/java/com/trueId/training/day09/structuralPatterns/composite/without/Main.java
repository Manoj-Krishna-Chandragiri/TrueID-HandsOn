package com.trueId.training.day09.structuralPatterns.composite.without;

import java.util.List;
import java.util.ArrayList;

class FileItem {
    int size;
    FileItem(int size) { this.size = size; }
}

class FolderItem {
    List<FileItem> files = new ArrayList<>();
    int totalSize() {
        int sum = 0;
        for (FileItem f : files) sum += f.size;
        return sum;
    }
}

public class Main {
    public static void main(String[] args) {
        FileItem file = new FileItem(10);
        FolderItem folder = new FolderItem();
        folder.files.add(file);
        System.out.println(file.size + ", " + folder.totalSize()); // different methods
    }
}