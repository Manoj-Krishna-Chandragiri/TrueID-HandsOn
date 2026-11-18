package com.trueId.training.day09.solidPrinciples.openClosed.with;

public class ContractEmployee implements Employee {

    @Override
    public double calculateBonus() {
        return 2000;
    }
}
