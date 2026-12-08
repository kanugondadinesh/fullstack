import java.util.ArrayList;
class Employee {
    private int empId;
    private String name;
    private String role;
    public Employee(int empId, String name, String role) {
        this.empId = empId;
        this.name = name;
        this.role = role;
    }
    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getRole() { return role; }
}
class ProjectManager extends Employee {
    private String department;
    public ProjectManager(int empId, String name, String department) {
        super(empId, name, "Project Manager");
        this.department = department;
    }
    public String getDepartment() { return department; }
}
class Team {
    private String teamName;
    private ProjectManager manager;
    private ArrayList<Employee> members;
    public Team(String teamName, ProjectManager manager) {
        this.teamName = teamName;
        this.manager = manager;
        this.members = new ArrayList<>();
    }
    public String getTeamName() { return teamName; }
    public ProjectManager getManager() { return manager; }
    public ArrayList<Employee> getMembers() { return members; }
    public boolean addMember(Employee emp) {
        for (Employee m : members) {
            if (m.getEmpId() == emp.getEmpId()) {
                return false;
            }
        }
        members.add(emp);
        return true;
    }
}
class Project {
    private int projectId;
    private String projectName;
    private String duration;
    private String status;
    private Team team;
    public Project(int projectId, String projectName, String duration, String status, Team team) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
        this.team = team;
    }
    public void setStatus(String status) { this.status = status; }
    public void allocateEmployee(Employee emp) {
        if (team.addMember(emp)) {
            System.out.println("Allocated " + emp.getName() + " (" + emp.getRole() + ") to " + projectName + ".");
        } else {
            System.out.println("Duplicate Allocation Prevented: " + emp.getName() + " (ID: " + emp.getEmpId() + ") is already assigned to " + projectName + ".");
        }
    }
    public void displayAllocationReport() {
        System.out.println("--- Project Allocation Report ---");
        System.out.println("Project ID: " + projectId + " | Name: " + projectName);
        System.out.println("Duration: " + duration + " | Status: " + status);
        System.out.println("Team: " + team.getTeamName() + " | Manager: " + team.getManager().getName() + " (" + team.getManager().getDepartment() + ")");
        System.out.println("Allocated Team Members:");
        for (Employee emp : team.getMembers()) {
            System.out.println("  - ID: " + emp.getEmpId() + " | Name: " + emp.getName() + " | Role: " + emp.getRole());
        }
    }
}
public class EmployeeProjectAllocationSystem {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager(101, "Dinesh", "AI & Software Engineering");
        Team team = new Team("Alpha Devs", pm);
        Project project = new Project(501, "AutoArchitect AI", "6 Months", "In Progress", team);
        Employee e1 = new Employee(201, "Arjun", "Backend Developer");
        Employee e2 = new Employee(202, "Priya", "Frontend Developer");
        Employee e3 = new Employee(203, "Kiran", "QA Engineer");
        project.allocateEmployee(e1);
        project.allocateEmployee(e2);
        project.allocateEmployee(e1);
        project.allocateEmployee(e3);
        project.displayAllocationReport();
    }
}