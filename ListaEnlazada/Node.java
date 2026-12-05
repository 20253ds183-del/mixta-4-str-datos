// Node.java
// Un nodo de la lista: guarda un dato y la liga al siguiente nodo.
// El ultimo nodo apunta a null, ahi se acaba la lista.
public class Node {
    public int data;
    public Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
