import java.util.ArrayList;
import java.util.List;

class Department {
    private String name;
    private Employee boss;
    private List<Employee> employees;

    public Department(String name) {
        this.name = formatDepartmentName(name);
        this.employees = new ArrayList<>();
    }

    private String formatDepartmentName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Без названия";
        }
        return name.toUpperCase();
    }

    public String getName() {
        return name;
    }

    public Employee getBoss() {
        return boss;
    }

    public void setBoss(Employee boss) {
        this.boss = boss;
        if (!employees.contains(boss)) {
            employees.add(boss);
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }
}