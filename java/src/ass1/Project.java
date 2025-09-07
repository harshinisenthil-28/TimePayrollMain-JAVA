package ass1;
public class Project {
	public int projectId;
    public String name;
    public String client;
    public double billableRate;
    public String description;
    public Project(int projectId, String name, String client, double billableRate, String description) {
        this.projectId = projectId;
        this.name = name;
        this.client = client;
        this.billableRate = billableRate;
        this.description = description;
    }
    public int getProjectId() { return projectId; }
    public String getName() { return name; }
    public String getClient() { return client; }
    public double getBillableRate() { return billableRate; }
    public void setBillableRate(double rate) { this.billableRate = rate; }
    public double billAmount(double hours) {
        return hours * billableRate;
    }
    @Override
    public String toString() {
        return String.format("[%d] %s (Client: %s) Rate: %.2f", projectId, name, client, billableRate);
    }
}

