package lambda;

import java.util.LinkedList;
import java.util.List;

public class TodoAppRunner {

    public static void main(String[] args) {

        TodoApp todo_app_object = new TodoApp(new LinkedList<>(List.of(
        "Write blog post",
        "Study Java lambdas",
        "Go for a walk"))
        );

        // -------------------------------
        // 1) Pre-Java-8 style: Anonymous class
        // -------------------------------
//        System.out.println("=== Using anonymous class (no lambda) ===");
//        todo_app_object.processTasks(new lambda.TaskAction() {
//            @Override
//            public void perform(String taskName) {
//                System.out.println("TASK (UPPERCASE): " + taskName.toUpperCase());
//            }
//        });

        // -------------------------------
        // 2) Java 8+ style: Lambda expression
        // -------------------------------
        System.out.println("\n=== Using lambda (simple print) ===");
        todo_app_object.processTasks(taskName -> System.out.println("Task: " + taskName));

        // -------------------------------
        // 3) Lambda with more logic
        // -------------------------------
//        System.out.println("\n=== Using lambda with conditional logic ===");
//        todo_app_object.processTasks(taskName -> {
//            if (taskName.contains("Java")) {
//                System.out.println("[LEARNING TASK] " + taskName);
//            } else {
//                System.out.println("[OTHER TASK] " + taskName);
//            }
//        });

        // -------------------------------
        // 4) Method reference (lambda shorthand)
        // -------------------------------
        System.out.println("\n=== Using method reference ===");
        todo_app_object.processTasks(System.out::println);
    }
}
