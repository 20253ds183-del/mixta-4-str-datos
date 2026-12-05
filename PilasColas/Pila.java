// Pila.java
// Pila de enteros hecha con un arreglo.
// El ultimo que entra es el primero que sale (LIFO).
// Metodos: push, pop y peek, como los de clase.
public class Pila {

    private int[] datos;
    private int tope;

    public Pila(int capacidad) {
        datos = new int[capacidad];
        tope = -1;
    }

    // Mete un numero arriba de la pila.
    public void push(int numero) {
        if (estaLlena()) {
            System.out.println("La pila esta llena, ya no cabe el " + numero);
            return;
        }
        tope++;
        datos[tope] = numero;
    }

    // Saca el numero de arriba y lo devuelve. Si esta vacia, avisa.
    public int pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia, no hay nada que sacar.");
            return -1;
        }
        int numero = datos[tope];
        tope--;
        return numero;
    }

    // Mira el numero de arriba sin sacarlo.
    public int peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia.");
            return -1;
        }
        return datos[tope];
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public int tamano() {
        return tope + 1;
    }
}
