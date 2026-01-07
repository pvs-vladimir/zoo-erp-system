package reports.features;

import zoo.Zoo;
import zoo.employees.Employee;
import zoo.employees.EmployeeType;
import zoo.schedule.tasks.TaskType;

public interface IEmployeeInfoProvider {
    String reportEmployee(Employee employee);
    String reportAllEmployees(Zoo zoo);
    String reportEmployeesWithType(Zoo zoo, EmployeeType type);
    String reportFullDailySchedule(Zoo zoo);
    String reportTaskTypeSchedule(Zoo zoo, TaskType type);
}