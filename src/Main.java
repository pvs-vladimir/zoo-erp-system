import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import reports.ReportGenerator;
import reports.instances.FullReportGenerator;
import zoo.Zoo;
import zoo.animals.Animal;
import zoo.animals.instances.birds.parrots.Parrot;
import zoo.animals.instances.mammals.lions.Lion;
import zoo.animals.instances.reptilies.snakes.Snake;
import zoo.employees.Employee;
import zoo.employees.instances.CleanerWorker;
import zoo.employees.instances.Keeper;
import zoo.employees.instances.Vet;
import zoo.enclosures.Enclosure;
import zoo.enclosures.instances.BirdCage;
import zoo.enclosures.instances.PredatorOutdoorEnclosure;
import zoo.enclosures.instances.Terrarium;
import zoo.foods.Food;
import zoo.foods.fleshes.Meat;
import zoo.foods.fleshes.Rodent;
import zoo.foods.plants.Fruit;
import zoo.schedule.DailySchedule;
import zoo.schedule.TimeSlot;
import zoo.schedule.tasks.CheckUpTask;
import zoo.schedule.tasks.CleaningTask;
import zoo.schedule.tasks.FeedingTask;

public class Main {
    private static final int CONSOLE_LINE_WIDTH = 75;

    // Команда для powershell перед запуском приложения (для корректного отображения кириллицы):
    // [Console]::OutputEncoding = [System.Text.Encoding]::UTF8
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));

            testZoo();
        } catch (IOException e) {
            e.printStackTrace(System.err);
        }     
    }

    public static void testZoo() {
        System.out.println(String.valueOf('=').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("ЗООПАРК:");
        System.out.println(String.valueOf('=').repeat(CONSOLE_LINE_WIDTH));

        Zoo zoo = new Zoo("Животный Рай");

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("СОТРУДНИКИ:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        Employee keeper = new Keeper("Олег");
        keeper.setSalary(1000);
        zoo.addEmployee(keeper);

        System.out.println();

        Employee vet = new Vet("Миша");
        vet.setSalary(5000);
        zoo.addEmployee(vet);

        System.out.println();

        Employee cleaner = new CleanerWorker("Маша");
        cleaner.setSalary(1500);
        zoo.addEmployee(cleaner);

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("ВОЛЬЕРЫ:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        Enclosure lionEnclosure = new PredatorOutdoorEnclosure("Львы", "м2", 400, 2);
        zoo.addEnclosure(lionEnclosure);

        System.out.println();

        Enclosure parrotEnclosure = new BirdCage("Попугаи", "м3", 27, 1);
        zoo.addEnclosure(parrotEnclosure);

        System.out.println();

        Enclosure snakeEnclosure = new Terrarium("Змеи", "м3", 8, 1);
        zoo.addEnclosure(snakeEnclosure);

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("ЖИВОТНЫЕ:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        Animal lion = new Lion("Лёва", 3);
        zoo.addAnimal(lion, lionEnclosure.getNumber());

        System.out.println();

        Animal parrot = new Parrot("Кеша", 5);
        zoo.addAnimal(parrot, parrotEnclosure.getNumber());

        System.out.println();

        Animal snake = new Snake("Жужа", 1);
        zoo.addAnimal(snake, snakeEnclosure.getNumber());

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("ЕДА:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        Food lionFood = new Meat("Говядина", "кг", 10, 3);
        Food parrotFood = new Fruit("Яблоко", "шт", 2, 1);
        Food snakeFood = new Rodent("Мышь", "шт", 3, 2);

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("РАСПИСАНИЕ:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        DailySchedule schedule = new DailySchedule("07.01.2026");
        schedule.addTask(TimeSlot.MORNING, new FeedingTask(lion, lionFood));
        schedule.addTask(TimeSlot.MORNING, new FeedingTask(parrot, parrotFood));
        schedule.addTask(TimeSlot.LATE_MORNING, new CheckUpTask(parrot));
        schedule.addTask(TimeSlot.AFTERNOON, new CheckUpTask(lion));
        schedule.addTask(TimeSlot.LATE_AFTERNOON, new CheckUpTask(snake));
        schedule.addTask(TimeSlot.EVENING, new CleaningTask(lionEnclosure));
        schedule.addTask(TimeSlot.EVENING, new CleaningTask(parrotEnclosure));
        schedule.addTask(TimeSlot.LATE_EVENING, new FeedingTask(snake, snakeFood));
        schedule.addTask(TimeSlot.LATE_EVENING, new CleaningTask(snakeEnclosure));

        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));
        System.out.println("РАБОТА ЗООПАРКА:");
        System.out.println(String.valueOf('-').repeat(CONSOLE_LINE_WIDTH));

        List<TimeSlot> day = List.of(TimeSlot.MORNING, TimeSlot.LATE_MORNING,
                                     TimeSlot.AFTERNOON, TimeSlot.LATE_AFTERNOON,
                                     TimeSlot.EVENING, TimeSlot.LATE_EVENING);
        
        zoo.open(schedule);
        System.out.println();

        parrot.setHealth(false);

        ReportGenerator reportGenerator = new FullReportGenerator();
        reportGenerator.makeReport(zoo);
        reportGenerator.saveReport("report.txt");

        for (TimeSlot time : day) {
            zoo.performTimeSlotProcesses(time);
        }

        System.out.println();
        zoo.close();

        System.out.println(String.valueOf('=').repeat(CONSOLE_LINE_WIDTH));
    }
}