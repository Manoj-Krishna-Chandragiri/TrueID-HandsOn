package com.trueId.training.day09.structuralPatterns.proxy.with;

interface VideoPlayer {
    void play(String user);
}

class RealVideoPlayer implements VideoPlayer {
    public void play(String user) {
        System.out.println("Playing HD video for " + user);
    }
}

class VideoPlayerProxy implements VideoPlayer {
    private RealVideoPlayer realPlayer;

    public void play(String user) {
        if (!"PREMIUM".equals(user)) {
            System.out.println("Access denied for " + user);
            return;
        }
        if (realPlayer == null) {
            realPlayer = new RealVideoPlayer(); // lazy creation
        }
        realPlayer.play(user);
    }
}

public class Main {
    public static void main(String[] args) {
        VideoPlayer player = new VideoPlayerProxy();
        player.play("guest");
        player.play("PREMIUM");
    }
}