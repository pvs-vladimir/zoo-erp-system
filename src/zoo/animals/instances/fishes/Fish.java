package zoo.animals.instances.fishes;

import zoo.animals.Animal;
import zoo.animals.AnimalType;
import zoo.animals.features.movements.ISwimmable;

public abstract class Fish extends Animal 
    implements ISwimmable {
    
    public Fish(AnimalType type, String name, int age) {
        super(type, name, age);
    }

    @Override
    public void swim() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s плывет", getType().toString(), getName()));
        }
    }

}