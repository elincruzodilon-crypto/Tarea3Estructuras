import java.time.LocalDateTime;

public class RegistroSignosVitales {
    // Objetos compuestos (Clases de Java)
    private String idPaciente;
    private String nombrePaciente;
    private LocalDateTime fechaLectura;

    // Tipos primitivos (Requerimiento de la tarea)
    private double temperatura;
    private int ritmoCardiaco;
    private char estadoPaciente;   // 'E'=Estable, 'C'=Crítico, 'O'=En Observación
    private boolean requiereAlerta;

    // Constructor estructurado
    public RegistroSignosVitales(String idPaciente, String nombrePaciente, LocalDateTime fechaLectura,
                                 double temperatura, int ritmoCardiaco, char estadoPaciente) {
        this.idPaciente = idPaciente;
        this.nombrePaciente = nombrePaciente;
        this.fechaLectura = fechaLectura;
        this.temperatura = temperatura;
        this.ritmoCardiaco = ritmoCardiaco;
        this.estadoPaciente = estadoPaciente;
        this.requiereAlerta = false;
    }

    // Getters y Setters
    public String getIdPaciente() { return idPaciente; }
    public String getNombrePaciente() { return nombrePaciente; }
    public LocalDateTime getFechaLectura() { return fechaLectura; }
    public double getTemperatura() { return temperatura; }
    public int getRitmoCardiaco() { return ritmoCardiaco; }
    public char getEstadoPaciente() { return estadoPaciente; }
    public boolean isRequiereAlerta() { return requiereAlerta; }
    public void setRequiereAlerta(boolean requiereAlerta) { this.requiereAlerta = requiereAlerta; }

    @Override
    public String toString() {
        return String.format("Paciente: %s (%s) | Temp: %.1f°C | Ritmo: %d lpm | Estado: %c | ¿Alerta?: %b",
                nombrePaciente, idPaciente, temperatura, ritmoCardiaco, estadoPaciente, requiereAlerta);
    }
}