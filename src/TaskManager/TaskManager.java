package TaskManager;

public class TaskManager {
    public static void main(String[] args) {
        Person p1 = new Person("Anish");
        p1.addTasks("1", new Task("1","Wake up early tomorrow"));

        p1.editTaskItem("2","Do DSA");
        p1.editTaskItem("1","Do DSA");
        p1.getTasks();
    }
}
