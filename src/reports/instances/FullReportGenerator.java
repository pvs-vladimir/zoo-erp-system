package reports.instances;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import reports.ReportGenerator;
import reports.features.IAnimalInfoProvider;
import reports.features.IEmployeeInfoProvider;
import reports.features.IEnclosureInfoProvider;
import zoo.Zoo;
import zoo.animals.Animal;
import zoo.animals.AnimalType;
import zoo.employees.Employee;
import zoo.employees.EmployeeType;
import zoo.enclosures.Enclosure;
import zoo.foods.Food;
import zoo.schedule.DailySchedule;
import zoo.schedule.TimeSlot;
import zoo.schedule.tasks.CleaningTask;
import zoo.schedule.tasks.FeedingTask;
import zoo.schedule.tasks.Task;
import zoo.schedule.tasks.TaskType;

public class FullReportGenerator extends ReportGenerator
    implements IAnimalInfoProvider, IEmployeeInfoProvider, IEnclosureInfoProvider {

    private int lineWidth = 157;

    public FullReportGenerator() {
        super();
    }

    public FullReportGenerator(int lineWidth) {
        super();
        this.lineWidth = lineWidth;
    }

    @Override
    public void makeReport(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        String title = "ОТЧЕТ";
        int titlePadding = (lineWidth - title.length()) / 2;

        sb.append(String.valueOf('=').repeat(lineWidth))
          .append(String.format("\n%" + (titlePadding + title.length()) + "s\n", title))
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportAllEmployees(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportFullDailySchedule(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportAllEnclosures(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportFullCleaningSchedule(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportAllAnimals(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n')
          .append(reportFullFeedingSchedule(zoo)).append('\n')
          .append(String.valueOf('=').repeat(lineWidth)).append('\n');
        
        report = sb.toString();
    }
    
    @Override
    public String reportAnimal(Animal animal) {
        StringBuilder sb = new StringBuilder();

        sb.append("| ТИП: ").append(String.format("%-10s", animal.getType().toString()))
          .append(" | ИМЯ: ").append(String.format("%-10s", animal.getName()))
          .append(" | ВОЗРАСТ: ").append(String.format("%-3d", animal.getAge()))
          .append(" | ЗДОРОВЬЕ: ").append(String.format("%-7s", (animal.isHealthy() ? "Здоров" : "Болен")))
          .append(" | АППЕТИТ: ").append(String.format("%-8s", (animal.isHungry() ? "Голоден" : "Сыт")))
          .append(" | РЕЖИМ: ").append(String.format("%-11s", (animal.isSleeped() ? "Спит" : "Бодрствует")))
          .append(" |");

        return sb.toString();
    }
    
    @Override
    public String reportAllAnimals(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append("\nЖИВОТНЫЕ ЗООПАРКА:\n")
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        Collection<Animal> animals = zoo.getAnimals();
        for (Animal animal : animals) {
            sb.append(reportAnimal(animal)).append('\n');
        }

        if (!animals.isEmpty()) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", animals.size()))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportIllAnimals(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append("\nБОЛЬНЫЕ ЖИВОТНЫЕ ЗООПАРКА:\n")
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        int countIllAnimal = 0;

        Collection<Animal> animals = zoo.getAnimals();
        for (Animal animal : animals) {
            if (!animal.isHealthy()) {
                sb.append(reportAnimal(animal)).append('\n');
                ++countIllAnimal;
            }
        }
        sb.append(String.valueOf('-').repeat(lineWidth));

        if (countIllAnimal > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countIllAnimal))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportAnimalsWithType(Zoo zoo, AnimalType type) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nЖИВОТНЫЕ ЗООПАРКА ТИПА - %s:\n", type.toString()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        int countTypeAnimal = 0;

        Collection<Animal> animals = zoo.getAnimals();
        for (Animal animal : animals) {
            if (animal.getType() == type) {
                sb.append(reportAnimal(animal)).append('\n');
                ++countTypeAnimal;
            }
        }
        sb.append(String.valueOf('-').repeat(lineWidth));

        if (countTypeAnimal > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countTypeAnimal))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportFullFeedingSchedule(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ КОРМЛЕНИЙ ЗООПАРКА ЗА %s:\n", schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countFeedingTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == TaskType.FEEDING) {
                    sb.append(reportFeedingTask(time, (FeedingTask) task)).append('\n');
                    ++countFeedingTask;
                }
            }
        }

        if (countFeedingTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countFeedingTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportAnimalFeedingSchedule(Zoo zoo, Animal animal) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ КОРМЛЕНИЙ '%s %s' ЗА %s:\n",
                  animal.getType().toString(), animal.getName(), schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countFeedingTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == TaskType.FEEDING) {
                    FeedingTask feedingTask = (FeedingTask) task;
                    if (feedingTask.getAnimal() == animal) {
                        sb.append(reportFeedingTask(time, feedingTask)).append('\n');
                        ++countFeedingTask;
                    }
                }
            }
        }

        if (countFeedingTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countFeedingTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportEnclosureFeedingSchedule(Zoo zoo, int enclosureNumber) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();
        Enclosure enclosure = zoo.getEnclosure(enclosureNumber);
        List<Animal> enclosureAnimals = enclosure.getInhabitants();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ КОРМЛЕНИЙ ВОЛЬЕРА №%d '%s' ЗА %s:\n",
                  enclosure.getNumber(), enclosure.getName(), schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countFeedingTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == TaskType.FEEDING) {
                    FeedingTask feedingTask = (FeedingTask) task;
                    if (enclosureAnimals.contains(feedingTask.getAnimal())) {
                        sb.append(reportFeedingTask(time, feedingTask)).append('\n');
                        ++countFeedingTask;
                    }
                }
            }
        }

        if (countFeedingTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countFeedingTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }

    
    @Override
    public String reportEmployee(Employee employee) {
        StringBuilder sb = new StringBuilder();

        sb.append("| ID: ").append(String.format("%-3d", employee.getId()))
          .append(" | ТИП: ").append(String.format("%-12s", employee.getType().toString()))
          .append(" | ИМЯ: ").append(String.format("%-10s", employee.getName()))
          .append(" | ОКЛАД: ").append(String.format("%-6.2f", employee.getSalary()))
          .append(" |");

        return sb.toString();
    }
    
    @Override
    public String reportAllEmployees(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append("\nСОТРУДНИКИ ЗООПАРКА:\n")
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        List<Employee> employees = zoo.getEmployees();
        for (Employee employee : employees) {
            sb.append(reportEmployee(employee)).append('\n');
        }

        if (!employees.isEmpty()) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", employees.size()))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportEmployeesWithType(Zoo zoo, EmployeeType type) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nСОТРУДНИКИ ЗООПАРКА ТИПА - %s:\n", type.toString()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        int countTypeEmployee = 0;

        List<Employee> employees = zoo.getEmployees();
        for (Employee employee : employees) {
            if (employee.getType() == type) {
                sb.append(reportEmployee(employee)).append('\n');
                ++countTypeEmployee;
            }
            
        }

        if (countTypeEmployee > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countTypeEmployee))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportFullDailySchedule(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ РАБОТ ЗООПАРКА ЗА %s:\n", schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                sb.append(reportTask(time, task)).append('\n');
            }
        }

        if (!tasks.isEmpty()) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", schedule.getTaskCount()))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportTaskTypeSchedule(Zoo zoo, TaskType type) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ РАБОТ ЗООПАРКА ТИПА - %s ЗА %s:\n",
                                type.toString(), schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countTypeTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == type) {
                    sb.append(reportTask(time, task)).append('\n');
                    ++countTypeTask;
                }
            }
        }

        if (countTypeTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countTypeTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }

    
    @Override
    public String reportEnclosure(Enclosure enclosure) {
        StringBuilder sb = new StringBuilder();

        sb.append("| НОМЕР: ").append(String.format("%-3d", enclosure.getNumber()))
          .append(" | НАЗВАНИЕ: ").append(String.format("%-10s", enclosure.getName()))
          .append(" | РАЗМЕР: ").append(String.format("%-6.2f", enclosure.getSize()))
          .append(" | ЕДИНИЦА ИЗМЕРЕНИЯ: ").append(String.format("%-4s", enclosure.getSizeUnit()))
          .append(" | ВМЕСТИМОСТЬ: ").append(String.format("%-3d", enclosure.getCapacity()))
          .append(" | ЗАПОЛНЕННОСТЬ: ").append(String.format("%-3d", enclosure.getInhabitants().size()))
          .append(" | СОСТОЯНИЕ: ").append(String.format("%-10s", (enclosure.isClean() ? "Чист" : "Загрязнен")))
          .append(" |");

        return sb.toString();
    }
    
    @Override
    public String reportAllEnclosures(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append("\nВОЛЬЕРЫ ЗООПАРКА:\n")
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');

        Collection<Enclosure> enclosures = zoo.getEnclosures();
        for (Enclosure enclosure : enclosures) {
            sb.append(reportEnclosure(enclosure)).append('\n');
        }

        if (!enclosures.isEmpty()) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", enclosures.size()))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportFullCleaningSchedule(Zoo zoo) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ УБОРКИ ВОЛЬЕРОВ ЗООПАРКА ЗА %s:\n", schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countCleaningTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == TaskType.CLEANING) {
                    sb.append(reportCleaningTask(time, (CleaningTask) task)).append('\n');
                    ++countCleaningTask;
                }
            }
        }

        if (countCleaningTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countCleaningTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }
    
    @Override
    public String reportEnclosureCleaningSchedule(Zoo zoo, int enclosureNumber) {
        StringBuilder sb = new StringBuilder();

        DailySchedule schedule = zoo.getDailySchedule();
        Enclosure enclosure = zoo.getEnclosure(enclosureNumber);

        sb.append(String.valueOf('-').repeat(lineWidth))
          .append(String.format("\nРАСПИСАНИЕ УБОРКИ ВОЛЬЕРА №%d '%s' ЗА %s:\n",
                  enclosure.getNumber(), enclosure.getName(), schedule.getDate()))
          .append(String.valueOf('-').repeat(lineWidth))
          .append('\n');
        
        Map<TimeSlot, List<Task>> tasks = schedule.getAllTasks();
        int countCleaningTask = 0;

        for (TimeSlot time : tasks.keySet()) {
            List<Task> timeTasks = tasks.get(time);
            for (Task task : timeTasks) {
                if (task.getType() == TaskType.CLEANING) {
                    CleaningTask cleaningTask = (CleaningTask) task;
                    if (cleaningTask.getEnclosure().getNumber() == enclosureNumber) {
                        sb.append(reportCleaningTask(time, cleaningTask)).append('\n');
                        ++countCleaningTask;
                    }
                }
            }
        }

        if (countCleaningTask > 0) {
            sb.append(String.valueOf('-').repeat(lineWidth))
              .append(String.format("\nВСЕГО: %d\n", countCleaningTask))
              .append(String.valueOf('-').repeat(lineWidth));
        } else {
            sb.append("НЕ НАЙДЕНО!\n")
              .append(String.valueOf('-').repeat(lineWidth));
        }

        return sb.toString();
    }

    private String reportTask(TimeSlot time, Task task) {
        StringBuilder sb = new StringBuilder();

        sb.append("| ВРЕМЯ: ").append(String.format("%-12s", time.toString()))
          .append(" | ТИП: ").append(String.format("%-20s", task.getType().toString()))
          .append(" | ОПИСАНИЕ: ").append(String.format("%-20s", task.getDescription()))
          .append(" |");

        return sb.toString();
    }

    private String reportFeedingTask(TimeSlot time, FeedingTask task) {
        StringBuilder sb = new StringBuilder();

        Animal animal = task.getAnimal();
        Food food = task.getFood();

        sb.append("| ВРЕМЯ: ").append(String.format("%-12s", time.toString()))
          .append(" | ТИП ЖИВОТНОГО: ").append(String.format("%-10s", animal.getType().toString()))
          .append(" | ИМЯ ЖИВОТНОГО: ").append(String.format("%-10s", animal.getName()))
          .append(" | НАЗВАНИЕ ПРОДУКТА: ").append(String.format("%-10s", food.getProductName()))
          .append(" | КОЛИЧЕСТВО: ").append(String.format("%-5.1f", food.getVolume()))
          .append(" | ЕДИНИЦА ИЗМЕРЕНИЯ: ").append(String.format("%-4s", food.getVolumeUnit()))
          .append(" |");

        return sb.toString();
    }

    private String reportCleaningTask(TimeSlot time, CleaningTask task) {
        StringBuilder sb = new StringBuilder();

        Enclosure enclosure = task.getEnclosure();

        sb.append("| ВРЕМЯ: ").append(String.format("%-12s", time.toString()))
          .append(" | НОМЕР ВОЛЬЕРА: ").append(String.format("%-3d", enclosure.getNumber()))
          .append(" | НАЗВАНИЕ: ").append(String.format("%-10s", enclosure.getName()))
          .append(" | РАЗМЕР: ").append(String.format("%-6.2f", enclosure.getSize()))
          .append(" | ЕДИНИЦА ИЗМЕРЕНИЯ: ").append(String.format("%-4s", enclosure.getSizeUnit()))
          .append(" |");

        return sb.toString();
    }
}