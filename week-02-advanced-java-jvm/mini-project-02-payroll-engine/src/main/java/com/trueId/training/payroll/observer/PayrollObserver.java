package com.trueId.training.payroll.observer;

import com.trueId.training.payroll.domain.PayrollResult;

public interface PayrollObserver {

    void onPayrollCompleted(PayrollResult result);
}