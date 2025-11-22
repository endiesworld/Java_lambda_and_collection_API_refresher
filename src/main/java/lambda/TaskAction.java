package lambda;

@FunctionalInterface
public interface TaskAction {
    void perform(String taskName);
}
