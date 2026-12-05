// PilaString.java
// Es la misma Pila de clase, solo cambia el tipo de int a String.
// El tope y la logica quedan igual.
public class PilaString {

    private String[] datos;
    private int tope;

    public PilaString(int capacidad) {
        datos = new String[capacidad];
        tope = -1;
    }

    // Mete una pagina arriba de la pila.
    public void push(String texto) {
        if (estaLlena()) {
            System.out.println("La pila esta llena, ya no cabe " + texto);
            return;
        }
        tope++;
        datos[tope] = texto;
    }

    // Saca la pagina de arriba y la devuelve.
    public String pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia, no hay nada que sacar.");
            return "";
        }
        String texto = datos[tope];
        tope--;
        return texto;
    }

    // Mira la pagina de arriba sin sacarla.
    public String peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia.");
            return "";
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
