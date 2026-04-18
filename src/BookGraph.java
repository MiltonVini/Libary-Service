import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class BookGraph {
    private HashMap<Book, Set<Book>> bookGraph = new HashMap<>();

    public BookGraph() {
        bookGraph = new HashMap<>();
    }

    public void addNode(Book book) {
        bookGraph.put(book, new HashSet<>());
    }


    public void addEdges(Book node, Book edge) {
        bookGraph.get(node).add(edge);
        bookGraph.get(edge).add(node);
    }

    public Set<Book> showBookSugestions(Book node) {
        return bookGraph.get(node);
    }
}
