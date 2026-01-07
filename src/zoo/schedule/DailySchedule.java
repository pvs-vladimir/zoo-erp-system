package zoo.schedule;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import zoo.schedule.tasks.Task;

public class DailySchedule {
    private String date;
    private int taskCount;
    private final Map<TimeSlot, List<Task>> schedule;
    
    public DailySchedule(String date) {
        this.date = date;
        this.taskCount = 0;
        this.schedule = new TreeMap<>();
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public Map<TimeSlot, List<Task>> getAllTasks() {
        return schedule;
    }

    public int getTaskCount() {
        return taskCount;
    }

    public void addTask(TimeSlot time, Task task) {
        schedule.computeIfAbsent(time, k -> new ArrayList<>()).add(task);
        ++taskCount;
        System.out.println(String.format("Поставлена задача на %s: %s",
                                         time.toString(), task.toString()));
    }

    public void removeTask(TimeSlot time, Task task) {
        if (schedule.containsKey(time)) {
            schedule.get(time).remove(task);
            --taskCount;
        }
    }

    public List<Task> getTimeSlotTasks(TimeSlot time) {
        return schedule.getOrDefault(time, Collections.emptyList());
    }
}
