# CYBER — Sistema de Gestión de Cyber (JavaFX + MySQL)

Aplicación de escritorio desarrollada en Java con JavaFX y MySQL bajo arquitectura orientada a objetos, MVC y separación en capas DAO y Repository.

## Estructura principal
- **Modelo (`model`):** `Servicio`, `SesionPC`, `SesionConsola`, `Impresion`, `Cliente`, `ConTiempo`.
- **Acceso a datos (`dao`):** `ClienteDAO`, `ClienteDAOMySQL`, `ServicioDAO`, `ServicioDAOMySQL`, `ConexionBD`.
- **Repositorio (`repository`):** `CyberRepository`.
- **Controladores y vistas (`Controller` / `resources`):** `MainController`, `ServicioFormController`, `main-view.fxml`, `servicio-form.fxml`, `hello-view.fxml`.
- **Base de datos:** `cyber.sql`.

## Base de datos y ejecución
- Importar `cyber.sql` en MySQL y configurar la conexión en `ConexionBD`.
- Ejecutar la aplicación JavaFX con `mvn javafx:run` o desde `Launcher` / `HelloApplication`.

## Modelo y operaciones principales
- Entidades de servicio y sesiones (`Servicio`, `SesionPC`, `SesionConsola`, `Impresion`, `ConTiempo`) y gestión de `Cliente`.
- Operaciones CRUD y consulta de existencia de código mediante `ServicioDAO` / `ServicioDAOMySQL`, `ClienteDAO` / `ClienteDAOMySQL` y `CyberRepository`.

## Interfaz JavaFX (MVC)
- `main-view.fxml` y `MainController`: vista principal y coordinación de acciones.
- `servicio-form.fxml` y `ServicioFormController`: formulario de creación/edición de servicios.
- `hello-view.fxml`, `HelloController`, `HelloApplication` y `Launcher`: arranque y vistas auxiliares.

## Programación Orientada a Objetos (DOO)
- Encapsulamiento de atributos y validación de datos en el modelo y controladores.
- Herencia y especialización de servicios (`Servicio`, `SesionPC`, `SesionConsola`, `Impresion`, `ConTiempo`).
- Polimorfismo e interfaces de acceso a datos (`ServicioDAO`, `ClienteDAO`) con implementaciones MySQL (`ServicioDAOMySQL`, `ClienteDAOMySQL`).

## Control de versiones y validación
- Trabajo en ramas de características (`feature/...`) con fusión hacia `main`.
- Verificación de compilación, conexión a MySQL (`ConexionBD` / `PruebaConexion`) y pruebas del flujo CRUD en JavaFX.

## Manejo de errores y excepciones
- Captura y propagación controlada de `SQLException` en la capa DAO/Repository.
- Validación de entradas y retroalimentación al usuario desde los controladores JavaFX.

## Estructura del repositorio
- `src/main/java/com/example/cyber`: código fuente Java organizado por capas.
- `src/main/resources/com/example/cyber`: archivos de interfaz `.fxml`.
- `cyber.sql`: script de base de datos relacional para MySQL.

## Defensa y presentación
- Demostración del flujo completo: conexión MySQL, listado/creación/edición/eliminación de servicios y clientes, y verificación de integridad de datos.
