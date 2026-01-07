package zoo.employees.features;

import zoo.animals.Animal;
import zoo.foods.Food;

public interface ICareTaker {
    void feedAnimal(Animal animal, Food food);
}