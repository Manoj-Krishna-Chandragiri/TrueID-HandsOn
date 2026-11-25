package com.trueId.training.payroll.observer;

import com.trueId.training.payroll.domain.PayrollResult;

public class PayrollAuditObserver implements PayrollObserver {

    public void onPayrollCompleted(PayrollResult r) {
        System.out.println(
                "AUDIT payroll completed for " + r.employeeId()
                        + ", net=" + r.netPay()
        );
    }
}