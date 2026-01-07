package zoo.animals.instances.reptilies.snakes;

import zoo.animals.Animal;
import zoo.animals.AnimalType;
import zoo.animals.features.ISoundable;
import zoo.animals.features.feeds.ICarnivore;
import zoo.animals.features.movements.ICrawlable;
import zoo.foods.Food;
import zoo.foods.fleshes.Flesh;
import zoo.foods.fleshes.Rodent;

public class Snake extends Animal
    implements ISoundable, ICarnivore, ICrawlable {

    public Snake(String name, int age) {
        super(AnimalType.SNAKE, name, age);
    }

    @Override
    public void makeDailyActivities() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("%s %s радует посетителей!", getType().toString(), getName()));
            crawl();
            makeSound();
        }
        isHungry = true;
    }

    @Override
    public boolean isEdible(Food food) {
        return food instanceof Rodent;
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
        System.out.println(String.format("\t%s %s шипит", getType().toString(), getName()));
    }

    @Override
    public void crawl() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s ползет", getType().toString(), getName()));
        }
    }
    
}