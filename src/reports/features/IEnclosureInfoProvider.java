package reports.features;

import zoo.Zoo;
import zoo.enclosures.Enclosure;

public interface IEnclosureInfoProvider {
    String reportEnclosure(Enclosure enclosure);
    String reportAllEnclosures(Zoo zoo);
    String reportFullCleaningSchedule(Zoo zoo);
    String reportEnclosureCleaningSchedule(Zoo zoo, int enclosureNumber);
}