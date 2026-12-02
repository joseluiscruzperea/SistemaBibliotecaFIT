# Sistema de Apartado y Biblioteca FIT — Programación Avanzada (MVC + SQL)

Proyecto estructurado bajo la misma arquitectura y estilo de programación que **ProyectoSistemaExamenes**:

## 1. Estructura de Paquetes (`src/main/java`)

* **`module-info.java`**: Configuración modular (`module Principal.SistemaBibliotecaFIT`).
* **`Principal.SistemaBibliotecaFIT`**
  * `Cbiblioteca.java`: Clase principal JavaFX (`Application`) con `cargadedatos()` y `ListCrud<T>`.
  * `Ejecutor.java`: Lanzador (`main`) que invoca `Cbiblioteca.main(args)`.
* **`Principal.SistemaBibliotecaFIT.Controlador`**
  * `Cvista.java`: Declaración de componentes `@FXML` y métodos `get...()`.
  * `ControladorPrincipal.java`: Configuración de `PropertyValueFactory`, enlace de `ListCrud.obtenerTodos()`, `Listeners` de `TableView` y `ComboBox`, ordenamiento con `.sort()`, validaciones y consultas/inserciones/actualizaciones SQL con `BaseDatos`.
* **`Principal.SistemaBibliotecaFIT.Librerias`**
  * `ListCrud.java`: Estructura genérica con `ObservableList<T>` (`agregar`, `buscar`, `obtenerTodos`, `modificar`, `eliminar`, `cantidad`).
* **`Principal.SistemaBibliotecaFIT.Modelo`**
  * `BaseDatos.java`: Operaciones SQL parametrizadas (`consultar`, `existe`, `insertar`, `eliminar`, `modificar`).
  * `ConexionBD.java`: Clase abstracta de conexión JDBC.
  * `Conexion_SQL.java` / `Conexion_Access.java`: Clases de conexión a la base de datos SQL.
  * `Libro.java`, `Usuario.java`, `Prestamo.java`, `Multa.java`, `RegistroAcceso.java`: Clases del modelo con atributos `String`, constructores, `getters`/`setters`, `hashCode`, `equals` y `toString`.
* **`Principal.SistemaBibliotecaFIT.Vista`**
  * `Vista.fxml`: Interfaz gráfica declarativa JavaFX.
  * `estilos.css`: Hoja de estilos para paneles y visibilidad de filas seleccionadas.

## 2. Base de Datos SQL

* **`BaseDatosBibliotecaFIT.sql`**: Script SQL completo con la creación de la base de datos `BibliotecaFIT`, sus tablas (`Libros`, `Usuarios`, `Prestamos`, `Multas`, `Accesos`), vistas (`ConsultaLibros`, `ConsultaUsuarios`, `ConsultaPrestamos`, `ConsultaMultas`, `ConsultaAccesos`) y registros iniciales de la FIT (ya ejecutado también en la instancia local `localhost\SQLEXPRESS`).
* **`DatosBiblioteca.accdb`**: Base de datos relacional local sincronizada en la raíz del proyecto para ejecución inmediata con `BaseDatos.java`.
