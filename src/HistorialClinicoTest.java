import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class HistorialClinicoTest {

    private HistorialClinico triage;

    // Este metodo se ejecuta automáticamente antes de cada prueba para limpiar el contenedor
    @BeforeEach
    public void setUp() {
        triage = new HistorialClinico(5);
    }

    @Test
    public void testPacienteEstable_NoDebeActivarAlerta() {
        // CP-01: Paciente con signos vitales completamente normales
        RegistroSignosVitales p1 = new RegistroSignosVitales("PAC-101", "Carlos Gomez", LocalDateTime.now(), 36.6, 72, 'E');
        triage.ingresarPaciente(p1);

        triage.procesarYValidarAlertas();

        // Verificamos que NO requiera alerta (debe ser false)
        assertFalse(p1.isRequiereAlerta(), "Un paciente estable no debería encender alertas.");
    }

    @Test
    public void testPacienteConFiebre_DebeActivarAlerta() {
        // CP-02: Paciente con 39.2°C de temperatura (Fiebre alta)
        RegistroSignosVitales p2 = new RegistroSignosVitales("PAC-102", "Ana Lopez", LocalDateTime.now(), 39.2, 85, 'O');
        triage.ingresarPaciente(p2);

        triage.procesarYValidarAlertas();

        // Verificamos que SÍ requiera alerta (debe ser true)
        assertTrue(p2.isRequiereAlerta(), "Un paciente con fiebre alta debe encender la alerta.");
    }

    @Test
    public void testPacienteConTaquicardia_DebeActivarAlerta() {
        // CP-03: Paciente con 135 lpm (Ritmo cardíaco elevado)
        RegistroSignosVitales p3 = new RegistroSignosVitales("PAC-103", "Luis Martinez", LocalDateTime.now(), 36.2, 135, 'C');
        triage.ingresarPaciente(p3);

        triage.procesarYValidarAlertas();

        // Verificamos que SÍ requiera alerta (debe ser true)
        assertTrue(p3.isRequiereAlerta(), "Un paciente con taquicardia debe encender la alerta.");
    }

    @Test
    public void testPacienteConEstadoInvalido_DebeActivarAlerta() {
        // CP-04: Paciente con un carácter de estado no permitido ('X')
        RegistroSignosVitales p4 = new RegistroSignosVitales("PAC-104", "Maria Perez", LocalDateTime.now(), 36.5, 60, 'X');
        triage.ingresarPaciente(p4);

        triage.procesarYValidarAlertas();

        // Verificamos que SÍ requiera alerta (debe ser true)
        assertTrue(p4.isRequiereAlerta(), "Un carácter de estado inválido debe encender la alerta.");
    }
}