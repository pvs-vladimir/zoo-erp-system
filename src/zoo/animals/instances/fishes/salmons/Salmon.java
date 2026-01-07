package zoo.animals.instances.fishes.salmons;

import zoo.animals.AnimalType;
import zoo.animals.features.feeds.ICarnivore;
import zoo.animals.instances.fishes.Fish;
import zoo.foods.Food;
import zoo.foods.fleshes.Flesh;
import zoo.foods.fleshes.Insect;

public class Salmon extends Fish 
    implements ICarnivore {

    public Salmon(String name, int age) {
        super(AnimalType.SALMON, name, age);
    }

    @Override
    public void makeDailyActivities() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("%s %s радует посетителей!", getType().toString(), getName()));
            swim();
        }
        isHungry = true;
    }

    @Override
    public boolean isEdible(Food food) {
        return food instanceof Insect;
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
    
}