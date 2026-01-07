package zoo.animals.instances.birds;

import zoo.animals.Animal;
import zoo.animals.AnimalType;
import zoo.animals.features.ISoundable;
import zoo.animals.features.movements.IWalkable;

public abstract class Bird extends Animal 
    implements ISoundable, IWalkable {

    public Bird(AnimalType type, String name, int age) {
        super(type, name, age);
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