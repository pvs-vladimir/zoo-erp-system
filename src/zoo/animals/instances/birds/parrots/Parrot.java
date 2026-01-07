package zoo.animals.instances.birds.parrots;

import zoo.animals.AnimalType;
import zoo.animals.features.feeds.IHerbivore;
import zoo.animals.features.movements.IJumpable;
import zoo.animals.instances.birds.FlyingBird;
import zoo.foods.Food;
import zoo.foods.plants.Fruit;
import zoo.foods.plants.Grain;
import zoo.foods.plants.Plant;

public class Parrot extends FlyingBird 
    implements IHerbivore, IJumpable {

    public Parrot(String name, int age) {
        super(AnimalType.PARROT, name, age);
    }

    @Override
    public void makeDailyActivities() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("%s %s радует посетителей!", getType().toString(), getName()));
            walk();
            run();
            jump();
            makeSound();
            fly();
        }
        isHungry = true;
    }

    @Override
    public boolean isEdible(Food food) {
        return (food instanceof Fruit) || (food instanceof Grain);
    }

    @Override
    public boolean eat(Food food) {
        if (isEdible(food)) {
            System.out.println(String.format("\t%s %s получил свой корм", getType().toString(), getName()));
            return eatPlant((Plant)food);
        }
        System.out.println(String.format("\t%s не ест %s", getType().toString(), food.getProductName()));
        return false;
    }

    @Override
    public boolean eatPlant(Plant food) {
        if (isHungry) {
            isHungry = false;
            System.out.println(String.format("\t%s %s ест %s", getType().toString(), getName(), food.getProductName()));
            food.consume();
            return true;
        }
        System.out.println(String.format("\t%s %s не хочет есть", getType().toString(), getName()));
        return false;
    }

    @Override
    public void makeSound() {
        System.out.println(String.format("\t%s %s кричит: %s - дурак!", getType().toString(), getName(), getName()));
    }

    @Override
    public void jump() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s прыгает", getType().toString(), getName()));
        }
    }
        
}