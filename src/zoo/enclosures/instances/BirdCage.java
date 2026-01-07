package zoo.enclosures.instances;

import zoo.animals.Animal;
import zoo.animals.instances.birds.Bird;
import zoo.enclosures.Enclosure;
import zoo.enclosures.features.ICage;
import zoo.enclosures.features.IIndoorEnclosure;

public class BirdCage extends Enclosure
    implements IIndoorEnclosure, ICage {

    public BirdCage(String name, String sizeUnit, double size, int capacity) {
        super(name, sizeUnit, size, capacity);
    }

    @Override
    public boolean isSuitableForAnimal(Animal animal) {
        return animal instanceof Bird;
    }

    @Override
    public void maintain() {
        controlTemperature();
        controlHumidity();
        cleanWindow();
        cleanCage();
        isClean = true;
        checkLock();
        System.out.println(String.format("\tВольер №%d '%s': обслужен", getNumber(), getName()));
    }

    @Override
    public void controlTemperature() {
        System.out.println(String.format("\tВольер №%d '%s': температура в норме", getNumber(), getName()));
    }

    @Override
    public void controlHumidity() {
        System.out.println(String.format("\tВольер №%d '%s': влажность в норме", getNumber(), getName()));
    }

    @Override
    public void cleanWindow() {
        System.out.println(String.format("\tВольер №%d '%s': выставочное окно протерто", getNumber(), getName()));
    }

    @Override
    public void cleanCage() {
        System.out.println(String.format("\tВольер №%d '%s': клетка вычищена", getNumber(), getName()));
    }

    @Override
    public void checkLock() {
        System.out.println(String.format("\tВольер №%d '%s': клетка надежно заперта", getNumber(), getName()));
    }
    
}