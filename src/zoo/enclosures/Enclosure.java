package zoo.enclosures;

import java.util.ArrayList;
import java.util.List;
import zoo.animals.Animal;

public abstract class Enclosure {
    private static int nextNumber = 0;
    private final int number;
    private final String name;
    private final String sizeUnit;
    private final double size;
    private final int capacity;

    protected boolean isClean;

    private final List<Animal> inhabitants;

    public Enclosure(String name, String sizeUnit, double size, int capacity) {
        this.number = ++nextNumber;
        this.name = name;
        this.sizeUnit = sizeUnit;
        this.size = size;
        this.capacity = capacity;
        this.isClean = true;
        this.inhabitants = new ArrayList<>();
        System.out.println(String.format("Новый вольер %d: '%s' (размер - %.1f %s, вместимость - %d особей)",
                           number, name, size, sizeUnit, capacity));
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public String getSizeUnit() {
        return sizeUnit;
    }

    public double getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isClean() {
        return isClean;
    }

    public List<Animal> getInhabitants() {
        return inhabitants;
    }

    public void maintain() {
        isClean = true;
    }

    public void use() {
        isClean = false;
    }

    public boolean addAnimal(Animal animal) {
        if (!isSuitableForAnimal(animal)) {
            return false;
        }

        if (inhabitants.size() < capacity) {
            inhabitants.add(animal);
            System.out.println(String.format("Вольер №%d '%s': добавлен %s %s",
                               number, name, animal.getType(), animal.getName()));
            return true;
        } else {
            System.out.println(String.format("Вольер №%d '%s' полон!", number, name));
        }
        return false;
    }

    public abstract boolean isSuitableForAnimal(Animal animal);
}