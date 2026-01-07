package zoo.employees.instances;

import zoo.animals.Animal;
import zoo.employees.Employee;
import zoo.employees.EmployeeType;
import zoo.employees.features.ICareTaker;
import zoo.foods.Food;

public class Keeper extends Employee
    implements ICareTaker {

    public Keeper(String name) {
        super(EmployeeType.KEEPER, name);
    }

    @Override
    public void feedAnimal(Animal animal, Food food) {
        if (!food.isSpoiled() && animal.isEdible(food)) {
            System.out.println(String.format("%s %s кормит %s %s продуктом - %s",
                               getType().toString(), getName(),
                               animal.getType(), animal.getName(), food.getProductName()));
            animal.eat(food);
        }
    }
}