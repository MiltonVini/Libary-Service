import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        Book book1 = new Book("Robert C. Martin", "Código Limpo: Habilidades Práticas do Agile Software", "2009");
        Book book2 = new Book("Eric Evans", "Domain-Driven Design: Atacando as Complexidades no Coração do Software", "2016");
        Book book3 = new Book("Aditya Y. Bhargava", "Entendendo Algoritmos: Um Guia Ilustrado para Programadores e Outros Curiosos", "2017");
        Book book4 = new Book("J.R.R. Tolkien", "O Senhor dos Anéis: As Duas Torres", "1954");
        Book book5 = new Book("J.R.R. Tolkien", "O Senhor dos Anéis: O Retorno do Rei", "1955");
        Book book6 = new Book("George R. R. Martin", "A Fúria dos Reis", "1998");
        Book book7 = new Book("George R. R. Martin", "A Tormenta de Espadas", "2000");
        Book book8 = new Book("George R. R. Martin", "O Festim dos Corvos", "2005");
        Book book9 = new Book("George R. R. Martin", "A Dança dos Dragões", "2011");
        Book book10 = new Book("Suzanne Collins", "Jogos Vorazes", "2008");
        Book book11 = new Book("Suzanne Collins", "Em Chamas", "2009");
        Book book12 = new Book("Suzanne Collins", "A Esperança", "2010");
        Book book13 = new Book("James Dashner", "Correr ou Morrer", "2009");
        Book book14 = new Book("James Dashner", "Prova de Fogo", "2010");
        Book book15 = new Book("James Dashner", "A Cura Mortal", "2011");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        library.addBook(book6);
        library.addBook(book7);
        library.addBook(book8);
        library.addBook(book9);
        library.addBook(book10);
        library.addBook(book11);
        library.addBook(book12);
        library.addBook(book13);
        library.addBook(book14);
        library.addBook(book15);

        library.insertBookInBinaryTree(book1);
        library.insertBookInBinaryTree(book2);
        library.insertBookInBinaryTree(book3);
        library.insertBookInBinaryTree(book4);
        library.insertBookInBinaryTree(book5);
        library.insertBookInBinaryTree(book6);
        library.insertBookInBinaryTree(book7);
        library.insertBookInBinaryTree(book8);
        library.insertBookInBinaryTree(book9);
        library.insertBookInBinaryTree(book10);
        library.insertBookInBinaryTree(book11);
        library.insertBookInBinaryTree(book12);
        library.insertBookInBinaryTree(book13);
        library.insertBookInBinaryTree(book14);
        library.insertBookInBinaryTree(book15);

// ==========================
// 📚 LIVROS TÉCNICOS (clique)
// ==========================
        library.addBooksSugestions(book1, book2);
        library.addBooksSugestions(book2, book1);

        library.addBooksSugestions(book1, book3);
        library.addBooksSugestions(book3, book1);

        library.addBooksSugestions(book2, book3);
        library.addBooksSugestions(book3, book2);

// ==========================
// 🧙‍♂️ FANTASIA (GRRM)
// ==========================
        library.addBooksSugestions(book6, book7);
        library.addBooksSugestions(book7, book6);

        library.addBooksSugestions(book6, book8);
        library.addBooksSugestions(book8, book6);

        library.addBooksSugestions(book6, book9);
        library.addBooksSugestions(book9, book6);

        library.addBooksSugestions(book7, book8);
        library.addBooksSugestions(book8, book7);

        library.addBooksSugestions(book7, book9);
        library.addBooksSugestions(book9, book7);

        library.addBooksSugestions(book8, book9);
        library.addBooksSugestions(book9, book8);

// ==========================
// 🧙‍♂️ TOLKIEN
// ==========================
        library.addBooksSugestions(book4, book5);
        library.addBooksSugestions(book5, book4);

// ==========================
// 🧙‍♂️ GRRM ↔ TOLKIEN (mesmo gênero)
// ==========================
        library.addBooksSugestions(book6, book4);
        library.addBooksSugestions(book4, book6);

        library.addBooksSugestions(book6, book5);
        library.addBooksSugestions(book5, book6);

        library.addBooksSugestions(book7, book4);
        library.addBooksSugestions(book4, book7);

        library.addBooksSugestions(book7, book5);
        library.addBooksSugestions(book5, book7);

        library.addBooksSugestions(book8, book4);
        library.addBooksSugestions(book4, book8);

        library.addBooksSugestions(book8, book5);
        library.addBooksSugestions(book5, book8);

        library.addBooksSugestions(book9, book4);
        library.addBooksSugestions(book4, book9);

        library.addBooksSugestions(book9, book5);
        library.addBooksSugestions(book5, book9);

// ==========================
// 🔥 JOGOS VORAZES (clique)
// ==========================
        library.addBooksSugestions(book10, book11);
        library.addBooksSugestions(book11, book10);

        library.addBooksSugestions(book10, book12);
        library.addBooksSugestions(book12, book10);

        library.addBooksSugestions(book11, book12);
        library.addBooksSugestions(book12, book11);

// ==========================
// 🏃 MAZE RUNNER (clique)
// ==========================
        library.addBooksSugestions(book13, book14);
        library.addBooksSugestions(book14, book13);

        library.addBooksSugestions(book13, book15);
        library.addBooksSugestions(book15, book13);

        library.addBooksSugestions(book14, book15);
        library.addBooksSugestions(book15, book14);

// ==========================
// 🔗 DISTOPIA ↔ DISTOPIA
// ==========================
        library.addBooksSugestions(book10, book13);
        library.addBooksSugestions(book13, book10);

        library.addBooksSugestions(book11, book14);
        library.addBooksSugestions(book14, book11);

        library.addBooksSugestions(book12, book15);
        library.addBooksSugestions(book15, book12);

        int option = -1;

        while (option != 0) {
            System.out.println("\n=== SISTEMA DA BIBLIOTECA ===");
            System.out.println("1 - Administrador");
            System.out.println("2 - Leitor");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            option = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (option) {
                case 1:
                    adminMenu(library, scanner);
                    break;
                case 2:
                    readerMenu(library, scanner);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }

    public static void adminMenu(Library library, Scanner scanner) {
        int option = -1;

        while (option != 0) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Criar sugestão entre livros");
            System.out.println("3 - Listar livros");
            System.out.println("4 - Listar árvore binária dos livros");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Autor: ");
                    String author = scanner.nextLine();

                    System.out.print("Título: ");
                    String title = scanner.nextLine();

                    System.out.print("Ano: ");
                    String year = scanner.nextLine();

                    Book newBook = new Book(author, title, year);
                    library.addBook(newBook);

                    System.out.println("Livro cadastrado!");
                    break;
                case 2:
                    System.out.print("Id do livro base: ");
                    int base = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Id do livro sugerido: ");
                    int suggested = scanner.nextInt();
                    scanner.nextLine();

                    Book book1 = library.findBookById(base);
                    Book book2 = library.findBookById(suggested);

                    if (book1 != null && book2 != null) {
                        library.addBooksSugestions(book1, book2);
                        System.out.println("Sugestão criada!");
                    } else {
                        System.out.println("Livro não encontrado.");
                    }
                    break;
                case 3:
                    library.showAllBooks();
                    break;
                case 4:
                    library.showBookBinaryTree();
            }

        }
    }

    public static void readerMenu(Library library, Scanner scanner) {
        System.out.println("=== LOGIN / CADASTRO ===");
        System.out.print("Digite seu nome: ");
        String name = scanner.nextLine();
        User actualReader = new User(name);
        library.addUser(actualReader);

        int option = -1;

        while (option != 0) {
            System.out.println("\n=== MENU LEITOR ===");
            System.out.println("1 - Ver livros");
            System.out.println("2 - Ver sugestões de um livro");
            System.out.println("3 - Entrar na fila de um livro");
            System.out.println("4 - Devolver um livro");
            System.out.println("5 - Ver fila de um livro");
            System.out.println("6 - Ver sua última ação");
            System.out.println("7 - Buscar livro por título (DFS)");
            System.out.println("8 - Buscar livro por título (BFS)");
            System.out.println("9 - Buscar recomendações com Dijkstra");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    int showBookDetailsOption;
                    library.showAllBooks();
                    actualReader.addStackTrace("Leitor verificou a lista de livros disponíveis");

                    while (true) {
                        System.out.println("Digite id de um livro para ver detalhes sobre ele ou 0 para voltar");
                        showBookDetailsOption = scanner.nextInt();
                        scanner.nextLine();

                        if (showBookDetailsOption == 0) {
                            break;
                        }

                        Book bookToShowDetails = library.findBookById(showBookDetailsOption);

                        if (bookToShowDetails != null) {
                            System.out.println(bookToShowDetails.getDeatails());
                            actualReader.addStackTrace("Leitor visualizou Livro: " + bookToShowDetails.getTitle());
                        } else {
                            System.out.println("Livro não encontrado.");
                        }
                    }

                    break;
                case 2:
                    int suggestionOption = -1;
                    while (suggestionOption != 0) {
                        System.out.println("1 - Com base na sua última leitura");
                        System.out.println("2 - Selecione um livro de seu interesse");
                        System.out.println("0 - Voltar");
                        suggestionOption = scanner.nextInt();
                        scanner.nextLine();

                        switch (suggestionOption) {
                            case 2:
                                System.out.print("Id do Livro: ");
                                int bookIdToShowSuggestions = scanner.nextInt();
                                scanner.nextLine();

                                Book bookToShowSuggestions = library.findBookById(bookIdToShowSuggestions);
                                library.showBookSugestion(bookToShowSuggestions);
                                actualReader.addStackTrace("Leitor visualizou sugestões de livros de acordo com o livro: " + bookToShowSuggestions.getTitle());
                                break;
                            case 1:
                                Book userLastBook = actualReader.getUserLastBook();
                                if (userLastBook != null) {
                                    library.showBookSugestion(userLastBook);
                                    actualReader.addStackTrace("Leitor visualizou sugestões de livros de acordo com a sua última leitura: " + userLastBook.getTitle());
                                } else {
                                    System.out.println("Usuário não possui última leitura");
                                }
                        }
                    }
                    break;
                case 3:
                    System.out.println("1 - Usar usuário logado");
                    System.out.println("2 - Escolher outro usuário");
                    int userChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (userChoice) {
                        case 1:
                            System.out.print("Id do Livro: ");
                            int bookId = scanner.nextInt();
                            scanner.nextLine();

                            Book bookQueue = library.findBookById(bookId);

                            if (bookQueue != null) {
                                bookQueue.addUserInQueue(actualReader);
                                System.out.println("Entrou na fila!");
                                actualReader.addStackTrace("Leitor entrou na fila para o livro: " + bookQueue.getTitle());
                            } else {
                                System.out.println("Livro não encontrado.");
                            }
                            break;
                        case 2:
                            System.out.print("Nome do Usuário: ");
                            String newUserName = scanner.nextLine();

                            User newUser = new User(newUserName);
                            library.addUser(newUser);

                            System.out.print("Id do Livro: ");
                            int bookId2 = scanner.nextInt();
                            scanner.nextLine();

                            Book bookQueue2 = library.findBookById(bookId2);

                            if (bookQueue2 != null) {
                                bookQueue2.addUserInQueue(newUser);
                                System.out.println("Entrou na fila!");
                                newUser.addStackTrace("Leitor entrou na fila para o livro: " + bookQueue2.getTitle());
                            } else {
                                System.out.println("Livro não encontrado.");
                            }
                            break;
                    }
                    break;
                case 4:
                    System.out.print("Id do Livro: ");
                    String bookToReturn = scanner.nextLine();

                    Book bookReturn = library.findBookById(Integer.parseInt(bookToReturn));

                    if (bookReturn != null) {
                        bookReturn.removeUserFromQueue();
                        actualReader.addStackTrace("Leitor saiu da fila para o livro: " + bookReturn.getTitle());
                    }
                    break;
                case 5:
                    System.out.print("Id do Livro: ");
                    String id = scanner.nextLine();

                    Book bookCheck = library.findBookById(Integer.parseInt(id));

                    if (bookCheck != null) {
                        bookCheck.getNextInQueue();
                        actualReader.addStackTrace("Leitor visualizou a fila para o livro: " + bookCheck.getTitle());
                    }
                    break;
                case 6:
                    actualReader.getUserLastAction();
                case 7:
                    System.out.print("Digite o título do livro: ");
                    String searchTitle = scanner.nextLine();

                    Book foundBook = library.searchBookInBinaryTreeWithDFS(searchTitle);

                    if (foundBook != null) {
                        System.out.println("\nLivro encontrado:");
                        System.out.println(foundBook.getDeatails());
                        actualReader.addStackTrace("[DFS] Leitor buscou e encontrou o livro: " + foundBook.getTitle());
                    } else {
                        System.out.println("\nLivro não encontrado.");
                        actualReader.addStackTrace("[DFS] Leitor buscou um livro e não encontrou: " + searchTitle);
                    }
                    break;
                case 8:
                    System.out.print("Digite o título do livro: ");
                    String searchTitleBFS = scanner.nextLine();

                    Book foundBookBFS = library.searchBookInBinaryTreeWithBFS(searchTitleBFS);

                    if (foundBookBFS != null) {
                        System.out.println("\nLivro encontrado:");
                        System.out.println(foundBookBFS.getDeatails());
                        actualReader.addStackTrace("[BFS] Leitor buscou e encontrou o livro: " + foundBookBFS.getTitle());
                    } else {
                        System.out.println("\nLivro não encontrado.");
                        actualReader.addStackTrace("[BFS] Leitor buscou um livro e não encontrou: " + searchTitleBFS);
                    }
                    break;
                case 9:
                    System.out.print("Digite o ID do livro para ver suas melhores recomendações: ");
                    int baseId = scanner.nextInt();
                    scanner.nextLine();

                    Book bookOrigin = library.findBookById(baseId);

                    if (bookOrigin == null) {
                        System.out.println("Livro não encontrado.");
                        break;
                    }

                    System.out.println("\nMostrando recomendações a partir de: " + bookOrigin.getTitle());

                    Map<Book, Integer> distances = library.searchBookGraphWithdjikstra(bookOrigin);

                    List<Book> filteredBooks = new ArrayList<>();

                    for (Book book : distances.keySet()) {
                        int distancia = distances.get(book);

                        if (distancia > 0 && distancia <= 2) {
                            filteredBooks.add(book);
                        }
                    }

                    filteredBooks.sort(Comparator.comparingInt(distances::get));

                    for (Book book : filteredBooks) {
                        System.out.println(book.getTitle() + " -> semelhança: " + distances.get(book));
                    }

            }
        }
    }
}
