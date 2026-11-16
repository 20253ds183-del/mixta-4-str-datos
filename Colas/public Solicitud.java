// Esta clase es el modelo de una solicitud.
// Cada solicitud guarda sus propios datos y nada mas.
public class Solicitud {
    private int numeroTurno;
    private String nombreEstudiante;
    private String tipoIncidencia; // hardware, software, red o plataforma
    private String horaRegistro;
    private String descripcion;
    private String estado; // pendiente o atendida

    // Constructor: aqui se crea una solicitud con todos sus datos
    public Solicitud(int numeroTurno, String nombreEstudiante, String tipoIncidencia, String horaRegistro, String descripcion) {
        this.numeroTurno = numeroTurno;
        this.nombreEstudiante = nombreEstudiante;
        this.tipoIncidencia = tipoIncidencia;
        this.horaRegistro = horaRegistro;
        this.descripcion = descripcion;
        this.estado = "pendiente"; // toda solicitud nace pendiente
    }

    // Getters para leer los datos desde otras clases
    public int getNumeroTurno() {
        return numeroTurno;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public String getTipoIncidencia() {
        return tipoIncidencia;
    }

    public String getHoraRegistro() {
        return horaRegistro;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    // Cuando se atiende una solicitud solo cambia su estado
    public void marcarAtendida() {
        estado = "atendida";
    }

    // Asi se imprime una solicitud en consola, en una sola linea
    @Override
    public String toString() {
        return "Turno #" + numeroTurno + " | " + nombreEstudiante + " | " + tipoIncidencia
                + " | " + horaRegistro + " | " + estado + " | " + descripcion;
    }
}

