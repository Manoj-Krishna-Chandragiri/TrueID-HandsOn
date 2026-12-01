
package com.trueId.training.day09.behavioralPatterns.ChainOfResponsibility.with;

abstract class Approver {
    private Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    public void approve(int amount) {
        Approver current = this;

        while (current != null) {
            if (current.canApprove(amount)) {
                System.out.println(current.getName() + " approved the request.");
                return;
            }

            current = current.next;
        }

        System.out.println("No approver could approve the request.");
    }

    protected abstract boolean canApprove(int amount);
    protected abstract String getName();
}

class TeamLead extends Approver {
    protected boolean canApprove(int amount) { return amount <= 5000; }
    protected String getName() { return "Team Lead"; }
}

class Manager extends Approver {
    protected boolean canApprove(int amount) { return amount <= 5000; }
    protected String getName() { return "Manager"; }
}

class Director extends Approver {
    protected boolean canApprove(int amount) { return amount <= 10000; }
    protected String getName() { return "Director"; }
}

public class Main {
    public static void main(String[] args) {
        Approver chain = new TeamLead();
        chain.setNext(new Manager()).setNext(new Director());
        chain.approve(7500);
    }
}
