// Esta es la cola FIFO hecha a mano con un arreglo circular.
// No usa Queue, 
// El primero que entra es el primero que sale, asi funciona FIFO.
public class ColaSolicitudes {
    private Solicitud[] solicitudes;
    private int frente; // donde esta el primero de la cola
    private int fin; // donde entra el siguiente
    private int cantidad; // cuantos hay en la cola
    private int capacidad;

    public ColaSolicitudes(int capacidad) {
        this.capacidad = capacidad;
        solicitudes = new Solicitud[capacidad];
        frente = 0;
        fin = 0;
        cantidad = 0;
    }

    // Dice si la cola esta vacia, para no atender cuando no hay nadie
    public boolean estaVacia() {
        return cantidad == 0;
    }

    // Dice si la cola esta llena, el arreglo ya no cabe mas
    public boolean estaLlena() {
        return cantidad == capacidad;
    }

    // Regresa cuantos hay pendientes en la cola
    public int tamano() {
        return cantidad;
    }

    // enqueue: mete una solicitud al final de la cola
    public boolean encolar(Solicitud solicitud) {
        if (estaLlena()) {
            return false; // no se pudo, la cola esta llena
        }
        solicitudes[fin] = solicitud;
        fin = (fin + 1) % capacidad; // el % hace que el fin regrese al inicio, por eso es circular
        cantidad++;
        return true;
    }

    // front / peek: mira quien sigue sin sacarlo de la cola
    public Solicitud consultarSiguiente() {
        if (estaVacia()) {
            return null;
        }
        return solicitudes[frente];
    }

    // dequeue: saca al primero de la cola, que es el que lleva mas esperando
    public Solicitud atender() {
        if (estaVacia()) {
            return null;
        }
        Solicitud primera = solicitudes[frente];
        solicitudes[frente] = null;
        frente = (frente + 1) % capacidad; // el frente avanza, tambien de forma circular
        cantidad--;
        return primera;
    }

    // Muestra todas las pendientes en el orden en que llegaron
    public void mostrarPendientes() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia, no hay solicitudes pendientes.");
            return;
        }
        System.out.println("Solicitudes pendientes (" + cantidad + "):");
        for (int i = 0; i < cantidad; i++) {
            int indice = (frente + i) % capacidad; // se recorre desde el frente, en orden
            System.out.println(solicitudes[indice]);
        }
    }
}
