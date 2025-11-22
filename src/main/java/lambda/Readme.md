# Lambdas, Callbacks, and Anonymous Functions
_A cross-language mental model (Java • Python • JavaScript)_

## 1. Big Picture

All three (Java lambdas, Python lambdas, JavaScript callbacks/arrow functions) are about the same core idea:

> **Pass behavior (code) as a value** into other code.

But each language does this in its own way.

---

## 2. Mental Model per Language

### Java – Lambda Expressions

**Key idea:**  
A Java lambda is a **compact way to implement a functional interface** (exactly one abstract method) and pass it as behavior.

```java
@FunctionalInterface
interface TaskAction {
    void perform(String taskName);
}

public class TodoApp {
    // ...

    public void processTasks(TaskAction action) {
        for (String task : tasks) {
            action.perform(task);
        }
    }

    public static void main(String[] args) {
        TodoApp app = new TodoApp();
        // add tasks...

        // Anonymous class (old way)
        app.processTasks(new TaskAction() {
            @Override
            public void perform(String taskName) {
                System.out.println("TASK: " + taskName);
            }
        });

        // Lambda (new way)
        app.processTasks(taskName -> System.out.println("TASK: " + taskName));
    }
}
```

### Concepts to remember:

+ Functional interface = interface with one abstract method (e.g., Runnable, Callable, Function, Predicate, custom interfaces with @FunctionalInterface).

+ A lambda is always tied to a target functional interface type.

    + The compiler infers the parameter and return types from that target (TaskAction, Function<T,R>, etc.).

+ You’re effectively saying:

“Here is the body of that single abstract method.”

### Examples of common functional interfaces:

+ Runnable → void run()

+ Supplier<T> → T get()

+ Consumer<T> → void accept(T t)

+ Function<T,R> → R apply(T t)

+ Predicate<T> → boolean test(T t)

+ BinaryOperator<T> → T apply(T a, T b)

## Lambda usage patterns:

+ Passing behavior into methods (processTasks, stream operations: filter, map, forEach).

+ Event handlers, callbacks, executors, custom strategies, etc.

One-Sentence Summaries

## Java lambda:
“A Java lambda is a compact way to implement a functional interface and pass behavior into methods.”