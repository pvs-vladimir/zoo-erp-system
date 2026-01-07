package zoo.employees.instances;

import zoo.animals.Animal;
import zoo.employees.Employee;
import zoo.employees.EmployeeType;
import zoo.employees.features.IMedic;

public class Vet extends Employee 
    implements IMedic {

    public Vet(String name) {
        super(EmployeeType.VET, name);
    }

    @Override
    public boolean examineAnimal(Animal animal) {
        String healthStatus = (animal.isHealthy()) ? "Здоров" : "Болен";
        System.out.println(String.format("%s %s осмотрел %s %s - %s",
                           getType().toString(), getName(),
                           animal.getType(), animal.getName(), healthStatus));
        return animal.isHealthy();
    }

    @Override
    public void treatAnimal(Animal animal) {
        if (!animal.isHealthy()) {
            System.out.println(String.format("%s %s лечит %s %s",
                               getType().toString(), getName(),
                               animal.getType(), animal.getName()));
            animal.setHealth(true);
        }
    }

}