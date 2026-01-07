package zoo.schedule.tasks;

import zoo.employees.Employee;

public abstract class Task {
    private final TaskType type;
    private final String description;
    
    public Task(TaskType type, String description) {
        this.description = description;
        this.type = type;
    }

    public TaskType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return type.toString() + " " + description;
    }
    
    public abstract void execute(Employee employee);

    public abstract boolean isSuitableEmployee(Employee employee);

}