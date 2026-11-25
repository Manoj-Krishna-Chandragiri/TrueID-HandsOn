package com.trueId.training.payroll.observer;

import com.trueId.training.payroll.domain.PayrollResult;

public class PayrollNotificationObserver implements PayrollObserver {

    public void onPayrollCompleted(PayrollResult r) {
        System.out.println(
                "NOTIFICATION payslip ready for " + r.employeeName()
        );
    }
}