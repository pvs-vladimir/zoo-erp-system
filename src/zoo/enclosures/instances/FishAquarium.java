package zoo.enclosures.instances;

import zoo.animals.Animal;
import zoo.animals.instances.fishes.Fish;
import zoo.enclosures.Enclosure;
import zoo.enclosures.features.IAquarium;

public class FishAquarium extends Enclosure 
    implements IAquarium {

    public FishAquarium(String name, String sizeUnit, double size, int capacity) {
        super(name, sizeUnit, size, capacity);
    }

    @Override
    public boolean isSuitableForAnimal(Animal animal) {
        return animal instanceof Fish;
    }

    @Override
    public void maintain() {
        cleanAquarium();
        changeWater();
        controlWaterParameters();
        isClean = true;
        System.out.println(String.format("\tВольер №%d '%s': обслужен", getNumber(), getName()));
    }

    @Override
    public void fillWater() {
        System.out.println(String.format("\tВольер №%d '%s': наполнен водой", getNumber(), getName()));
    }

    @Override
    public void changeWater() {
        System.out.println(String.format("\tВольер №%d '%s': вода обновлена", getNumber(), getName()));
    }

    @Override
    public void controlWaterParameters() {
        System.out.println(String.format("\tВольер №%d '%s': качество воды в порядке", getNumber(), getName()));
    }

    @Override
    public void cleanAquarium() {
        System.out.println(String.format("\tВольер №%d '%s': очищен", getNumber(), getName()));
    }
}