package ass1;
import java.time.LocalDate;
import java.util.List;
import java.util.Arrays;

public class ass1main {
    public static void main(String[] args) {
        Employee devHarshini = new Employee(101, "Harshini", "Developer", 25.0, "AC-1111");
        Employee devJayy = new Employee(102, "Jayy", "Developer", 22.0, "AC-2222");
        Employee.Manager mgrSastiga = new Employee.Manager(201, "Sastiga", 45.0, "AC-9999", "MGR-01");

        Project p1 = new Project(301, "Payroll System", "Acme Corp", 60.0, "Core payroll");
        Project p2 = new Project(302, "Website Revamp", "Beta LLC", 55.0, "Frontend work");

        TimeSheet tsHarshini = new TimeSheet(1001, devHarshini.empId, LocalDate.of(2025, 9, 1));
        tsHarshini.logHours(LocalDate.of(2025, 9, 1), 8.0, p1.projectId);
        tsHarshini.logHours(LocalDate.of(2025, 9, 2), 9, 17, p1.projectId);
        tsHarshini.logHours(LocalDate.of(2025, 9, 3), 6.5, p2.projectId);

        TimeSheet tsJayy = new TimeSheet(1002, devJayy.empId, LocalDate.of(2025, 9, 1));
        tsJayy.logHours(LocalDate.of(2025, 9, 1), 7.5, p2.projectId);
        tsJayy.logHours(LocalDate.of(2025, 9, 2), 10, 19, p2.projectId);

        tsHarshini.displayEntries();
        tsJayy.displayEntries();

        tsHarshini.submit();
        tsJayy.submit();

        PayrollService payroll = new PayrollService("ExampleCorp", 0.10, LocalDate.of(2025, 9, 15));
        payroll.approveTimesheet(tsHarshini, devHarshini);
        payroll.approveTimesheet(tsHarshini, mgrSastiga);
        payroll.approveTimesheet(tsJayy, mgrSastiga);

        payroll.generateSlip(devHarshini, tsHarshini);
        payroll.generateSlip(devJayy, tsJayy);

        List<TimeSheet> allSheets = Arrays.asList(tsHarshini, tsJayy);
        List<Project> allProjects = Arrays.asList(p1, p2);
        payroll.generateProjectHoursReport(allSheets, allProjects);

        TimeSheet tsManager = new TimeSheet(2001, mgrSastiga.empId, LocalDate.of(2025, 9, 1));
        tsManager.logHours(LocalDate.of(2025, 9, 1), 10.0, p1.projectId);
        tsManager.logHours(LocalDate.of(2025, 9, 2), 10.0, p1.projectId);
        tsManager.logHours(LocalDate.of(2025, 9, 3), 10.0, p1.projectId);
        tsManager.logHours(LocalDate.of(2025, 9, 4), 10.0, p1.projectId);
        tsManager.logHours(LocalDate.of(2025, 9, 5), 8.0, p1.projectId);

        tsManager.submit();

        payroll.approveTimesheet(tsManager, mgrSastiga);
        payroll.generateSlip(mgrSastiga, tsManager);

        System.out.printf("Recorded net pay for Harshini (ID %d): %.2f\n",
                devHarshini.empId, payroll.getPayrollForEmployee(devHarshini.empId));
    }
}
