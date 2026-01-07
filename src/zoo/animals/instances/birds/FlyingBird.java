package zoo.animals.instances.birds;

import zoo.animals.AnimalType;
import zoo.animals.features.movements.IFlyable;

public abstract class FlyingBird extends Bird 
    implements IFlyable {

    public FlyingBird(AnimalType type, String name, int age) {
        super(type, name, age);
    }

    @Override
    public void fly() {
        if (isHealthy() && !isSleeped()) {
            System.out.println(String.format("\t%s %s летает", getType().toString(), getName()));
        }
    }
    
}