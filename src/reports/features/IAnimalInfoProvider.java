package reports.features;

import zoo.Zoo;
import zoo.animals.Animal;
import zoo.animals.AnimalType;

public interface IAnimalInfoProvider {
    String reportAnimal(Animal animal);
    String reportAllAnimals(Zoo zoo);
    String reportIllAnimals(Zoo zoo);
    String reportAnimalsWithType(Zoo zoo, AnimalType type);
    String reportFullFeedingSchedule(Zoo zoo);
    String reportAnimalFeedingSchedule(Zoo zoo, Animal animal);
    String reportEnclosureFeedingSchedule(Zoo zoo, int enclosureNumber);
}