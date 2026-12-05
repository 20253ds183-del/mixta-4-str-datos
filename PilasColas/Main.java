// Main.java
// Practica de Pila y Cola: ejercicios 1 al 5.
// Se corre todo junto y cada ejercicio imprime su salida.
public class Main {

    public static void main(String[] args) {

        // 1. INVERTIR NUMEROS CON LA PILA
        System.out.println("=== 1. INVERTIR NUMEROS CON LA PILA ===");
        Pila pilaNumeros = new Pila(10);
        pilaNumeros.push(1);
        pilaNumeros.push(2);
        pilaNumeros.push(3);
        pilaNumeros.push(4);
        // Salen al reves de como entraron: 4 3 2 1
        System.out.print("Salida: ");
        while (!pilaNumeros.estaVacia()) {
            System.out.print(pilaNumeros.pop() + " ");
        }
        System.out.println();

        // 2. INVERTIR UNA PALABRA
        System.out.println();
        System.out.println("=== 2. INVERTIR UNA PALABRA ===");
        PilaChar pilaLetras = new PilaChar(10);
        pilaLetras.push('J');
        pilaLetras.push('A');
        pilaLetras.push('V');
        pilaLetras.push('A');
        // Se van pegando las letras al sacarlas: AVAJ
        String palabraInvertida = "";
        while (!pilaLetras.estaVacia()) {
            palabraInvertida = palabraInvertida + pilaLetras.pop();
        }
        System.out.println("Palabra invertida: " + palabraInvertida);

        // 3. BOTON "ATRAS" DEL NAVEGADOR
        System.out.println();
        System.out.println("=== 3. BOTON ATRAS DEL NAVEGADOR ===");
        PilaString historial = new PilaString(10);
        historial.push("Inicio");
        historial.push("Google");
        historial.push("YouTube");
        System.out.println("Pagina actual: " + historial.peek());
        // Primer "atras": sale YouTube y se queda en Google.
        System.out.println("Atras, salio: " + historial.pop());
        System.out.println("Pagina actual: " + historial.peek());
        // Segundo "atras": sale Google y se queda en Inicio.
        System.out.println("Atras, salio: " + historial.pop());
        System.out.println("Pagina actual: " + historial.peek());

        // 4. TURNOS EN VENTANILLA CON LA COLA
        System.out.println();
        System.out.println("=== 4. TURNOS EN VENTANILLA CON LA COLA ===");
        Cola ventanilla = new Cola(10);
        ventanilla.enqueue(101);
        ventanilla.enqueue(102);
        ventanilla.enqueue(103);
        // Se atiende al primero que llego.
        int atendido = ventanilla.dequeue();
        System.out.println("Se atendio el turno: " + atendido);
        // Llega otro y se forma al final.
        ventanilla.enqueue(104);
        System.out.println("Sigue el turno: " + ventanilla.peek());
        System.out.println("El ultimo formado es el: 104");

        // 5. COLA DE IMPRESION 
        System.out.println();
        System.out.println("=== 5. COLA DE IMPRESION ===");
        Cola impresora = new Cola(10);
        impresora.enqueue(11);
        impresora.enqueue(12);
        impresora.enqueue(13);
        // La impresora imprime 2 trabajos, en el orden en que llegaron.
        System.out.println("Se imprimio el trabajo: " + impresora.dequeue());
        System.out.println("Se imprimio el trabajo: " + impresora.dequeue());
        System.out.println("Sigue el trabajo: " + impresora.peek());
    }
}
