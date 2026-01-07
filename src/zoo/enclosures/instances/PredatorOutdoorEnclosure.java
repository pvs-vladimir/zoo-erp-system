package zoo.enclosures.instances;

import zoo.animals.Animal;
import zoo.animals.instances.mammals.lions.Lion;
import zoo.enclosures.Enclosure;
import zoo.enclosures.features.ICage;
import zoo.enclosures.features.IOutdoorEnclosure;

public class PredatorOutdoorEnclosure extends Enclosure
    implements IOutdoorEnclosure, ICage {

    public PredatorOutdoorEnclosure(String name, String sizeUnit, double size, int capacity) {
        super(name, sizeUnit, size, capacity);
    }

    @Override
    public boolean isSuitableForAnimal(Animal animal) {
        return animal instanceof Lion; // Todo: universal for open-air warm-blooded predators
    }

    @Override
    public void maintain() {
        cleanLawn();
        cleanCage();
        isClean = true;
        checkLock();
        checkFence();
        System.out.println(String.format("\tВольер №%d '%s': обслужен", getNumber(), getName()));
    }

    @Override
    public void cleanLawn() {
        System.out.println(String.format("\tВольер №%d '%s': лужайка убрана", getNumber(), getName()));
    }

    @Override
    public void checkFence() {
        System.out.println(String.format("\tВольер №%d '%s': забор в порядке", getNumber(), getName()));
    }

    @Override
    public void cleanCage() {
        System.out.println(String.format("\tВольер №%d '%s': решетка очищена", getNumber(), getName()));
    }

    @Override
    public void checkLock() {
        System.out.println(String.format("\tВольер №%d '%s': клетка надежно заперта", getNumber(), getName()));
    }
}