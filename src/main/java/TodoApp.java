import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class TodoApp {

    private Deque<String> tasks = null ;

    TodoApp(LinkedList<String> tasks) {
        this.tasks = tasks;
    }

    void addTask(String task) {
        tasks.add(task);
    }

    public void processTasks(TaskAction action) {
        while (!tasks.isEmpty()) {
            //action.perform(tasks.poll());
            String task = tasks.remove();
            System.out.println("Task: " + task + " done and removed from queue");
        }
    }
}
