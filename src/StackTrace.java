import java.util.LinkedList;

public class StackTrace {
    private LinkedList<String> stackTrace = new LinkedList<>();

    public void add(String action) {
        stackTrace.addFirst(action);
    }

    public void remove() {
        stackTrace.removeLast();
    }

    public boolean isEmpty() {
        return stackTrace.isEmpty();
    }

    public String peek() {
        return stackTrace.peek();
    }
}
