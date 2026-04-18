public class Book {
    private static int COUNTER = 1;

    private int id;
    private String author;
    private String title;
    private String publicationYear;
    private WaitingQueue queue;

    public Book(String author, String title, String publicationYear) {
        this.id = COUNTER++;
        this.author = author;
        this.title = title;
        this.publicationYear = publicationYear;
        this.queue = new WaitingQueue();
    }

    public int getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void getNextInQueue() {
        User user = queue.peek();

        if (user == null) {
            System.out.println("Não há filas atualmente para o livro " + this.getTitle());
            return;
        }

        System.out.println("Usuário: " + user.getName() +
                " é o próximo da fila para emprestar o livro " + this.getTitle());
    }

    public void addUserInQueue(User user) {
        queue.add(user);
        user.addBookToQueueHistory(this);
        user.addStackTrace("Entrou na fila do Livro " + this.getTitle());
    }

    public void removeUserFromQueue() {
        System.out.println("Livro " + this.getTitle() + " foi devolvido");
        queue.remove();
    }

    public String getDeatails() {
        return this.toString();
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", title='" + title + '\'' +
                ", year='" + publicationYear + '\'' +
                '}';
    }
}