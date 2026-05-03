import java.util.*;

public class Library {
    private List<Book> books = new LinkedList<>();
    private BookGraph bookGraph = new BookGraph();
    private BookBinaryTree bookBinaryTree = new BookBinaryTree();
    private List<User> users = new ArrayList<>();


    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("There are no saved books ");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Talvez o grafo agora seja agora a única forma de salvar os livros?
    public void addBook(Book data) {
        books.addLast(data);
        bookGraph.addNode(data);
    }

    public Book findBookById(int id) {
        int left = 0;
        int right = books.size() - 1;

        while (left <= right) {
            int middle = (left + right) / 2;
            Book midBook = books.get(middle);

            if (midBook.getId() == id ) {
                return midBook;
            } else if (midBook.getId() < id) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return null;
    }


    public void removeBook(Book data) {
        books.remove(data);
    }

    public void addBooksSugestions(Book book, Book sugestion) {
        bookGraph.addEdges(book, sugestion);
    }

    public void showBookSugestion(Book book) {
        Set<Book> suggestions = bookGraph.showBookSugestions(book);

        if (suggestions.isEmpty()) {
            System.out.println("Nao ha sugestoes para o livro: " + book.getTitle());
            return;
        }

        System.out.println("Sugestoes para " + book.getTitle() + ":");
        for (Book suggestion : suggestions) {
            System.out.println("- " + suggestion.getTitle());
        }
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void showAllUsers() {
        if (users.isEmpty()) {
            System.out.println("Não há usuários cadastrados.");
            return;
        }

        for (User user : users) {
            System.out.println("ID: " + user.getId() + " | Nome: " + user.getName());
        }
    }

    public User findUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public void insertBookInBinaryTree(Book book) {
        bookBinaryTree.insert(book);
    }

    public void showBookBinaryTree() {
        bookBinaryTree.showBookBinaryTree();
    }

    public Book searchBookInBinaryTreeWithDFS(String title) {
        return bookBinaryTree.searchUsingDFS(title);
    }

    public Book searchBookInBinaryTreeWithBFS(String title) {
        return  bookBinaryTree.searchUsingBFS(title);
    }

    public Map<Book, Integer> searchBookGraphWithdjikstra(Book origin) {
        return bookGraph.djikstraSearch(bookGraph.getGraph(), origin);
    }
}
