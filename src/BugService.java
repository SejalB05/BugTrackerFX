import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.*;

public class BugService {

    private PriorityQueue<Bug> bugQueue;
    private HashMap<Integer, Bug> bugMap;
    private Queue<Bug> devQueue;
    private Stack<Bug> history;
    private ArrayList<Bug> closedBugs;

    public BugService() {
        bugQueue = new PriorityQueue<>(
                (a, b) -> a.getSeverity() != b.getSeverity() ?
                        b.getSeverity() - a.getSeverity() :
                        b.getPriority() - a.getPriority()
        );

        bugMap = new HashMap<>();
        devQueue = new LinkedList<>();
        history = new Stack<>();
        closedBugs = new ArrayList<>();
    }

    public Bug reportBug(String title, int severity, int priority) {
    Bug bug = new Bug(title, severity, priority);

    bugQueue.add(bug);
    bugMap.put(bug.getId(), bug);

    // ---- SAVE TO MYSQL ----
    try {
        Connection con = DBConnection.connect();
        String sql =
                "INSERT INTO bugs(title,severity,priority,status,assignedTo) VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, bug.getTitle());
        ps.setInt(2, bug.getSeverity());
        ps.setInt(3, bug.getPriority());
        ps.setString(4, bug.getStatus());
        ps.setString(5, "Not Assigned");

        ps.executeUpdate();
        System.out.println("Bug saved to database: " + bug.getId());
    } 
    catch (Exception e) {
        e.printStackTrace();
    }

    return bug;
}

    public Bug assignBug(String developer) {
        if (bugQueue.isEmpty()) return null;

        Bug bug = bugQueue.poll();
        bug.setAssignedTo(developer);
        bug.setStatus("IN_PROGRESS");
        devQueue.add(bug);
        return bug;
    }

    public Bug fixBug() {
        if (devQueue.isEmpty()) return null;

        Bug bug = devQueue.poll();
        bug.setStatus("FIXED");
        history.push(bug);
        return bug;
    }

    public Bug closeBug() {
        if (history.isEmpty()) return null;

        Bug bug = history.pop();
        bug.setStatus("CLOSED");
        closedBugs.add(bug);
        return bug;
    }

    public List<Bug> getClosedBugs() {
        return closedBugs;
    }

    public List<Bug> getAllBugs() {
    return new ArrayList<>(bugMap.values());
}
}