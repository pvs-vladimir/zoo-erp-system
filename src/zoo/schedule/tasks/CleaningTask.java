package zoo.schedule.tasks;

import zoo.employees.Employee;
import zoo.employees.instances.CleanerWorker;
import zoo.enclosures.Enclosure;

public class CleaningTask extends Task {
    private final Enclosure enclosure;
    
    public CleaningTask(Enclosure enclosure) {
        super(TaskType.CLEANING,
              String.format("Вольер №%d %s", enclosure.getNumber(), enclosure.getName()));
        this.enclosure = enclosure;
    }

    public Enclosure getEnclosure() {
        return enclosure;
    }
    
    @Override
    public void execute(Employee employee) {
        if (employee instanceof CleanerWorker cleanerWorker) {
            cleanerWorker.cleanEnclosure(enclosure);
        }
    }

    @Override
    public boolean isSuitableEmployee(Employee employee) {
        return employee instanceof CleanerWorker;
    }
}