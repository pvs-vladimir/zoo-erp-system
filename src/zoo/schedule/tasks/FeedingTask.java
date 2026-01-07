package zoo.schedule.tasks;

import zoo.animals.Animal;
import zoo.employees.Employee;
import zoo.employees.instances.Keeper;
import zoo.foods.Food;

public class FeedingTask extends Task {
    private final Animal animal;
    private final Food food;
    
    public FeedingTask(Animal animal, Food food) {
        super(TaskType.FEEDING,
              String.format("%s %s", animal.getType().toString(), animal.getName()));
        this.animal = animal;
        this.food = food;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Food getFood() {
        return food;
    }
    
    @Override
    public void execute(Employee employee) {
        if (employee instanceof Keeper keeper) {
            keeper.feedAnimal(animal, food);
        }
    }

    @Override
    public boolean isSuitableEmployee(Employee employee) {
        return employee instanceof Keeper;
    }
}