# Mini-project 02 – Reusable payroll engine

## Run

Open this folder as a Maven project in IntelliJ IDEA, select JDK 21, then run `com.trueId.training.payroll.Main`.

From a terminal with Maven installed:

`mvn clean package`

Then run `com.trueId.training.payroll.Main` from the IDE, or build an executable classpath in your preferred IDE.

## Included design

- Domain: Employee, PayrollRequest, PayrollResult, TaxRegime
- Repository: interface plus thread-safe in-memory implementation
- Strategy: permanent/contract salary and old/new tax regimes
- Factory: selects strategies
- Builder: constructs a PayrollResult
- Chain of Responsibility: employee, salary and deduction validation
- Observer: audit and payslip notification
- Dependency Injection: constructor-injected collaborators
- Concurrency: one virtual thread per payroll request

## Important training simplifications

Tax rates (10% and 12%) and permanent salary uplift (10%) are illustrative only. They are not tax advice or legally accurate payroll rules. Real payroll requires effective dates, slabs, exemptions, statutory deductions, rounding rules, jurisdiction-specific configuration and audited tests. Monetary calculations should define a currency and rounding policy before production use.

This project intentionally owns a small Employee domain record so it compiles independently of your Week 1 code. Once you provide the actual source for `shared-resources/EmployeeRecord.java` and `SampleEmployees.java`, we can connect the repository adapter to those exact classes and avoid duplicate employee data models.
