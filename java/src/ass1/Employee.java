package ass1;
public class Employee {
	public int empId;
    public String name;
    public String role;
    public double hourlyRate;
    public String bankAccount;
    public Employee(int empId, String name, String role, double hourlyRate, String bankAccount) {
        this.empId = empId;
        this.name = name;
        this.role = role;
        this.hourlyRate = hourlyRate;
        this.bankAccount = bankAccount;
    }
    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public double getHourlyRate() { return hourlyRate; }
    public String getBankAccount() { return bankAccount; }
    public void setHourlyRate(double hr) { this.hourlyRate = hr; }
    public double computePay(double hoursWorked) {
        return hoursWorked * hourlyRate;
    }
    public double computePay(double hoursWorked, boolean isHoliday) {
        double base = computePay(hoursWorked);
        if (isHoliday) {
            return base * 1.5;
        }
        return base;
    }
    @Override
    public String toString() {
        return String.format("%d - %s (%s)", empId, name, role);
    }
    public static class Manager extends Employee {
        public String approvalCode;
        public Manager(int empId, String name, double hourlyRate, String bankAccount, String approvalCode) {
            super(empId, name, "Manager", hourlyRate, bankAccount);
            this.approvalCode = approvalCode;
        }
        public void approveTimesheet(TimeSheet t) {
            t.approve(this);
        }
        @Override
        public double computePay(double hoursWorked) {
        	if (hoursWorked > 40) {
                double regular = 40 * hourlyRate;
                double overtime = (hoursWorked - 40) * hourlyRate * 1.5;
                return regular + overtime;
            }
            return hoursWorked * hourlyRate;
        }
        @Override
        public double computePay(double hoursWorked, boolean isHoliday) {
            double base = computePay(hoursWorked); 
            if (isHoliday) {
                return base * 1.25;
            }
            return base;
        }
    }
}


