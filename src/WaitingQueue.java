import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class WaitingQueue {
    private LinkedList<User> bookWaitingQueue = new LinkedList<>();

    public void add(User user) {
        bookWaitingQueue.addLast(user);
    }

    public void remove() {
        bookWaitingQueue.removeFirst();
    }

    private boolean isEmpty() {
        return bookWaitingQueue.isEmpty();
    }

    User peek() {
        if (!this.isEmpty()) {
            return bookWaitingQueue.peek();
        }

        System.out.println("Queue is empty");
        return null;
    }
}
