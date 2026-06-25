package civiceye;
class AVLNode {

    int complaintId;
    AVLNode left, right;
    int height;

    AVLNode(int complaintId) {
        this.complaintId = complaintId;
        height = 1;
    }
}

public class AVLComplaintManager {

    AVLNode root;

    int height(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    int balance(AVLNode n) {
        return n == null ? 0 :
                height(n.left) - height(n.right);
    }

    AVLNode rightRotate(AVLNode y) {

        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {

        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    AVLNode insert(AVLNode node, int id) {

        if (node == null)
            return new AVLNode(id);

        if (id < node.complaintId)
            node.left = insert(node.left, id);

        else if (id > node.complaintId)
            node.right = insert(node.right, id);

        else
            return node;

        node.height = 1 +
                Math.max(height(node.left),
                        height(node.right));

        int balance = balance(node);

        if (balance > 1 &&
                id < node.left.complaintId)
            return rightRotate(node);

        if (balance < -1 &&
                id > node.right.complaintId)
            return leftRotate(node);

        return node;
    }

    public void addComplaint(int id) {
        root = insert(root, id);
    }

    public void inorder(AVLNode root) {

        if (root != null) {

            inorder(root.left);
            System.out.print(root.complaintId + " ");
            inorder(root.right);
        }
    }

    public void displayComplaints() {
        inorder(root);
        System.out.println();
    }
}