import java.util.LinkedList;
import java.util.Queue;

class Node {
    Book book;
    Node left;
    Node right;

    public Node(Book book) {
        this.book = book;
        left = null;
        right = null;
    }
}

class DFS {
    public static Book recursiveSearch(Node node, String title) {
        if (node == null) {
            System.out.println("Nó nulo (voltando)");
            return null;
        }

        System.out.println("Visitando: " + node.book.getTitle());

        if (node.book.getTitle().equalsIgnoreCase(title)) {
            System.out.println(">>> ENCONTRADO: " + node.book.getTitle());
            return node.book;
        }

        System.out.println("Indo para esquerda de: " + node.book.getTitle());
        Book found = recursiveSearch(node.left, title); // tenta achar na esquerda

        // verifica se deu certo
        if (found != null) {
            return found;
        }

        // se não achou, tenta direita
        System.out.println("Indo para direita de: " + node.book.getTitle());
        return recursiveSearch(node.right, title);
    }
}

class BFS {
    public static Book search(Node root, String title) {
        if (root == null) {
            System.out.println("Árvore vazia");
            return null;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        System.out.println("Iniciando BFS...\n");

        while (!queue.isEmpty()) {
            Node node = queue.poll(); // remove da fila

            //Verifica se é o livro buscado
            if (node.book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(">>> ENCONTRADO: " + node.book.getTitle());
                return node.book;
            }

            if (node.left != null) {
                System.out.println("Adicionando à fila (esquerda): " + node.left.book.getTitle());
                queue.add(node.left);
            }
            if (node.right != null) {
                System.out.println("Adicionando à fila (direita): " + node.right.book.getTitle());
                queue.add(node.right);
            }
        }
        System.out.println("Livro não encontrado.");
        return null;
    }
}

public class BookBinaryTree {
    Node root;

    public BookBinaryTree() {
        root = null;
    }

    public void insert(Book book) {
        root = recursiveInsert(root, book);
    }

    public Node recursiveInsert(Node actualNode, Book book) {
        if (actualNode == null) {
            return new Node(book);
        }

        System.out.println(book);

        int compare = book.getTitle().compareToIgnoreCase(actualNode.book.getTitle());

        // Caso o título seja igual, utiliza o ‘id’ do livro como desempate
        if (compare == 0) {
            compare = Integer.compare(book.getId(), root.book.getId());
        }

        if (compare < 0) {
            actualNode.left = recursiveInsert(actualNode.left, book);
        } else if (compare > 0) {
            actualNode.right = recursiveInsert(actualNode.right, book);
        }

        return actualNode;
    }

    public void printTreeStructure(Node node, String prefix, boolean isLeft) {
        if (node == null) return;

        System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.book.getTitle());

        printTreeStructure(node.left, prefix + (isLeft ? "│   " : "    "), true);
        printTreeStructure(node.right, prefix + (isLeft ? "│   " : "    "), false);
    }

    public void showBookBinaryTree() {
        printTreeStructure(root, "", false);
    }

    public Book searchUsingDFS(String title) {
        return DFS.recursiveSearch(root, title);
    }

    public Book searchUsingBFS(String title) {
        return BFS.search(root, title);
    }

}
