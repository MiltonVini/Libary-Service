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

}
