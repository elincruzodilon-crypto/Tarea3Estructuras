# Tarea 3: Validador de Registros y Modelado de Entidades (Sistema Médico)

## 📝 Descripción de la Tarea
Este proyecto implementa un sistema automatizado de triage médico para la gestión y validación de signos clínicos de pacientes (`RegistroSignosVitales`). El sistema contrasta el uso de tipos de datos primitivos frente a objetos compuestos para optimizar el uso de memoria, agrupando la información en un contenedor de estructura básica (arreglo estático) y procesando las lecturas bajo reglas de negocio estrictas, garantizando las propiedades algorítmicas de precisión y finitud.

---

## 📑 Flujo de Ejecución del Sistema

El siguiente diagrama describe el flujo algorítmico y lógico del sistema desde que se ingresan los pacientes al Triage hasta que el algoritmo procesa y discrimina las alertas médicas basado en reglas de negocio.

```mermaid
graph TD
    A([Inicio: Instanciar HistorialClinico]) --> B[Crear Registros de Pacientes RegistroSignosVitales]
    B --> C[Insertar Pacientes en el Arreglo ingresarPaciente]
    C --> D[¿El arreglo tiene espacio y el dato no es nulo?]
    D -- No --> E[Retornar False / Evitar Desbordamiento]
    D -- Sí --> F[Almacenar en Arreglo e Incrementar Contador]
    F --> G[Invocar Algoritmo de Validacion procesarYValidarAlertas]
    G --> H[Recorrer Arreglo desde i=0 hasta i < contador]
    H --> I[¿Faltan datos obligatorios ID o Nombre?]
    I -- Sí --> J[Activar Bandera: requiereAlerta = true]
    I -- No --> K[¿Temperatura fuera de rango? 35.0C a 38.5C]
    K -- Sí --> J
    K -- No --> L[¿Ritmo Cardiaco fuera de rango? 50 a 120 lpm]
    L -- Sí --> J
    L -- No --> M[¿Caracter de Estado Clinico invalido? Diferente de E, C, O]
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

---

## 📝 Descripción de los pasos que sigue el programa
1. **Inicialización:** Se instancia el contenedor `HistorialClinico` definiendo una capacidad máxima fija para el arreglo estático.
2. **Captura de Datos:** Se crean objetos de tipo `RegistroSignosVitales` simulando la toma de datos de pacientes en tiempo real.
3. **Almacenamiento Seguro:** Se invoca el método `ingresarPaciente()`, el cual verifica que haya espacio libre en el vector y que los datos no sean nulos para prevenir desbordamientos de memoria antes de guardarlos.
4. **Validación Algorítmica:** Se ejecuta el método `procesarYValidarAlertas()`, el cual recorre linealmente el arreglo y somete cada registro a tres filtros: presencia de campos obligatorios, rangos numéricos vitales (temperatura y ritmo cardíaco) y consistencia del carácter de estado clínico.
5. **Reporte / Salida:** El sistema modifica de manera determinista la bandera lógica primitiva de alerta y formatea los resultados en la consola.

---

## 🚀 Cómo se debe ejecutar el programa
Para ejecutar este proyecto en tu entorno local (como IntelliJ IDEA):
1. Clona o descarga este repositorio de GitHub.
2. Abre la carpeta del proyecto en **IntelliJ IDEA**.
3. Asegúrate de tener configurado un JDK (versión 11 o superior).
4. Localiza el archivo `MainMedicina.java` dentro de la carpeta `src/`.
5. Haz clic derecho sobre el archivo o presiona el botón verde de **Play (▶)** en la barra de herramientas para iniciar la ejecución.
6. *(Opcional)* Para correr las pruebas automatizadas, abre `HistorialClinicoTest.java`, haz clic derecho sobre la clase y selecciona **Run 'HistorialClinicoTest'**.

---

## 📊 Qué resultados esperar cuando se ejecute el programa
Al ejecutarse la clase principal, se espera visualizar en la terminal el reporte de diagnóstico clínico dividido en dos fases:
* **Fase Inicial:** Muestra los signos vitales tal como fueron capturados, donde todos los pacientes inician con la bandera `¿Alerta?: false` por defecto.
* **Fase de Diagnóstico Evaluado:** Muestra los resultados tras aplicar las reglas de negocio. Se debe observar con precisión que el paciente con valores sanos se mantiene libre de avisos, mientras que los pacientes con fiebre alta, taquicardia o caracteres de estado inválidos cambian automáticamente su estado a `¿Alerta?: true`.

Si ejecutas las pruebas unitarias, el resultado esperado es la confirmación exitosa con palomitas verdes de que todos los escenarios automatizados pasaron las aserciones de control de calidad de software.




