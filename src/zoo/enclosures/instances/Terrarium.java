package zoo.enclosures.instances;

import zoo.animals.Animal;
import zoo.animals.instances.reptilies.snakes.Snake;
import zoo.enclosures.Enclosure;
import zoo.enclosures.features.IIndoorEnclosure;

public class Terrarium extends Enclosure 
    implements IIndoorEnclosure {

    public Terrarium(String name, String sizeUnit, double size, int capacity) {
        super(name, sizeUnit, size, capacity);
    }

    @Override
    public boolean isSuitableForAnimal(Animal animal) {
        return animal instanceof Snake;
    }

    @Override
    public void maintain() {
        controlTemperature();
        controlHumidity();
        cleanWindow();
        isClean = true;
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

}