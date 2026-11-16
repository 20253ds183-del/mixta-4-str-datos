import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Esta clase es la logica del sistema de turnos.
// Se encarga de asignar el numero de turno y de usar la cola.
public class SistemaTurnos {
    private ColaSolicitudes cola;
    private int contadorTurnos; // para que el numero de turno sea consecutivo

    public SistemaTurnos() {
        cola = new ColaSolicitudes(10); // la cola aguanta 10 solicitudes
        contadorTurnos = 0;
    }

    // Registra una solicitud nueva al final de la cola
    public Solicitud registrarSolicitud(String nombre, String tipo, String descripcion) {
        contadorTurnos++; // el turno va subiendo de 1 en 1
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Solicitud nueva = new Solicitud(contadorTurnos, nombre, tipo, hora, descripcion);
        if (cola.encolar(nueva)) {
            return nueva;
        }
        return null; // no se pudo registrar porque la cola esta llena
    }

    // Mira quien sigue sin atenderlo
    public Solicitud consultarSiguiente() {
        return cola.consultarSiguiente();
    }

    // Atiende al primero y le cambia el estado a atendida
    public Solicitud atenderSiguiente() {
        Solicitud atendida = cola.atender();
        if (atendida != null) {
            atendida.marcarAtendida();
        }
        return atendida;
    }

    public void mostrarPendientes() {
        cola.mostrarPendientes();
    }

    public int cantidadPendientes() {
        return cola.tamano();
    }

    public boolean colaVacia() {
        return cola.estaVacia();
    }
}

