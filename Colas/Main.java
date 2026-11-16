import java.util.Scanner;

// Clase principal, aqui esta el menu de consola.
// Solo se encarga de hablar con el usuario, la logica esta en SistemaTurnos.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaTurnos sistema = new SistemaTurnos();
        int opcion = -1;

        System.out.println("=== Centro de soporte tecnico universitario ===");
        System.out.println("Administracion de turnos - Cola FIFO");

        // El menu se repite hasta que el usuario elija salir
        while (opcion != 0) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Registrar nueva solicitud");
            System.out.println("2. Consultar siguiente solicitud");
            System.out.println("3. Atender siguiente solicitud");
            System.out.println("4. Mostrar solicitudes pendientes");
            System.out.println("5. Consultar numero de pendientes");
            System.out.println("6. Verificar si la cola esta vacia");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcion no valida, escribe un numero del menu.");
                continue;
            }

            if (opcion == 1) {
                // Se piden los datos y se registra al final de la cola
                String nombre = leerTexto(sc, "Nombre del estudiante: ");
                String tipo = elegirTipo(sc);
                String descripcion = leerTexto(sc, "Descripcion breve del problema: ");
                Solicitud registrada = sistema.registrarSolicitud(nombre, tipo, descripcion);
                if (registrada != null) {
                    System.out.println("Solicitud registrada con el turno #" + registrada.getNumeroTurno());
                } else {
                    System.out.println("No se pudo registrar, la cola esta llena.");
                }
            } else if (opcion == 2) {
                // front: solo se consulta, no se saca de la cola
                Solicitud siguiente = sistema.consultarSiguiente();
                if (siguiente == null) {
                    System.out.println("La cola esta vacia, no hay siguiente solicitud.");
                } else {
                    System.out.println("Siguiente por atender:");
                    System.out.println(siguiente);
                }
            } else if (opcion == 3) {
                // dequeue: se atiende y se saca al primero
                Solicitud atendida = sistema.atenderSiguiente();
                if (atendida == null) {
                    System.out.println("La cola esta vacia, no hay nada que atender.");
                } else {
                    System.out.println("Se atendio la solicitud:");
                    System.out.println(atendida);
                }
            } else if (opcion == 4) {
                sistema.mostrarPendientes();
            } else if (opcion == 5) {
                // size: cuantos hay en la cola
                System.out.println("Solicitudes pendientes: " + sistema.cantidadPendientes());
            } else if (opcion == 6) {
                // isEmpty: se avisa claro si la cola esta vacia
                if (sistema.colaVacia()) {
                    System.out.println("La cola esta vacia.");
                } else {
                    System.out.println("La cola NO esta vacia, hay " + sistema.cantidadPendientes() + " pendientes.");
                }
            } else if (opcion == 0) {
                System.out.println("Saliendo del sistema, hasta luego.");
            } else {
                System.out.println("Opcion no valida, intenta de nuevo.");
            }
        }
        sc.close();
    }

    // Pide un texto y no lo acepta vacio
    public static String leerTexto(Scanner sc, String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("No puedes dejarlo vacio, escribelo de nuevo.");
            }
        }
        return texto;
    }

    // El tipo solo se elige de la lista, asi no se escribe mal
    public static String elegirTipo(Scanner sc) {
        System.out.println("Tipo de incidencia:");
        System.out.println("1. hardware");
        System.out.println("2. software");
        System.out.println("3. red");
        System.out.println("4. plataforma");
        System.out.print("Elige el tipo (1-4): ");
        String tipo = "hardware";
        try {
            int numero = Integer.parseInt(sc.nextLine());
            if (numero == 2) {
                tipo = "software";
            } else if (numero == 3) {
                tipo = "red";
            } else if (numero == 4) {
                tipo = "plataforma";
            } else if (numero != 1) {
                System.out.println("Numero no valido, se puso hardware por defecto.");
            }
        } catch (NumberFormatException e) {
            System.out.println("No escribiste un numero, se puso hardware por defecto.");
        }
        return tipo;
    }
}
