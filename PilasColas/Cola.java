// Cola.java
// Cola de enteros hecha con un arreglo circular.
// El primero que entra es el primero que sale (FIFO).
// Metodos: enqueue, dequeue y peek, como los de clase.
public class Cola {

    private int[] datos;
    private int frente;
    private int fin;
    private int cantidad;

    public Cola(int capacidad) {
        datos = new int[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    // Mete un numero al final de la cola.
    public void enqueue(int numero) {
        if (estaLlena()) {
            System.out.println("La cola esta llena, ya no cabe el " + numero);
            return;
        }
        fin = (fin + 1) % datos.length;
        datos[fin] = numero;
        cantidad++;
    }

    // Saca el numero del frente y lo devuelve. Si esta vacia, avisa.
    public int dequeue() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia, no hay nada que atender.");
            return -1;
        }
        int numero = datos[frente];
        frente = (frente + 1) % datos.length;
        cantidad--;
        return numero;
    }

    // Mira el numero del frente sin sacarlo.
    public int peek() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia.");
            return -1;
        }
        return datos[frente];
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == datos.length;
    }

    public int tamano() {
        return cantidad;
    }
}
