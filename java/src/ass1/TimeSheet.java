package ass1;
import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;
public class TimeSheet {
    public int sheetId;
    public int empId;
    public Map<LocalDate, Map<Integer, Double>> entries;
    private LocalDate weekStart;
    private String state; 
    public TimeSheet(int sheetId, int empId, LocalDate weekStart) {
        this.sheetId = sheetId;
        this.empId = empId;
        this.weekStart = weekStart;
        this.entries = new HashMap<>();
        this.state = "PENDING";
    }
    public LocalDate getWeekStart() {
        return weekStart;
    }
    public void logHours(LocalDate date, double hours, int projectId) {
        entries.computeIfAbsent(date, d -> new HashMap<>());
        Map<Integer, Double> perProj = entries.get(date);
        perProj.put(projectId, perProj.getOrDefault(projectId, 0.0) + hours);
    }
    public void logHours(LocalDate date, int startHour, int endHour, int projectId) {
        if (endHour < startHour) {
            throw new IllegalArgumentException("endHour must be >= startHour");
        }
        double hours = (double) (endHour - startHour);
        logHours(date, hours, projectId);
    }
    public void submit() {
        if (!state.equals("PENDING")) {
            System.out.println("Timesheet " + sheetId + " cannot be submitted from state " + state);
            return;
        }
        state = "SUBMITTED";
    }
    public void approve(Employee approver) {
        if (approver instanceof Employee.Manager) {
            if (!"SUBMITTED".equals(this.state)) {
                System.out.println("Timesheet " + sheetId + " should be SUBMITTED before approval. Current: " + state);
                return;
            }
            this.state = "APPROVED";
            System.out.println("Timesheet " + sheetId + " approved by manager: " + approver.name);
        } else {
            System.out.println("Approval failed: " + approver.name + " is not a Manager.");
        }
    }
    public String getState() {
        return state;
    }
    public double getTotalHours() {
        double total = 0.0;
        for (Map<Integer, Double> perProj : entries.values()) {
            for (double h : perProj.values()) total += h;
        }
        return total;
    }
    public double getTotalHoursForProject(int projectId) {
        double total = 0.0;
        for (Map<Integer, Double> perProj : entries.values()) {
            total += perProj.getOrDefault(projectId, 0.0);
        }
        return total;
    }
    public Map<Integer, Double> getProjectHoursSummary() {
        Map<Integer, Double> summary = new HashMap<>();
        for (Map<Integer, Double> perProj : entries.values()) {
            for (Map.Entry<Integer, Double> e : perProj.entrySet()) {
                summary.put(e.getKey(), summary.getOrDefault(e.getKey(), 0.0) + e.getValue());
            }
        }
        return summary;
    }
    public void displayEntries() {
        System.out.println("Timesheet " + sheetId + " (Emp " + empId + ") - WeekStart: " + weekStart + " State: " + state);
        for (Map.Entry<LocalDate, Map<Integer, Double>> day : entries.entrySet()) {
            System.out.println("  " + day.getKey() + " => " + day.getValue());
        }
    }
}


