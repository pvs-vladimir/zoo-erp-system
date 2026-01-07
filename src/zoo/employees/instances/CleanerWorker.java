package zoo.employees.instances;

import zoo.employees.Employee;
import zoo.employees.EmployeeType;
import zoo.employees.features.ICleaner;
import zoo.enclosures.Enclosure;

public class CleanerWorker extends Employee
    implements ICleaner {

    public CleanerWorker(String name) {
        super(EmployeeType.CLEANER_WORKER, name);
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        if (!enclosure.isClean()) {
            System.out.println(String.format("%s %s обслуживает вольер №%d '%s'",
                               getType().toString(), getName(),
                               enclosure.getNumber(), enclosure.getName()));
            enclosure.maintain();
        } else {
            System.out.println(String.format("Вольер №%d '%s' чист",
                               enclosure.getNumber(), enclosure.getName()));
        }
    }

}