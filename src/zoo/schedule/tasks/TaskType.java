package zoo.schedule.tasks;

public enum TaskType {
    FEEDING("Кормление"),
    CLEANING("Уборка"),
    CHECK_UP("Медицинский осмотр");
    
    private final String taskName;
    
    TaskType(String taskName) {
        this.taskName = taskName;
    }
    
    @Override
    public String toString() {
        return taskName;
    }
}