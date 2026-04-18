import java.util.ArrayList;
import java.util.List;

public class User {
    private static int COUNTER = 1;

    private int id;
    private String name;
    private StackTrace stackTrace;
    private List<Book> queuedBooks;

    public User(String name) {
        this.id = COUNTER++;
        this.name = name;
        this.stackTrace = new StackTrace();
        this.queuedBooks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addStackTrace(String action) {
        stackTrace.add(action);
    }

    public void getUserLastAction() {
        System.out.println(stackTrace.peek());
    }

    public void addBookToQueueHistory(Book book) {
        queuedBooks.add(book);
    }

    public void showQueueHistory() {
        if (queuedBooks.isEmpty()) {
            System.out.println("Usuário não entrou em nenhuma fila.");
            return;
        }

        System.out.println("Histórico de filas de " + name + ":");
        for (Book book : queuedBooks) {
            System.out.println("- " + book.getTitle());
        }
    }

    public Book getUserLastBook() {
        if (queuedBooks.isEmpty()) return null;
        return queuedBooks.getLast();
    }
}