// PilaChar.java
// Es la misma Pila de clase, solo cambia el tipo de int a char.
// El tope y la logica quedan igual.
public class PilaChar {

    private char[] datos;
    private int tope;

    public PilaChar(int capacidad) {
        datos = new char[capacidad];
        tope = -1;
    }

    // Mete una letra arriba de la pila.
    public void push(char letra) {
        if (estaLlena()) {
            System.out.println("La pila esta llena, ya no cabe la " + letra);
            return;
        }
        tope++;
        datos[tope] = letra;
    }

    // Saca la letra de arriba y la devuelve.
    public char pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia, no hay nada que sacar.");
            return ' ';
        }
        char letra = datos[tope];
        tope--;
        return letra;
    }

    // Mira la letra de arriba sin sacarla.
    public char peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia.");
            return ' ';
        }
        return datos[tope];
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }
}
