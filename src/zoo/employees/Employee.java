package zoo.employees;

public abstract class Employee {
    private static int nextId = 0;
    private final int id;
    private final EmployeeType type;
    private final String name;
    private double salary;

    public Employee(EmployeeType type, String name) {
        this.id = ++nextId;
        this.type = type;
        this.name = name;
        this.salary = 0;
        System.out.println(String.format("Новый сотрудник №%d: %s %s",
                                         id, type.toString(), name));
    }

    public int getId() {
        return id;
    }

    public EmployeeType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
            System.out.println(String.format("Сотрудник №%d %s %s: назначен оклад - %.2f",
                                             id, type.toString(), name, salary));
        }
    }

}