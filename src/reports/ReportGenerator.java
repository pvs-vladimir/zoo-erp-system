package reports;

import java.io.FileWriter;
import java.io.IOException;
import zoo.Zoo;

public abstract class ReportGenerator {
    protected String report = null;

    public String getReport() {
        return report;
    }

    public void showReport() {
        System.out.println(report);
    }

    public boolean saveReport(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(report);
        } catch (IOException e) {
            return false;
        }
        return true;
    }

    public abstract void makeReport(Zoo zoo);
    
}