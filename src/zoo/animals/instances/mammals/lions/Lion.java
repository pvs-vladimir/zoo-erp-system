package zoo.animals.instances.mammals.lions;

import zoo.animals.Animal;
import zoo.animals.AnimalType;
import zoo.animals.features.ISoundable;
import zoo.animals.features.feeds.ICarnivore;
import zoo.animals.features.movements.IClimbable;
import zoo.animals.features.movements.IJumpable;
import zoo.animals.features.movements.IWalkable;
import zoo.foods.Food;
import zoo.foods.fleshes.Flesh;
import zoo.foods.fleshes.Meat;

public class Lion extends Animal 
    implements ISoundable, ICarnivore, IClimbable, IJumpable, IWalkable {
    
    public Lion(String name, int age) {
        super(AnimalType.LION, name, age);
    }

    @Override
    public void makeDailyActivities() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("%s %s радует посетителей!", getType().toString(), getName()));
            walk();
            run();
            jump();
            climb();
            makeSound();
        }
        isHungry = true;
    }

    @Override
    public boolean isEdible(Food food) {
        return food instanceof Meat;
    }

    @Override
    public boolean eat(Food food) {
        if (isEdible(food)) {
            System.out.println(String.format("\t%s %s получил свой корм", getType().toString(), getName()));
            return eatFlesh((Flesh)food);
        }
        System.out.println(String.format("\t%s не ест %s", getType().toString(), food.getProductName()));
        return false;
    }

    @Override
    public boolean eatFlesh(Flesh food) {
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
        System.out.println(String.format("\t%s %s ревет", getType().toString(), getName()));
    }

    @Override
    public void climb() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s карабкается", getType().toString(), getName()));
        }
    }

    @Override
    public void jump() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s прыгает", getType().toString(), getName()));
        }
    }

    @Override
    public void walk() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s ходит", getType().toString(), getName()));
        }
    }

    @Override
    public void run() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s бегает", getType().toString(), getName()));
        }
    }
}