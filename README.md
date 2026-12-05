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