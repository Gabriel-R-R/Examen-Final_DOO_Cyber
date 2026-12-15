# CYBER — Sistema de Gestión de Cyber

## 1. Datos generales del proyecto

* **Asignatura / Sección:** DSY1102 — Programación Orientada a Objetos
* **Integrante:** Gabriel Ruz
* **Repositorio GitHub:** https://github.com/Gabriel-R-R/Examen-Final_DOO_Cyber

## 2. Descripción del caso de negocio

**Cyber** es un local de servicios informáticos que ofrece arriendo de computadores (PC), uso de consolas de videojuegos e impresiones a clientes particulares. Actualmente, el control de las sesiones, los tiempos de uso y los cobros se lleva de forma manual, lo que provoca errores al calcular los montos, códigos duplicados y desorden al revisar qué servicios están activos o finalizados.

Para solucionar esto, se desarrolló una aplicación de escritorio en **JavaFX** conectada a una base de datos **MySQL**, que permite registrar clientes, ingresar distintos tipos de servicios, controlar su estado y calcular automáticamente el valor total a cobrar.

## 3. ¿Qué hace el sistema?

* **Registro de clientes y sus servicios:**
  * Guarda los datos de cada cliente (`Cliente`).
  * Permite que un mismo cliente tenga uno o varios servicios asociados en el local.
  * Guarda los datos generales de cada servicio (`Servicio`), incluyendo su código identificador único.

* **Tipos de servicio y cálculo de cobros:**
  * **Sesión PC (`SesionPC`):** Gestiona el arriendo de computadores del local e implementa la interfaz `ConTiempo` para calcular el cobro según el tiempo de uso y sus datos propios.
  * **Sesión Consola (`SesionConsola`):** Gestiona el uso de consolas de videojuegos e implementa la interfaz `ConTiempo` para calcular el valor correspondiente según la duración de la sesión.
  * **Impresión (`Impresion`):** Gestiona los trabajos de impresión y calcula su costo según los atributos propios del servicio.

* **Control de los servicios:**
  * Cada servicio tiene un código único que identifica el registro y no se puede repetir ni modificar después de creado.
  * Los servicios manejan estados ordenados para controlar en qué etapa se encuentran dentro del local.

* **Acciones que puede hacer el usuario en pantalla:**
  * Registrar clientes e ingresar nuevos servicios desde el formulario (`servicio-form.fxml`).
  * Ver todos los servicios en la tabla principal (`main-view.fxml`) y buscar registros en tiempo real.
  * Editar los datos de un servicio existente o actualizar su estado.
  * Eliminar un servicio seleccionado, pidiendo confirmación antes de borrarlo.

## 4. Organización del sistema (Arquitectura MVC)

El programa está desarrollado en JavaFX conectado a MySQL, ordenado en carpetas separadas bajo el patrón **Modelo-Vista-Controlador (MVC)**:

* **Modelo (`model`):** Contiene las clases del negocio (`Cliente`, `Servicio`, `SesionPC`, `SesionConsola`, `Impresion`) y la interfaz `ConTiempo`, junto con los cálculos de cobro y validaciones de datos.
* **Vista (`resources`):** Archivos visuales hechos en JavaFX (`main-view.fxml`, `servicio-form.fxml`, `hello-view.fxml`) con su hoja de estilos para mostrar la tabla principal y los formularios.
* **Controlador (`Controller`):** Clases `MainController` y `ServicioFormController`, que reciben las acciones de los botones en pantalla, validan los datos ingresados y se comunican con el repositorio sin mezclar código visual con base de datos.
* **Persistencia (`dao` y `repository`):** Contiene `ConexionBD`, las interfaces `ClienteDAO` y `ServicioDAO`, sus implementaciones `ClienteDAOMySQL` y `ServicioDAOMySQL`, y la clase `CyberRepository` para guardar, buscar, actualizar y eliminar los datos en MySQL de forma segura.

## 5. Base de datos y ejecución

1. Abrir MySQL e importar el archivo `cyber.sql` incluido en el repositorio para crear las tablas.
2. Verificar en `ConexionBD.java` que el usuario y contraseña coincidan con tu servidor MySQL local.
3. Abrir el proyecto en IntelliJ IDEA y ejecutar la clase `Launcher` (o desde consola con `mvn javafx:run`).
