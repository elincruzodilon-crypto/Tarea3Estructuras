## 📑 Flujo de Ejecución del Sistema

El siguiente diagrama describe el flujo algorítmico y lógico del sistema desde que se ingresan los pacientes al Triage hasta que el algoritmo procesa y discrimina las alertas médicas basado en reglas de negocio.

```mermaid
graph TD
    A([Inicio: Instanciar HistorialClinico]) --> B[Crear Registros de Pacientes <br><i>RegistroSignosVitales</i>]
    B --> C[Insertar Pacientes en el Arreglo <br><i>ingresarPaciente()</i>]
    C --> D[¿El arreglo tiene espacio y el dato no es nulo?]
    D -- No --> E[Retornar False / Evitar Desbordamiento]
    D -- Sí --> F[Almacenar en Arreglo e Incrementar Contador]
    F --> G[Invocar Algoritmo de Validación <br><i>procesarYValidarAlertas()</i>]
    G --> H[Recorrer Arreglo desde i=0 hasta i < contador]
    H --> I[¿Faltan datos obligatorios ID o Nombre?]
    I -- Sí --> J[Activar Bandera: requiereAlerta = true]
    I -- No --> K[¿Temperatura fuera de rango? <br>35.0°C a 38.5°C]
    K -- Sí --> J
    K -- No --> L[¿Ritmo Cardiaco fuera de rango? <br>50 a 120 lpm]
    L -- Sí --> J
    L -- No --> M[¿Carácter de Estado Clínico inválido? <br>Diferente de E, C, O]
    M -- Sí --> J
    M -- No --> N[Mantener Bandera: requiereAlerta = false]
    J --> O[¿Hay más pacientes en el arreglo?]
    N --> O
    O -- Sí --> H
    O -- No --> P[Imprimir Reporte Final en Consola / JUnit]
    P --> Q([Fin del Programa])

    style A fill:#d4edda,stroke:#28a745,stroke-width:2px
    style Q fill:#f8d7da,stroke:#dc3545,stroke-width:2px
    style J fill:#fff3cd,stroke:#ffc107,stroke-width:2px
    style N fill:#d1ecf1,stroke:#17a2b8,stroke-width:2px
```



<FollowUp>
Entra al enlace de **`Tarea3Estructuras`** [1] que te aparece a la izquierda y avísame si pudiste abrir el editor del **README** para pegar el flujo.
</FollowUp>
