package com.trueId.training.day09.behavioralPatterns.Command.with;

// With Command: an object represents the action to execute.
interface Command {
    void execute();
}

class Light {
    void turnOn() { System.out.println("Light is ON"); }
}

class TurnOnLightCommand implements Command {
    private final Light light;

    TurnOnLightCommand(Light light) { this.light = light; }
    public void execute() { light.turnOn(); }
}

class RemoteControl {
    private Command command;

    void setCommand(Command command) { this.command = command; }
    void pressButton() { command.execute(); }
}

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();
        remote.setCommand(new TurnOnLightCommand(light));
        remote.pressButton();
    }
}
