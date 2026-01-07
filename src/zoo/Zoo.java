package zoo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zoo.animals.Animal;
import zoo.employees.Employee;
import zoo.enclosures.Enclosure;
import zoo.schedule.DailySchedule;
import zoo.schedule.TimeSlot;
import zoo.schedule.tasks.Task;

public class Zoo {
    private final String name;
    private boolean isOpen;
    private DailySchedule schedule;

    private final List<Employee> employees;
    private final Map<Integer, Enclosure> enclosures;

    public Zoo(String name) {
        this.name = name;
        this.isOpen = false;
        this.schedule = null;
        this.employees = new ArrayList<>();
        this.enclosures = new HashMap<>();
        System.out.println(String.format("Зоопарк '%s' создан!", name));
    }

    public String getName() {
        return name;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public DailySchedule getDailySchedule() {
        return schedule;
    }

    public List<Animal> getAnimals() {
        List<Animal> animals = new ArrayList<>();
        for (Enclosure enclosure : enclosures.values()) {
            animals.addAll(enclosure.getInhabitants());
        }
        return animals;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public Collection<Enclosure> getEnclosures() {
        return enclosures.values();
    }

    public Enclosure getEnclosure(int enclosureNumber) {
        return enclosures.get(enclosureNumber);
    }

    public boolean addAnimal(Animal animal, int enclosureNumber) {
        if (animal == null) return false;

        if (!enclosures.containsKey(enclosureNumber)) {
            System.out.println(String.format("Вольер №%d не найден!", enclosureNumber));
            return false;
        }
        
        return enclosures.get(enclosureNumber).addAnimal(animal);
    }

    public void addEmployee(Employee employee) {
        if (employee != null) {
            employees.add(employee);
            System.out.println(String.format("Теперь работает в зоопарке: %s %s",
                               employee.getType().toString(), employee.getName()));
        }
    }

    public void addEnclosure(Enclosure enclosure) {
        if (enclosure != null && !enclosures.containsKey(enclosure.getNumber())) {
            enclosures.put(enclosure.getNumber(), enclosure);
            System.out.println(String.format("В зоопарке открылся вольер: '%s'", enclosure.getName()));
        }
    }

    public void open(DailySchedule schedule) {
        if (!isOpen) {
            isOpen = true;
            this.schedule = schedule;
            System.out.println(String.format("Зоопарк %s открыт и готов начать работу по расписанию %s", name, schedule.getDate()));

            for (Animal animal : getAnimals()) {
                animal.wakeUp();
            }
        }
    }

    public void close() {
        isOpen = false;
        System.out.println(String.format("Зоопарк %s закрылся!", name));

        for (Animal animal : getAnimals()) {
            animal.sleep();
        }
    }

    public void performTimeSlotProcesses(TimeSlot time) {
        System.out.println("\nПроцессы в зоопарке за время " + time.toString() + ":\n");

        List<Task> tasks = schedule.getTimeSlotTasks(time);
        for (Task task : tasks) {
            for (Employee employee : employees) {
                if (task.isSuitableEmployee(employee)) {
                    task.execute(employee);
                }
            }
        }

        for (Enclosure enclosure : enclosures.values()) {
            List<Animal> animals = enclosure.getInhabitants();
            for (Animal animal : animals) {
                animal.makeDailyActivities();
            }
            enclosure.use();
        }
    }

    public void toNextDay(String date) {
        if (schedule != null) {
            schedule.setDate(date);
        }
    }
}