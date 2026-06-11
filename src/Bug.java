public class Bug {

    private static int counter = 1000;   // auto ID generator

    private int id;
    private String title;
    private int severity;
    private int priority;
    private String status;
    private String assignedTo;

    public Bug(String title, int severity, int priority) {
        this.id = ++counter;   // Auto-generated ID
        this.title = title;
        this.severity = severity;
        this.priority = priority;
        this.status = "OPEN";
        this.assignedTo = "Not Assigned";
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getSeverity() {
        return severity;
    }

    public int getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedTo(String dev) {
        this.assignedTo = dev;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    @Override
    public String toString() {
        return "BugID: " + id +
                ", Title: " + title +
                ", Severity: " + severity +
                ", Priority: " + priority +
                ", Status: " + status +
                ", AssignedTo: " + assignedTo;
    }
}