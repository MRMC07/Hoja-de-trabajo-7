public class BinaryTree<E extends Association<String, String>> {

    public Node<E> root;

    public void insert(E data) {
        root = insertRec(root, data);
    }

    private Node<E> insertRec(Node<E> node, E data) {
        if (node == null) {
            return new Node<>(data);
        }

        if (data.key.compareTo(node.data.key) < 0) {
            node.left = insertRec(node.left, data);
        } else {
            node.right = insertRec(node.right, data);
        }

        return node;
    }

    public String search(String key) {
        Node<E> temp = root;

        while (temp != null) {
            if (key.equals(temp.data.key)) {
                return temp.data.value;
            }

            if (key.compareTo(temp.data.key) < 0) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }

        return null;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node<E> node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println("(" + node.data.key + ", " + node.data.value + ")");
            inorderRec(node.right);
        }
    }
}