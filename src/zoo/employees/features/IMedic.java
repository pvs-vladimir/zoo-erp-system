package zoo.employees.features;

import zoo.animals.Animal;

public interface IMedic {
    boolean examineAnimal(Animal animal);
    void treatAnimal(Animal animal);
}