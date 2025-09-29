class Employee {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        this.name = formatEmployeeName(name);
        this.department = department;
        department.addEmployee(this);
    }

    private String formatEmployeeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Неизвестный";
        }
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        if (department.getBoss() == null) {
            return name + " работает в отделе " + department.getName() + ", начальник не назначен";
        }

        if (this == department.getBoss()) {
            return name + " начальник отдела " + department.getName();
        } else {
            return name + " работает в отделе " + department.getName() +
                    ", начальник которого " + department.getBoss().getName();
        }
    }
}