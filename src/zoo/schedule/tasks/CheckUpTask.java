package zoo.schedule.tasks;

import zoo.animals.Animal;
import zoo.employees.Employee;
import zoo.employees.instances.Vet;

public class CheckUpTask extends Task {
    private final Animal animal;
    
    public CheckUpTask(Animal animal) {
        super(TaskType.CHECK_UP,
              String.format("%s %s", animal.getType().toString(), animal.getName()));
        this.animal = animal;
    }

    public Animal getAnimal() {
        return animal;
    }
    
    @Override
    public void execute(Employee employee) {
        if (employee instanceof Vet vet) {
            boolean isHealthy = vet.examineAnimal(animal);
            if (!isHealthy) {
                vet.treatAnimal(animal);
            }
        }
    }

    @Override
    public boolean isSuitableEmployee(Employee employee) {
        return employee instanceof Vet;
    }
}