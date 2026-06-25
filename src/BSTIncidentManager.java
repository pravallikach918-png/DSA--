package civiceye;
class BSTNode {
    Incident incident;
    BSTNode left, right;

    BSTNode(Incident incident) {
        this.incident = incident;
    }
}

public class BSTIncidentManager {

    BSTNode root;

    public BSTNode insert(BSTNode root, Incident incident) {

        if (root == null)
            return new BSTNode(incident);

        if (incident.id < root.incident.id)
            root.left = insert(root.left, incident);
        else
            root.right = insert(root.right, incident);

        return root;
    }

    public void addIncident(Incident incident) {
        root = insert(root, incident);
    }

    public Incident search(BSTNode root, int id) {

        if (root == null)
            return null;

        if (root.incident.id == id)
            return root.incident;

        if (id < root.incident.id)
            return search(root.left, id);

        return search(root.right, id);
    }

    public Incident searchIncident(int id) {
        return search(root, id);
    }

    public void inorder(BSTNode root) {

        if (root != null) {

            inorder(root.left);
            System.out.println(root.incident);
            inorder(root.right);
        }
    }

    public void displayIncidents() {
        inorder(root);
    }
}