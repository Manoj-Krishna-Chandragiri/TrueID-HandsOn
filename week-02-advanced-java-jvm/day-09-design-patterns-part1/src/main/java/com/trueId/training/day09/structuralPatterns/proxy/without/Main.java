package com.trueId.training.day09.structuralPatterns.proxy.without;

class VideoService {
    void play(String user) {
        System.out.println("Playing video for " + user);
    }
}

public class Main {
    public static void main(String[] args) {
        VideoService service = new VideoService();
        service.play("guest"); // direct access without check
    }
}