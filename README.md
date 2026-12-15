# CYBER — Sistema de Gestión de Cyber (JavaFX + MySQL)

Aplicación de escritorio desarrollada en Java con JavaFX y MySQL bajo arquitectura orientada a objetos, MVC y separación en capas DAO y Repository.

## Estructura principal
- **Modelo (`model`):** `Servicio`, `SesionPC`, `SesionConsola`, `Impresion`, `Cliente`, `ConTiempo`.
- **Acceso a datos (`dao`):** `ClienteDAO`, `ClienteDAOMySQL`, `ServicioDAO`, `ServicioDAOMySQL`, `ConexionBD`.
- **Repositorio (`repository`):** `CyberRepository`.
- **Controladores y vistas (`Controller` / `resources`):** `MainController`, `ServicioFormController`, `main-view.fxml`, `servicio-form.fxml`, `hello-view.fxml`.
- **Base de datos:** `cyber.sql`.
