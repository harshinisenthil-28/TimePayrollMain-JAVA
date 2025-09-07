package ass1;
import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
public class PayrollService {
	private String companyName;
    private double taxRate; 
    private Map<Integer, Double> payrollRecords; 
    private LocalDate payDate;
    public PayrollService(String companyName, double taxRate, LocalDate payDate) {
        this.companyName = companyName;
        this.taxRate = taxRate;
        this.payDate = payDate;
        this.payrollRecords = new HashMap<>();
    }
    public void approveTimesheet(TimeSheet t, Employee approver) {
        t.approve(approver);
    }
    public double computeGrossPay(Employee e, TimeSheet t) {
        double hours = t.getTotalHours();
        boolean isHoliday = (t.getWeekStart().getMonthValue() == 1 && t.getWeekStart().getDayOfMonth() == 1);
        return e.computePay(hours, isHoliday);
    }
    public double calculateNetPay(double gross) {
        double tax = gross * taxRate;
        return gross - tax;
    }
    public void generateSlip(Employee e, TimeSheet t) {
        if (!"APPROVED".equals(t.getState())) {
            System.out.println("Cannot generate slip: timesheet " + t.sheetId + " is not APPROVED (state=" + t.getState() + ")");
            return;
        }
        double gross = computeGrossPay(e, t);
        double net = calculateNetPay(gross);
        payrollRecords.put(e.empId, net);
        System.out.println("--------------------------------------------------");
        System.out.println("Payslip - " + companyName + " | Pay Date: " + payDate);
        System.out.println("Employee: " + e.name + " (ID: " + e.empId + ")");
        System.out.println("Bank A/c: " + e.bankAccount);
        System.out.println("Total Hours: " + t.getTotalHours());
        System.out.printf("Gross Pay: %.2f\n", gross);
        System.out.printf("Tax (%.2f%%): %.2f\n", taxRate * 100, gross * taxRate);
        System.out.printf("Net Pay: %.2f\n", net);
        System.out.println("--------------------------------------------------\n");
    }
    public void generateProjectHoursReport(List<TimeSheet> timesheets, List<Project> projects) {
        Map<Integer, Double> projTotals = new HashMap<>();
        Map<Integer, Project> projMap = new HashMap<>();
        for (Project p : projects) {
            projMap.put(p.projectId, p);
        }
        for (TimeSheet t : timesheets) {
            Map<Integer, Double> perSheetSummary = t.getProjectHoursSummary();
            for (Map.Entry<Integer, Double> e : perSheetSummary.entrySet()) {
                projTotals.put(e.getKey(), projTotals.getOrDefault(e.getKey(), 0.0) + e.getValue());
            }
        }
        for (Map.Entry<Integer, Double> e : projTotals.entrySet()) {
            Project p = projMap.get(e.getKey());
            String pname = (p != null) ? p.name + " (Client: " + p.client + ")" : ("ProjectID:" + e.getKey());
            System.out.printf("%s -> Hours: %.2f\n", pname, e.getValue());
        }
        System.out.println("=================================\n");
    }

    public Double getPayrollForEmployee(int empId) {
        return payrollRecords.get(empId);
    }
}


