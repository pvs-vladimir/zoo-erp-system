package zoo.animals;

import zoo.foods.Food;

public abstract class Animal {
    private final AnimalType type;
    private final String name;
    private int age;

    private boolean isHealthy;
    private boolean isSleeped;
    protected boolean isHungry;

    public Animal(AnimalType type, String name, int age) {
        this.type = type;
        this.name = name;
        this.age = age;
        this.isHealthy = true;
        this.isSleeped = false;
        this.isHungry = true;
        System.out.println(String.format("Новое животное: %s %s (возраст - %d лет)",
                                         type.toString(), name, age));
    }

    public AnimalType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isHealthy() {
        return isHealthy;
    }

    public boolean isSleeped() {
        return isSleeped;
    }

    public boolean isHungry() {
        return isHungry;
    }

    public void updateLivedAge() {
        this.age++;
        System.out.println(String.format("%s %s празднует свое %d-летие!", type.toString(), name, age));
    }

    public void setHealth(boolean isHealthy) {
        this.isHealthy = isHealthy;
        String healthStatus = (isHealthy) ? "Здоров :)" : "Болен :(";
        System.out.println(String.format("%s %s сейчас %s", type.toString(), name, healthStatus));
    }

    public void sleep() {
        isSleeped = true;
        System.out.println(String.format("%s %s спит...", type.toString(), name));
        isHungry = true;
    }

    public void wakeUp() {
        isSleeped = false;
        System.out.println(String.format("%s %s проснулся!", type.toString(), name));
    }

    public void makeDailyActivities() {
        if (isHealthy && !isSleeped) {
            System.out.println(String.format("%s %s радует посетителей!", type.toString(), name));
        }
        isHungry = true;
    }

    public abstract boolean isEdible(Food food);

    public abstract boolean eat(Food food);
};