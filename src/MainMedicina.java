import java.time.LocalDateTime;

public class MainMedicina {
    public static void main(String[] args) {
        // Estructura contenedora para un triage de 5 espacios fijos
        HistorialClinico triage = new HistorialClinico(5);

        // Instanciamos casos de prueba mezclando datos normales y anomalías clínicas
        RegistroSignosVitales p1 = new RegistroSignosVitales("PAC-101", "Carlos Gomez", LocalDateTime.now(), 36.6, 72, 'E');
        RegistroSignosVitales p2 = new RegistroSignosVitales("PAC-102", "Ana Lopez", LocalDateTime.now(), 39.2, 85, 'O');  // Fiebre alta
        RegistroSignosVitales p3 = new RegistroSignosVitales("PAC-103", "Luis Martinez", LocalDateTime.now(), 36.2, 135, 'C'); // Taquicardia
        RegistroSignosVitales p4 = new RegistroSignosVitales("PAC-104", "Maria Perez", LocalDateTime.now(), 36.5, 60, 'X');    // Formato de estado inválido

        // Almacenamos en el contenedor básico
        triage.ingresarPaciente(p1);
        triage.ingresarPaciente(p2);
        triage.ingresarPaciente(p3);
        triage.ingresarPaciente(p4);

        System.out.println("=== Signos Vitales (Antes de la Validacion Algoritmica) ===");
        triage.imprimirReporte();

        // Ejecución de la lógica de validación
        triage.procesarYValidarAlertas();

        System.out.println("\n=== Resultados del Triage (Salida del Sistema con Alertas) ===");
        triage.imprimirReporte();
    }
}