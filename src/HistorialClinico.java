public class HistorialClinico {
    private RegistroSignosVitales[] pacientes;
    private int contador;

    // Inicio de la estructura de datos básica (Arreglo con capacidad fija)
    public HistorialClinico(int capacidad) {
        this.pacientes = new RegistroSignosVitales[capacidad];
        this.contador = 0;
    }

    // Metodo finito con entradas y salidas controladas
    public boolean ingresarPaciente(RegistroSignosVitales registro) {
        if (registro == null || contador >= pacientes.length) {
            return false; // Evita desbordamiento de memoria en el arreglo
        }
        pacientes[contador] = registro;
        contador++;
        return true;
    }

    // Algoritmo de validación: Preciso, finito y sin ambigüedad
    public void procesarYValidarAlertas() {
        for (int i = 0; i < contador; i++) {
            RegistroSignosVitales reg = pacientes[i];

            // Regla 1: Validación de campos obligatorios vacíos o nulos
            if (reg.getIdPaciente() == null || reg.getIdPaciente().trim().isEmpty() ||
                    reg.getNombrePaciente() == null || reg.getNombrePaciente().trim().isEmpty()) {
                reg.setRequiereAlerta(true);
                continue;
            }

            // Regla 2: Rango médico de temperatura (Hipotermia o Fiebre alta)
            if (reg.getTemperatura() < 35.0 || reg.getTemperatura() > 38.5) {
                reg.setRequiereAlerta(true);
            }

            // Regla 3: Rango médico de ritmo cardíaco (Bradicardia o Taquicardia)
            if (reg.getRitmoCardiaco() < 50 || reg.getRitmoCardiaco() > 120) {
                reg.setRequiereAlerta(true);
            }

            // Regla 4: Formato estricto del carácter de estado
            if (reg.getEstadoPaciente() != 'E' && reg.getEstadoPaciente() != 'C' && reg.getEstadoPaciente() != 'O') {
                reg.setRequiereAlerta(true);
            }
        }
    }

    // Metodo para imprimir la salida formateada en consola
    public void imprimirReporte() {
        for (int i = 0; i < contador; i++) {
            System.out.println(pacientes[i]);
        }
    }
}