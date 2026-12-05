// ListaEnlazada.java
// Lista enlazada simple: los nodos estan ligados uno con otro
// por el campo next. head apunta al primer nodo, y si la lista
// esta vacia head es null.
public class ListaEnlazada {
    private Node head;

    public ListaEnlazada() {
        head = null;
    }

    // Revisa si la lista esta vacia.
    public boolean estaVacia() {
        return head == null;
    }

    // Mete un dato al inicio de la lista.
    public void insertarAlInicio(int dato) {
        Node nuevo = new Node(dato);
        nuevo.next = head;
        head = nuevo;
    }

    // Mete un dato al final de la lista.
    public void insertarAlFinal(int dato) {
        Node nuevo = new Node(dato);
        if (head == null) {
            head = nuevo;
            return;
        }
        Node aux = head;
        while (aux.next != null) {
            aux = aux.next;
        }
        aux.next = nuevo;
    }

    // Muestra todos los datos de la lista en una linea.
    public void mostrar() {
        Node aux = head;
        while (aux != null) {
            System.out.print(aux.data + " ");
            aux = aux.next;
        }
        System.out.println();
    }

    // EJERCICIO 1: cuenta cuantos nodos tiene la lista.
    // Recorre la lista con aux y suma 1 por cada nodo que visita.
    public int contar() {
        int total = 0;
        Node aux = head;
        while (aux != null) {
            total++;
            aux = aux.next;
        }
        return total;
    }

    // EJERCICIO 2: busca un dato en la lista.
    // Recorre la lista con aux y regresa true si el dato esta,
    // y false si se acaba la lista sin encontrarlo.
    public boolean buscar(int dato) {
        Node aux = head;
        while (aux != null) {
            if (aux.data == dato) {
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    // EJERCICIO 3: regresa el dato mas grande de la lista.
    // Recorre la lista con aux comparando cada dato con el mayor
    // que lleva hasta ese momento. No ordena la lista ni usa
    // arreglos, solo compara en el mismo recorrido.
    public int mayor() {
        int mayor = head.data;
        Node aux = head.next;
        while (aux != null) {
            if (aux.data > mayor) {
                mayor = aux.data;
            }
            aux = aux.next;
        }
        return mayor;
    }
}
