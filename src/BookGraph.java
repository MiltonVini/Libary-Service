import java.util.*;

public class BookGraph {
    private HashMap<Book, Set<Book>> bookGraph = new HashMap<>();

    public BookGraph() {
        bookGraph = new HashMap<>();
    }

    public HashMap<Book, Set<Book>> getGraph() {
        return bookGraph;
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

    public Map<Book, Integer> djikstraSearch(HashMap<Book, Set<Book>> bookGraph, Book origin) {
        Map<Book, Integer> distancias = new HashMap<>();
        Queue<Book> fila = new LinkedList<>();

        distancias.put(origin, 0); // como não temos pesos entre os nós, o peso padrão é 0
        fila.add(origin);

        while (!fila.isEmpty()) {
            Book atual = fila.poll();
            int distanciaAtual = distancias.get(atual);

            for (Book vizinho : bookGraph.getOrDefault(atual, new HashSet<>())) {
                if (!distancias.containsKey(vizinho)) {
                    distancias.put(vizinho, distanciaAtual + 1);
                    fila.add(vizinho);
                }
            }
        }

        return distancias;

    }
}
