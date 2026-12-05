# EntregaFinalMoviles

Aplicación Android modular desarrollada en **Kotlin** y **Jetpack Compose** bajo arquitectura **MVVM**, integrando lectura de sensores en tiempo real, persistencia local con SQLite (Room) y consumo de API REST (Retrofit).

## Arquitectura del Proyecto

El proyecto sigue el patrón **Model-View-ViewModel (MVVM)** con separación de responsabilidades por paquetes:

```text
com.example.entregafinalmoviles
├── data
│   ├── local          # Base de datos Room (AppDatabase, PacienteDao)
│   └── remote         # Cliente Retrofit y servicio API (RetrofitClient, ApiService)
├── model              # Entidades y modelos de datos (DatosSensor, Paciente, Reporte)
├── navigation         # Grafo de navegación y destinos (AppNavigation)
├── view               # Pantallas Jetpack Compose (SensoresScreen, PacientesScreen, ReportesScreen)
└── viewmodel          # Lógica de estado con StateFlow (SensorViewModel, PacienteViewModel, ReporteViewModel)
```

## Módulos Implementados

1. **Sensores (`SensoresScreen`)**: Lectura en tiempo real del acelerómetro (`Sensor.TYPE_ACCELEROMETER`) mediante `SensorManager` y `DisposableEffect`, calculando la magnitud y clasificando el estado de movimiento.
2. **Pacientes (`PacientesScreen`)**: Registro y gestión local (crear, listar y eliminar) de pacientes con **nombre, edad, sexo, documento, teléfono y estado**, persistidos en SQLite con **Room** y observación reactiva mediante `Flow`/`StateFlow`.
3. **Red (`ReportesScreen`)**: Consumo asíncrono de la API pública `JSONPlaceholder` con **Retrofit** y **Corrutinas**, manejando estados de interfaz (`Cargando`, `Exito`, `Error`) y recarga manual.

## Capturas de Pantalla

| Sensores (Acelerómetro) | Pacientes (Room) | Red (Retrofit) |
| :---: | :---: | :---: |
| <img src="screenshots/sensores.jpg" width="220"/> | <img src="screenshots/pacientes.jpg" width="220"/> | <img src="screenshots/reportes.jpg" width="220"/> |
| Lectura en tiempo real de los ejes X, Y, Z, cálculo de magnitud y clasificación del estado de movimiento. | Formulario de registro (nombre, edad, sexo, documento, teléfono y estado) con persistencia local en SQLite y eliminación. | Consumo asíncrono de API REST con estados de carga, listado de reportes remotos y botón de recarga. |

## Stack Tecnológico

* **Lenguaje:** Kotlin 2.2.10
* **UI:** Jetpack Compose + Material 3 + Navigation Compose
* **Persistencia:** Room 2.7.1 + KSP 2.0.2
* **Red:** Retrofit 2.11.0 + Gson Converter
* **Asincronía:** Kotlin Coroutines & StateFlow

## Instalación y Ejecución

1. Clonar el repositorio:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   ```
2. Abrir el proyecto en **Android Studio**.
3. Sincronizar dependencias con **Gradle Sync**.
4. Ejecutar en un emulador o dispositivo físico con Android (API 24+).