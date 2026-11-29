package TaskManager;

import java.util.UUID;

public class Task {

    private final String id;
    private String item;
    private boolean isCompleted;

    Task(String taskId, String item){
        this.item = item;
        this.id = taskId;
        this.isCompleted = false;
    }

    public String getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(){
        this.isCompleted = true;
    }

    public void setItem(String item){
        this.item = item;
    }
}
