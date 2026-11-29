package TaskManager;

import java.util.HashMap;
import java.util.Map;

public class Person {
    private final String name;
    private Map<String,Task> tasks = new HashMap<>();

    public Person(String name) {
        this.name = name;
    }

    public void getTasks() {
        tasks.forEach((key,value)->{
            System.out.println(key+": "+value.getItem());
        });
    }

    public void addTasks(String taskId, Task task){
        tasks.put(taskId,task);
    }

    public void markComplete(String id){
        Task t = tasks.get(id);
        if(t == null){
            System.out.println("Task does not exist");
            return;
        }
        if(t.isCompleted()){
            System.out.println("Task already completed");
            return;
        }
        t.setCompleted();
    }

    public void editTaskItem(String id, String item){
        Task t = tasks.get(id);
        if(t == null){
            System.out.println("Task does not exist");
            return;
        }
        t.setItem(item);
    }
}
