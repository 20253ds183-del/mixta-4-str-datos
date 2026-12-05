// Main.java
// Corre los 3 ejercicios de la practica de listas enlazadas.
public class Main {
    public static void main(String[] args) {

        // EJERCICIO 1: CONTAR NODOS (30 pts)
        System.out.println("--- Ejercicio 1: Contar nodos ---");
        ListaEnlazada lista1 = new ListaEnlazada();
        lista1.insertarAlFinal(7);
        lista1.insertarAlFinal(14);
        lista1.insertarAlFinal(21);
        lista1.insertarAlFinal(28);
        lista1.insertarAlFinal(35);
        lista1.mostrar();
        System.out.println("Total de nodos: " + lista1.contar());

        // EJERCICIO 2: BUSCAR UN ELEMENTO (35 pts)
        System.out.println("--- Ejercicio 2: Buscar un elemento ---");
        ListaEnlazada lista2 = new ListaEnlazada();
        lista2.insertarAlInicio(30);
        lista2.insertarAlInicio(20);
        lista2.insertarAlInicio(10);
        lista2.insertarAlFinal(40);
        lista2.mostrar();
        if (lista2.buscar(30)) {
            System.out.println("El 30 si esta en la lista.");
        } else {
            System.out.println("El 30 no esta en la lista.");
        }
        if (lista2.buscar(99)) {
            System.out.println("El 99 si esta en la lista.");
        } else {
            System.out.println("El 99 no esta en la lista.");
        }

        // EJERCICIO 3: EL DATO MAYOR (35 pts)
        System.out.println("--- Ejercicio 3: El dato mayor ---");
        ListaEnlazada lista3 = new ListaEnlazada();
        lista3.insertarAlFinal(25);
        lista3.insertarAlFinal(60);
        lista3.insertarAlFinal(15);
        lista3.insertarAlFinal(40);
        lista3.mostrar();
        System.out.println("El dato mayor es: " + lista3.mayor());
    }
}
