package Principal.SistemaBibliotecaFIT;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import Principal.SistemaBibliotecaFIT.Controlador.ControladorPrincipal;
import Principal.SistemaBibliotecaFIT.Controlador.Cvista;
import Principal.SistemaBibliotecaFIT.Librerias.ListCrud;
import Principal.SistemaBibliotecaFIT.Modelo.BaseDatos;
import Principal.SistemaBibliotecaFIT.Modelo.Conexion_SQL;
import Principal.SistemaBibliotecaFIT.Modelo.Cuenta;
import Principal.SistemaBibliotecaFIT.Modelo.Libro;
import Principal.SistemaBibliotecaFIT.Modelo.Multa;
import Principal.SistemaBibliotecaFIT.Modelo.Prestamo;
import Principal.SistemaBibliotecaFIT.Modelo.RegistroAcceso;
import Principal.SistemaBibliotecaFIT.Modelo.Usuario;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Cbiblioteca extends javafx.application.Application {

    static ListCrud<Libro> listalibros;
    static ListCrud<Usuario> listausuarios;
    static ListCrud<Prestamo> listaprestamos;
    static ListCrud<Multa> listamultas;
    static ListCrud<RegistroAcceso> listaaccesos;
    static ListCrud<Cuenta> listacuentas;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("Vista/Vista.fxml"));

        Parent root = loader.load();

        Cvista vista = loader.getController();
        System.out.println("son " + listalibros.cantidad() + " ejemplares en el catálogo");

        ControladorPrincipal controlador = new ControladorPrincipal(
                vista, listalibros, listausuarios, listaprestamos, listamultas, listaaccesos, listacuentas);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("Vista/estilos.css").toExternalForm());

        stage.setTitle("Sistema Integral de Apartado y Biblioteca - FIT UAT");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void cargadedatos() {
        inicializarArchivoSQLSiNoExiste();
        asegurarTablasExtra();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        listalibros = new ListCrud<>();
        listausuarios = new ListCrud<>();
        listaprestamos = new ListCrud<>();
        listamultas = new ListCrud<>();
        listaaccesos = new ListCrud<>();
        listacuentas = new ListCrud<>();

        ArrayList<String[]> datosLibros = bd.consultar("Libros", "*", "");
        ArrayList<String[]> datosUsuarios = bd.consultar("Usuarios", "*", "");
        ArrayList<String[]> datosPrestamos = bd.consultar("Prestamos", "*", "");
        ArrayList<String[]> datosMultas = bd.consultar("Multas", "*", "");
        ArrayList<String[]> datosAccesos = bd.consultar("Accesos", "*", "");
        ArrayList<String[]> datosCuentas = bd.consultar("Cuentas", "*", "");

        try {
            for (String[] d : datosLibros) {
                Libro nodo = new Libro(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8], d[9], d[10]);
                listalibros.agregar(nodo);
            }

            for (String[] d : datosUsuarios) {
                Usuario nodo = new Usuario(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8]);
                listausuarios.agregar(nodo);
            }

            for (String[] d : datosPrestamos) {
                Prestamo nodo = new Prestamo(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8]);
                listaprestamos.agregar(nodo);
            }

            for (String[] d : datosMultas) {
                Multa nodo = new Multa(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7]);
                listamultas.agregar(nodo);
            }

            for (String[] d : datosAccesos) {
                String salida = (d.length > 9 && d[9] != null && !d[9].isEmpty()) ? d[9] : "En curso";
                RegistroAcceso nodo = new RegistroAcceso(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8], salida);
                listaaccesos.agregar(nodo);
            }

            for (String[] d : datosCuentas) {
                Cuenta nodo = new Cuenta(d[0], d[1], d[2], d[3]);
                listacuentas.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    private static void asegurarTablasExtra() {
        File archivo = new File("DatosBiblioteca.accdb");
        if (!archivo.exists()) {
            return;
        }
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection con = DriverManager.getConnection("jdbc:ucanaccess://DatosBiblioteca.accdb", "", "");
                 Statement st = con.createStatement()) {

                if (!existeTabla(con, "Cuentas")) {
                    st.execute("CREATE TABLE Cuentas (Usuario TEXT(40) PRIMARY KEY, Password TEXT(60), Nombre TEXT(100), Rol TEXT(30))");
                    BaseDatos bd = new BaseDatos(con);
                    bd.insertar("Cuentas", "Usuario, Password, Nombre, Rol",
                            new String[] { "admin", "1234", "Getsel Giadans", "Jefatura" });
                    bd.insertar("Cuentas", "Usuario, Password, Nombre, Rol",
                            new String[] { "mostrador", "1234", "Mariana Rojas", "Auxiliar" });
                }

                if (!existeTabla(con, "Cooldown")) {
                    st.execute("CREATE TABLE Cooldown (Clave TEXT(60) PRIMARY KEY, Matricula TEXT(20), Isbn TEXT(30), FechaDevolucion TEXT(20))");
                }

                // Asegurar columna FechaHoraSalida en Accesos
                if (!existeColumna(con, "Accesos", "FechaHoraSalida")) {
                    st.execute("ALTER TABLE Accesos ADD COLUMN FechaHoraSalida TEXT(30)");
                    st.execute("UPDATE Accesos SET FechaHoraSalida = 'En curso' WHERE FechaHoraSalida IS NULL");
                }

                // Asegurar matrícula de ejemplo UAT 2223390043 en Usuarios (sin carrera específica)
                BaseDatos bdCheck = new BaseDatos(con);
                if (bdCheck.consultar("Usuarios", "Matricula", "Matricula = '2223390043'").isEmpty()) {
                    bdCheck.insertar("Usuarios",
                            "Matricula, Nombre, Tipo, Carrera, Correo, PrestamosActivos, LimiteLibros, Adeudo, Semaforo",
                            new String[] { "2223390043", "José Luis Cruz Perea", "Alumno", "General",
                                    "a2223390043@alumnos.uat.edu.mx", "0", "3", "0.00", "VERDE (Apto)" });
                } else {
                    bdCheck.modificar("Usuarios", "Carrera", "General", "Matricula = '2223390043'");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean existeColumna(Connection con, String nombreTabla, String nombreColumna) {
        try (ResultSet rs = con.getMetaData().getColumns(null, null, null, null)) {
            while (rs.next()) {
                if (nombreTabla.equalsIgnoreCase(rs.getString("TABLE_NAME"))
                        && nombreColumna.equalsIgnoreCase(rs.getString("COLUMN_NAME"))) {
                    return true;
                }
            }
        } catch (Exception e) {
        }
        return false;
    }

    private static boolean existeTabla(Connection con, String nombreTabla) {
        try (ResultSet rs = con.getMetaData().getTables(null, null, null, new String[] { "TABLE" })) {
            while (rs.next()) {
                if (nombreTabla.equalsIgnoreCase(rs.getString("TABLE_NAME"))) {
                    return true;
                }
            }
        } catch (Exception e) {
        }
        return false;
    }

    private static void inicializarArchivoSQLSiNoExiste() {
        File archivo = new File("DatosBiblioteca.accdb");
        if (archivo.exists()) {
            return;
        }
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection con = DriverManager.getConnection("jdbc:ucanaccess://DatosBiblioteca.accdb;newDatabaseVersion=V2010", "", "");
                 Statement st = con.createStatement()) {

                st.execute("CREATE TABLE Libros (FolioTarjeta TEXT(20) PRIMARY KEY, CodigoBarras TEXT(30), Isbn TEXT(30), Titulo TEXT(150), Autor TEXT(100), Carrera TEXT(80), ClasificacionDewey TEXT(40), PalabrasClave TEXT(200), UbicacionEstante TEXT(50), Estado TEXT(40), LectorActual TEXT(150))");
                st.execute("CREATE TABLE Usuarios (Matricula TEXT(20) PRIMARY KEY, Nombre TEXT(120), Tipo TEXT(30), Carrera TEXT(80), Correo TEXT(100), PrestamosActivos TEXT(10), LimiteLibros TEXT(10), Adeudo TEXT(20), Semaforo TEXT(40))");
                st.execute("CREATE TABLE Prestamos (IdPrestamo TEXT(30) PRIMARY KEY, Matricula TEXT(20), NombreUsuario TEXT(120), FolioTarjeta TEXT(20), TituloLibro TEXT(150), FechaPrestamo TEXT(20), FechaLimite TEXT(20), Prorrogas TEXT(10), Estado TEXT(40))");
                st.execute("CREATE TABLE Multas (IdMulta TEXT(30) PRIMARY KEY, IdPrestamo TEXT(30), Matricula TEXT(20), NombreUsuario TEXT(120), Monto TEXT(20), Fecha TEXT(20), Motivo TEXT(200), Estado TEXT(30))");
                st.execute("CREATE TABLE Accesos (IdAcceso TEXT(30) PRIMARY KEY, Matricula TEXT(20), NombreUsuario TEXT(120), Carrera TEXT(80), TipoServicio TEXT(60), Computadora TEXT(20), Horas TEXT(10), FechaHoraEntrada TEXT(30), Estado TEXT(30), FechaHoraSalida TEXT(30))");
                st.execute("CREATE TABLE Cuentas (Usuario TEXT(40) PRIMARY KEY, Password TEXT(60), Nombre TEXT(100), Rol TEXT(30))");
                st.execute("CREATE TABLE Cooldown (Clave TEXT(60) PRIMARY KEY, Matricula TEXT(20), Isbn TEXT(30), FechaDevolucion TEXT(20))");

                BaseDatos bd = new BaseDatos(con);

                String[][] usuarios = {
                    {"2223390043", "José Luis Cruz Perea", "Alumno", "General", "a2223390043@alumnos.uat.edu.mx", "0", "3", "0.00", "VERDE (Apto)"},
                    {"2021001", "Juan Pérez Ramos", "Alumno", "Ingeniería Civil", "juan.perez@uat.edu.mx", "1", "3", "0.00", "VERDE (Apto)"},
                    {"2021002", "Carlos Garza López", "Alumno", "Ingeniería Civil", "carlos.garza@uat.edu.mx", "0", "3", "40.00", "ROJO (Moroso)"},
                    {"2022001", "Mariana Tovar Méndez", "Alumno", "Ingeniería Industrial", "mariana.tovar@uat.edu.mx", "0", "3", "0.00", "VERDE (Apto)"},
                    {"2022002", "Luis García Morán", "Alumno", "Ingeniería Industrial", "luis.garcia@uat.edu.mx", "3", "3", "0.00", "AMARILLO (Límite)"},
                    {"2023001", "Sofía Mendoza Ríos", "Alumno", "Lic. en Negocios y Tecnologías", "sofia.mendoza@uat.edu.mx", "0", "3", "0.00", "VERDE (Apto)"},
                    {"2023002", "Alejandro Castillo Wong", "Alumno", "Lic. en Negocios y Tecnologías", "alejandro.castillo@uat.edu.mx", "0", "3", "0.00", "VERDE (Apto)"},
                    {"DOC-101", "Roberto Carlos Morales Ruiz", "Docente", "Ingeniería Civil", "roberto.morales@uat.edu.mx", "0", "5", "0.00", "VERDE (Apto)"},
                    {"DOC-102", "Claudia Patricia Garza", "Docente", "Ingeniería Industrial", "claudia.garza@uat.edu.mx", "0", "5", "0.00", "VERDE (Apto)"},
                    {"DOC-103", "Fernando Treviño Peña", "Docente", "Lic. en Negocios y Tecnologías", "fernando.trevino@uat.edu.mx", "0", "5", "0.00", "VERDE (Apto)"}
                };
                for (String[] u : usuarios) {
                    bd.insertar("Usuarios", "Matricula, Nombre, Tipo, Carrera, Correo, PrestamosActivos, LimiteLibros, Adeudo, Semaforo", u);
                }

                String[][] libros = {
                    {"TARJ-0001", "CIV-101", "978-607-481-888-8", "Mecánica de Suelos y Cimentaciones", "Braja M. Das", "Ingeniería Civil", "624.151 DAS", "suelos, cimentaciones, geotecnia, terzaghi", "Estante CIV-A1", "Prestado", "2021001 - Juan Pérez Ramos"},
                    {"TARJ-0002", "CIV-102", "978-607-481-888-8", "Mecánica de Suelos y Cimentaciones", "Braja M. Das", "Ingeniería Civil", "624.151 DAS", "suelos, cimentaciones, geotecnia, terzaghi", "Estante CIV-A1", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0003", "CIV-201", "978-968-18-6228-2", "Diseño de Estructuras de Concreto Reforzado", "Jack C. McCormac", "Ingeniería Civil", "624.183 MAC", "estructuras, concreto, vigas, columnas, losas, sismo", "Estante CIV-A2", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0004", "CIV-202", "978-968-18-6228-2", "Diseño de Estructuras de Concreto Reforzado", "Jack C. McCormac", "Ingeniería Civil", "624.183 MAC", "estructuras, concreto, vigas, columnas, losas, sismo", "Estante CIV-A2", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0005", "CIV-RES-01", "978-000-000-001-1", "Normas Técnicas Complementarias de Construcción", "Colegio de Ing. Civiles", "Ingeniería Civil", "624.021 NOR", "normas, construccion, reglamento, sala, reserva", "Estante RESERVA-01", "Solo Sala", "Reserva / Solo Sala (RN-03)"},
                    {"TARJ-0006", "IND-101", "978-607-32-4115-1", "Investigación de Operaciones", "Hamdy A. Taha", "Ingeniería Industrial", "658.403 TAH", "investigacion de operaciones, simplex, redes", "Estante IND-B1", "Prestado", "2022002 - Luis García Morán"},
                    {"TARJ-0007", "IND-102", "978-607-32-4115-1", "Investigación de Operaciones", "Hamdy A. Taha", "Ingeniería Industrial", "658.403 TAH", "investigacion de operaciones, simplex, redes", "Estante IND-B1", "Prestado", "2022002 - Luis García Morán"},
                    {"TARJ-0008", "IND-103", "978-607-32-4115-1", "Investigación de Operaciones", "Hamdy A. Taha", "Ingeniería Industrial", "658.403 TAH", "investigacion de operaciones, simplex, redes", "Estante IND-B1", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0009", "IND-201", "978-607-15-0985-7", "Control Estadístico de la Calidad y Seis Sigma", "H. Gutiérrez Pulido", "Ingeniería Industrial", "658.562 GUT", "calidad, seis sigma, graficos de control, muestreo", "Estante IND-B2", "Prestado", "2022002 - Luis García Morán"},
                    {"TARJ-0010", "IND-202", "978-607-15-0985-7", "Control Estadístico de la Calidad y Seis Sigma", "H. Gutiérrez Pulido", "Ingeniería Industrial", "658.562 GUT", "calidad, seis sigma, graficos de control, muestreo", "Estante IND-B2", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0011", "IND-RES-01", "978-000-000-002-2", "Manual de Seguridad e Higiene Industrial y Normas STPS", "Comité de Seguridad FIT", "Ingeniería Industrial", "658.382 MAN", "seguridad, higiene, stps, ergonomia, reserva", "Estante RESERVA-02", "Solo Sala", "Reserva / Solo Sala (RN-03)"},
                    {"TARJ-0012", "NEG-101", "978-607-744-890-7", "Comercio Internacional e Incoterms 2020", "Carlos Morales", "Lic. en Negocios y Tecnologías", "382.01 MOR", "comercio internacional, incoterms, aduanas, logistica", "Estante NEG-C1", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0013", "NEG-102", "978-607-744-890-7", "Comercio Internacional e Incoterms 2020", "Carlos Morales", "Lic. en Negocios y Tecnologías", "382.01 MOR", "comercio internacional, incoterms, aduanas, logistica", "Estante NEG-C1", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0014", "NEG-201", "978-607-15-0810-2", "Administración Estratégica y Política de Negocios", "Thomas L. Wheelen", "Lic. en Negocios y Tecnologías", "658.401 WHE", "administracion, estrategia, foda, negocios, liderazgo", "Estante NEG-C2", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0015", "BAS-101", "978-607-481-777-5", "Cálculo de Una Variable: Trascendentes Tempranas", "James Stewart", "Ciencias Básicas / Tronco Común", "515.1 STE", "calculo, derivadas, integrales, funciones, limites", "Estante BAS-D1", "Disponible", "Disponible en Estantería"},
                    {"TARJ-0016", "BAS-102", "978-607-481-777-5", "Cálculo de Una Variable: Trascendentes Tempranas", "James Stewart", "Ciencias Básicas / Tronco Común", "515.1 STE", "calculo, derivadas, integrales, funciones, limites", "Estante BAS-D1", "Disponible", "Disponible en Estantería"}
                };
                for (String[] l : libros) {
                    bd.insertar("Libros", "FolioTarjeta, CodigoBarras, Isbn, Titulo, Autor, Carrera, ClasificacionDewey, PalabrasClave, UbicacionEstante, Estado, LectorActual", l);
                }

                String[][] prestamos = {
                    {"PR-2026-0001", "2021001", "Juan Pérez Ramos", "TARJ-0001", "Mecánica de Suelos y Cimentaciones", "18/11/2026", "20/11/2026", "0", "Activo"},
                    {"PR-2026-0002", "2022002", "Luis García Morán", "TARJ-0006", "Investigación de Operaciones", "18/11/2026", "20/11/2026", "0", "Activo"},
                    {"PR-2026-0003", "2022002", "Luis García Morán", "TARJ-0007", "Investigación de Operaciones", "18/11/2026", "20/11/2026", "0", "Activo"},
                    {"PR-2026-0004", "2022002", "Luis García Morán", "TARJ-0009", "Control Estadístico de la Calidad y Seis Sigma", "18/11/2026", "20/11/2026", "0", "Activo"},
                    {"PR-2026-HIST", "2021002", "Carlos Garza López", "TARJ-0003", "Diseño de Estructuras de Concreto Reforzado", "10/11/2026", "12/11/2026", "0", "Devuelto con Retraso"}
                };
                for (String[] p : prestamos) {
                    bd.insertar("Prestamos", "IdPrestamo, Matricula, NombreUsuario, FolioTarjeta, TituloLibro, FechaPrestamo, FechaLimite, Prorrogas, Estado", p);
                }

                bd.insertar("Multas", "IdMulta, IdPrestamo, Matricula, NombreUsuario, Monto, Fecha, Motivo, Estado",
                        new String[] {"MUL-0001", "PR-2026-HIST", "2021002", "Carlos Garza López", "40.00", "16/11/2026", "Retraso de 2 días hábiles en Diseño de Estructuras ($20/día)", "Pendiente"});

                String[][] accesos = {
                    {"ACC-0001", "2021001", "Juan Pérez Ramos", "Ingeniería Civil", "Uso de Computadora", "PC-04", "2", "19/11/2026 09:00", "En Sesión", "En curso"},
                    {"ACC-0002", "2022001", "Mariana Tovar Méndez", "Ingeniería Industrial", "Consulta en Sala", "N/A (Sala)", "0", "19/11/2026 09:30", "En Sesión", "En curso"},
                    {"ACC-0003", "2023001", "Sofía Mendoza Ríos", "Lic. en Negocios y Tecnologías", "Uso de Computadora", "PC-07", "1", "19/11/2026 10:00", "En Sesión", "En curso"}
                };
                for (String[] a : accesos) {
                    bd.insertar("Accesos", "IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado, FechaHoraSalida", a);
                }

                bd.insertar("Cuentas", "Usuario, Password, Nombre, Rol",
                        new String[] { "admin", "1234", "Getsel Giadans", "Jefatura" });
                bd.insertar("Cuentas", "Usuario, Password, Nombre, Rol",
                        new String[] { "mostrador", "1234", "Mariana Rojas", "Auxiliar" });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        cargadedatos();
        launch(args);
    }
}
