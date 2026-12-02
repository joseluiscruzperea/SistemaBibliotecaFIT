package Principal.SistemaBibliotecaFIT.Controlador;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Optional;

import Principal.SistemaBibliotecaFIT.Librerias.ListCrud;
import Principal.SistemaBibliotecaFIT.Modelo.BaseDatos;
import Principal.SistemaBibliotecaFIT.Modelo.Conexion_SQL;
import Principal.SistemaBibliotecaFIT.Modelo.Cuenta;
import Principal.SistemaBibliotecaFIT.Modelo.Libro;
import Principal.SistemaBibliotecaFIT.Modelo.Multa;
import Principal.SistemaBibliotecaFIT.Modelo.Prestamo;
import Principal.SistemaBibliotecaFIT.Modelo.RegistroAcceso;
import Principal.SistemaBibliotecaFIT.Modelo.Usuario;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.cell.PropertyValueFactory;

public class ControladorPrincipal {

    private Cvista vista;
    private static ListCrud<Libro> listalibros;
    private static ListCrud<Usuario> listausuarios;
    private static ListCrud<Prestamo> listaprestamos;
    private static ListCrud<Multa> listamultas;
    private static ListCrud<RegistroAcceso> listaaccesos;
    private static ListCrud<Cuenta> listacuentas;

    private String usuarioSesion = "";
    private String nombreOperador = "";
    private String rolSesion = "";

    public ControladorPrincipal(Cvista vista2, ListCrud<Libro> libros, ListCrud<Usuario> usuarios,
            ListCrud<Prestamo> prestamos, ListCrud<Multa> multas, ListCrud<RegistroAcceso> accesos,
            ListCrud<Cuenta> cuentas) {

        this.vista = vista2;
        listalibros = libros;
        listausuarios = usuarios;
        listaprestamos = prestamos;
        listamultas = multas;
        listaaccesos = accesos;
        listacuentas = cuentas;

        // 1. Carga de opciones en ComboBox de filtros, ordenamiento y servicios
        this.vista.getCcarreraFiltro().getItems().addAll(
                "Todas las Carreras",
                "Ingeniería Civil",
                "Ingeniería Industrial",
                "Lic. en Negocios y Tecnologías",
                "Ciencias Básicas / Tronco Común"
        );
        this.vista.getCordenarLibros().getItems().addAll("Por Tarjeta", "Por Título", "Por Dewey", "Por Carrera");
        this.vista.getCordenarPrestamos().getItems().addAll("Por Folio", "Por Alumno", "Por Matrícula");
        this.vista.getCordenarUsuarios().getItems().addAll("Por Matrícula", "Por Nombre", "Por Carrera");
        this.vista.getCordenarCuentas().getItems().addAll("Por Usuario", "Por Nombre", "Por Rol");
        this.vista.getCcrudCuentaRol().getItems().addAll("Auxiliar", "Jefatura");

        this.vista.getCtipoServicio().getItems().addAll("Consulta en Sala", "Uso de Computadora");
        this.vista.getCcomputadora().getItems().addAll(
                "N/A (Sala)", "PC-01", "PC-02", "PC-03", "PC-04", "PC-05",
                "PC-06", "PC-07", "PC-08", "PC-09", "PC-10"
        );

        // 2. Configuración de Columnas con PropertyValueFactory
        this.vista.getColFolioTarjeta().setCellValueFactory(new PropertyValueFactory<>("folioTarjeta"));
        this.vista.getColCodigoBarras().setCellValueFactory(new PropertyValueFactory<>("codigoBarras"));
        this.vista.getColTituloLibro().setCellValueFactory(new PropertyValueFactory<>("titulo"));
        this.vista.getColAutorLibro().setCellValueFactory(new PropertyValueFactory<>("autor"));
        this.vista.getColCarreraLibro().setCellValueFactory(new PropertyValueFactory<>("carrera"));
        this.vista.getColDeweyLibro().setCellValueFactory(new PropertyValueFactory<>("clasificacionDewey"));
        this.vista.getColEstanteLibro().setCellValueFactory(new PropertyValueFactory<>("ubicacionEstante"));
        this.vista.getColEstadoLibro().setCellValueFactory(new PropertyValueFactory<>("estado"));
        this.vista.getColLectorActual().setCellValueFactory(new PropertyValueFactory<>("lectorActual"));

        this.vista.getColIdPrestamo().setCellValueFactory(new PropertyValueFactory<>("idPrestamo"));
        this.vista.getColMatPrestamo().setCellValueFactory(new PropertyValueFactory<>("matricula"));
        this.vista.getColNomPrestamo().setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        this.vista.getColTarjetaPrestamo().setCellValueFactory(new PropertyValueFactory<>("folioTarjeta"));
        this.vista.getColLibroPrestamo().setCellValueFactory(new PropertyValueFactory<>("tituloLibro"));
        this.vista.getColFechaPrestamo().setCellValueFactory(new PropertyValueFactory<>("fechaPrestamo"));
        this.vista.getColFechaLimite().setCellValueFactory(new PropertyValueFactory<>("fechaLimite"));
        this.vista.getColProrrogas().setCellValueFactory(new PropertyValueFactory<>("prorrogas"));
        this.vista.getColEstadoPrestamo().setCellValueFactory(new PropertyValueFactory<>("estado"));

        this.vista.getColIdMulta().setCellValueFactory(new PropertyValueFactory<>("idMulta"));
        this.vista.getColPrestamoMulta().setCellValueFactory(new PropertyValueFactory<>("idPrestamo"));
        this.vista.getColMatMulta().setCellValueFactory(new PropertyValueFactory<>("matricula"));
        this.vista.getColNomMulta().setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        this.vista.getColMontoMulta().setCellValueFactory(new PropertyValueFactory<>("monto"));
        this.vista.getColFechaMulta().setCellValueFactory(new PropertyValueFactory<>("fecha"));
        this.vista.getColMotivoMulta().setCellValueFactory(new PropertyValueFactory<>("motivo"));
        this.vista.getColEstadoMulta().setCellValueFactory(new PropertyValueFactory<>("estado"));

        this.vista.getColIdAcceso().setCellValueFactory(new PropertyValueFactory<>("idAcceso"));
        this.vista.getColMatAcceso().setCellValueFactory(new PropertyValueFactory<>("matricula"));
        this.vista.getColNomAcceso().setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        this.vista.getColCarreraAcceso().setCellValueFactory(new PropertyValueFactory<>("carrera"));
        this.vista.getColServicioAcceso().setCellValueFactory(new PropertyValueFactory<>("tipoServicio"));
        this.vista.getColPcAcceso().setCellValueFactory(new PropertyValueFactory<>("computadora"));
        this.vista.getColHorasAcceso().setCellValueFactory(new PropertyValueFactory<>("horas"));
        this.vista.getColEntradaAcceso().setCellValueFactory(new PropertyValueFactory<>("fechaHoraEntrada"));
        this.vista.getColEstadoAcceso().setCellValueFactory(new PropertyValueFactory<>("estado"));

        this.vista.getColMatUsuario().setCellValueFactory(new PropertyValueFactory<>("matricula"));
        this.vista.getColNomUsuario().setCellValueFactory(new PropertyValueFactory<>("nombre"));
        this.vista.getColTipoUsuario().setCellValueFactory(new PropertyValueFactory<>("tipo"));
        this.vista.getColCarreraUsuario().setCellValueFactory(new PropertyValueFactory<>("carrera"));
        this.vista.getColCorreoUsuario().setCellValueFactory(new PropertyValueFactory<>("correo"));
        this.vista.getColPrestamosUsuario().setCellValueFactory(new PropertyValueFactory<>("prestamosActivos"));
        this.vista.getColLimiteUsuario().setCellValueFactory(new PropertyValueFactory<>("limiteLibros"));
        this.vista.getColAdeudoUsuario().setCellValueFactory(new PropertyValueFactory<>("adeudo"));
        this.vista.getColSemaforoUsuario().setCellValueFactory(new PropertyValueFactory<>("semaforo"));

        this.vista.getColCuentaUsuario().setCellValueFactory(new PropertyValueFactory<>("usuario"));
        this.vista.getColCuentaPassword().setCellValueFactory(new PropertyValueFactory<>("password"));
        this.vista.getColCuentaNombre().setCellValueFactory(new PropertyValueFactory<>("nombre"));
        this.vista.getColCuentaRol().setCellValueFactory(new PropertyValueFactory<>("rol"));

        // 3. Enlace de listas con sus respectivas Tablas
        this.vista.getTlibros().setItems(listalibros.obtenerTodos());
        this.vista.getTprestamos().setItems(listaprestamos.obtenerTodos());
        this.vista.getTmultas().setItems(listamultas.obtenerTodos());
        this.vista.getTaccesos().setItems(listaaccesos.obtenerTodos());
        this.vista.getTusuarios().setItems(listausuarios.obtenerTodos());
        this.vista.getTcuentas().setItems(listacuentas.obtenerTodos());

        // 4. Configuración de Listeners (ComboBox y TableView)

        // Listener Tabla Libros
        this.vista.getTlibros().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtDetalleLibro().setText(
                        "FOLIO TARJETA DEWEY: " + newValue.getFolioTarjeta()
                        + "   |   CÓDIGO: " + newValue.getCodigoBarras()
                        + "   |   ISBN: " + newValue.getIsbn()
                        + "   |   DEWEY: " + newValue.getClasificacionDewey() + "\n"
                        + "TÍTULO: " + newValue.getTitulo() + "   —   AUTOR: " + newValue.getAutor() + "\n"
                        + "CARRERA: " + newValue.getCarrera() + "   |   UBICACIÓN: " + newValue.getUbicacionEstante() + "\n"
                        + "PALABRAS CLAVE: " + newValue.getPalabrasClave()
                        + "   |   ESTADO: " + newValue.getEstado() + " (" + newValue.getLectorActual() + ")"
                );
            }
        });

        // Listener ComboBox Filtro Carrera en Catálogo
        this.vista.getCcarreraFiltro().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Todas las Carreras")) {
                    Libros("");
                } else {
                    Libros("Carrera = '" + newValue + "'");
                }
                if (!listalibros.obtenerTodos().isEmpty()) {
                    this.vista.getTlibros().getSelectionModel().selectFirst();
                } else {
                    this.vista.getTxtDetalleLibro().clear();
                }
                this.vista.getTlibros().refresh();
            }
        });

        // Listener ComboBox Ordenar Libros con .sort()
        this.vista.getCordenarLibros().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Por Tarjeta")) {
                    listalibros.obtenerTodos().sort((a, b) -> a.getFolioTarjeta().compareToIgnoreCase(b.getFolioTarjeta()));
                } else if (newValue.equals("Por Título")) {
                    listalibros.obtenerTodos().sort((a, b) -> a.getTitulo().compareToIgnoreCase(b.getTitulo()));
                } else if (newValue.equals("Por Dewey")) {
                    listalibros.obtenerTodos().sort((a, b) -> a.getClasificacionDewey().compareToIgnoreCase(b.getClasificacionDewey()));
                } else if (newValue.equals("Por Carrera")) {
                    listalibros.obtenerTodos().sort((a, b) -> a.getCarrera().compareToIgnoreCase(b.getCarrera()));
                }
                if (!listalibros.obtenerTodos().isEmpty()) {
                    this.vista.getTlibros().getSelectionModel().selectFirst();
                }
                this.vista.getTlibros().refresh();
            }
        });

        // Listener Tabla Préstamos
        this.vista.getTprestamos().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtTicketPrestamo().setText(
                        "==================================================================\n"
                        + "       UAT · FACULTAD DE INGENIERÍA (FIT) — TICKET DE APARTADO    \n"
                        + "==================================================================\n"
                        + "Folio Préstamo : " + newValue.getIdPrestamo() + "   |   Estado: " + newValue.getEstado() + "\n"
                        + "Lector         : " + newValue.getNombreUsuario() + " (Matrícula: " + newValue.getMatricula() + ")\n"
                        + "Tarjeta Dewey  : " + newValue.getFolioTarjeta() + "   |   Obra: " + newValue.getTituloLibro() + "\n"
                        + "Fecha Salida   : " + newValue.getFechaPrestamo() + "   |   Fecha Límite Entrega: " + newValue.getFechaLimite() + "\n"
                        + "Prórrogas      : " + newValue.getProrrogas() + " de 2 utilizadas (Plazo: 2 días hábiles | Multa: $20/día)\n"
                        + "=================================================================="
                );
            }
        });

        // Listener ComboBox Ordenar Préstamos con .sort()
        this.vista.getCordenarPrestamos().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Por Folio")) {
                    listaprestamos.obtenerTodos().sort((a, b) -> a.getIdPrestamo().compareToIgnoreCase(b.getIdPrestamo()));
                } else if (newValue.equals("Por Alumno")) {
                    listaprestamos.obtenerTodos().sort((a, b) -> a.getNombreUsuario().compareToIgnoreCase(b.getNombreUsuario()));
                } else if (newValue.equals("Por Matrícula")) {
                    listaprestamos.obtenerTodos().sort((a, b) -> a.getMatricula().compareToIgnoreCase(b.getMatricula()));
                }
                if (!listaprestamos.obtenerTodos().isEmpty()) {
                    this.vista.getTprestamos().getSelectionModel().selectFirst();
                }
                this.vista.getTprestamos().refresh();
            }
        });

        // Listener Tabla Multas
        this.vista.getTmultas().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtDetalleMultaCorte().setText(
                        "DETALLE DE MULTA SELECCIONADA:\n"
                        + "Folio Multa: " + newValue.getIdMulta() + "   |   Préstamo Asociado: " + newValue.getIdPrestamo() + "\n"
                        + "Alumno     : " + newValue.getNombreUsuario() + " (" + newValue.getMatricula() + ")\n"
                        + "Monto      : $" + newValue.getMonto() + "   |   Fecha: " + newValue.getFecha() + "   |   Estado: " + newValue.getEstado() + "\n"
                        + "Motivo     : " + newValue.getMotivo()
                );
            }
        });

        // Listener ComboBox Tipo de Servicio en Sala / Cómputo
        this.vista.getCtipoServicio().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Consulta en Sala")) {
                    this.vista.getCcomputadora().getSelectionModel().select("N/A (Sala)");
                    this.vista.getTxtHorasPc().setText("0");
                } else {
                    this.vista.getCcomputadora().getSelectionModel().select("PC-01");
                    this.vista.getTxtHorasPc().setText("2");
                }
            }
        });

        // Listener Tabla Usuarios (Padrón de Lectores)
        this.vista.getTusuarios().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtReporteUsuario().setText(
                        "RESUMEN DEL LECTOR SELECCIONADO:\n"
                        + "Matrícula: " + newValue.getMatricula() + "   |   Nombre: " + newValue.getNombre() + "\n"
                        + "Tipo     : " + newValue.getTipo() + "   |   Carrera: " + newValue.getCarrera() + "\n"
                        + "Préstamos Activos: " + newValue.getPrestamosActivos() + " de " + newValue.getLimiteLibros()
                        + "   |   Adeudo en Multas: $" + newValue.getAdeudo()
                        + "   |   Semáforo: " + newValue.getSemaforo()
                );
            }
        });

        // Listener ComboBox Ordenar Usuarios con .sort()
        this.vista.getCordenarUsuarios().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Por Matrícula")) {
                    listausuarios.obtenerTodos().sort((a, b) -> a.getMatricula().compareToIgnoreCase(b.getMatricula()));
                } else if (newValue.equals("Por Nombre")) {
                    listausuarios.obtenerTodos().sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
                } else if (newValue.equals("Por Carrera")) {
                    listausuarios.obtenerTodos().sort((a, b) -> a.getCarrera().compareToIgnoreCase(b.getCarrera()));
                }
                if (!listausuarios.obtenerTodos().isEmpty()) {
                    this.vista.getTusuarios().getSelectionModel().selectFirst();
                }
                this.vista.getTusuarios().refresh();
            }
        });

        // Listener Tabla Cuentas + Búsqueda en tiempo real + Ordenamiento
        this.vista.getTcuentas().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtCrudCuentaUser().setText(newValue.getUsuario());
                this.vista.getTxtCrudCuentaPass().setText(newValue.getPassword());
                this.vista.getTxtCrudCuentaNombre().setText(newValue.getNombre());
                this.vista.getCcrudCuentaRol().getSelectionModel().select(newValue.getRol());
            }
        });
        this.vista.getTxtBuscarCuenta().textProperty().addListener((observable, oldValue, newValue) -> {
            buscarCuentasEnTiempoReal();
        });
        this.vista.getCordenarCuentas().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                if (newValue.equals("Por Usuario")) {
                    listacuentas.obtenerTodos().sort((a, b) -> a.getUsuario().compareToIgnoreCase(b.getUsuario()));
                } else if (newValue.equals("Por Nombre")) {
                    listacuentas.obtenerTodos().sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
                } else if (newValue.equals("Por Rol")) {
                    listacuentas.obtenerTodos().sort((a, b) -> a.getRol().compareToIgnoreCase(b.getRol()));
                }
                if (!listacuentas.obtenerTodos().isEmpty()) {
                    this.vista.getTcuentas().getSelectionModel().selectFirst();
                }
                this.vista.getTcuentas().refresh();
            }
        });

        // 5. Eventos de Botones
        configurarEventosBotones();

        // 6. Selección inicial automática del primer registro
        this.vista.getCcarreraFiltro().getSelectionModel().selectFirst();
        this.vista.getCordenarLibros().getSelectionModel().selectFirst();
        this.vista.getCordenarPrestamos().getSelectionModel().selectFirst();
        this.vista.getCordenarUsuarios().getSelectionModel().selectFirst();
        this.vista.getCordenarCuentas().getSelectionModel().selectFirst();
        this.vista.getCcrudCuentaRol().getSelectionModel().selectFirst();
        this.vista.getCtipoServicio().getSelectionModel().selectFirst();
        this.vista.getCcomputadora().getSelectionModel().selectFirst();

        if (!listalibros.obtenerTodos().isEmpty()) {
            this.vista.getTlibros().getSelectionModel().selectFirst();
        }
        if (!listaprestamos.obtenerTodos().isEmpty()) {
            this.vista.getTprestamos().getSelectionModel().selectFirst();
        }
        if (!listamultas.obtenerTodos().isEmpty()) {
            this.vista.getTmultas().getSelectionModel().selectFirst();
        }
        if (!listaaccesos.obtenerTodos().isEmpty()) {
            this.vista.getTaccesos().getSelectionModel().selectFirst();
        }
        if (!listausuarios.obtenerTodos().isEmpty()) {
            this.vista.getTusuarios().getSelectionModel().selectFirst();
        }
        if (!listacuentas.obtenerTodos().isEmpty()) {
            this.vista.getTcuentas().getSelectionModel().selectFirst();
        }
    }

    private void configurarEventosBotones() {
        // Login y cierre de sesión
        this.vista.getBtnIniciarSesion().setOnAction(e -> iniciarSesion());
        this.vista.getTxtPasswordLogin().setOnAction(e -> iniciarSesion());
        this.vista.getBtnCerrarSesion().setOnAction(e -> cerrarSesion());

        // Navegación desde Inicio
        this.vista.getBtnIrCatalogo().setOnAction(e -> {
            Libros("");
            if (!listalibros.obtenerTodos().isEmpty()) {
                this.vista.getTlibros().getSelectionModel().selectFirst();
            }
            cambiarPanel("CATALOGO");
        });
        this.vista.getBtnIrPrestamos().setOnAction(e -> {
            Prestamos();
            if (!listaprestamos.obtenerTodos().isEmpty()) {
                this.vista.getTprestamos().getSelectionModel().selectFirst();
            }
            cambiarPanel("PRESTAMOS");
        });
        this.vista.getBtnIrDevoluciones().setOnAction(e -> {
            Multas();
            if (!listamultas.obtenerTodos().isEmpty()) {
                this.vista.getTmultas().getSelectionModel().selectFirst();
            }
            cambiarPanel("DEVOLUCIONES");
        });
        this.vista.getBtnIrAccesos().setOnAction(e -> {
            Accesos();
            if (!listaaccesos.obtenerTodos().isEmpty()) {
                this.vista.getTaccesos().getSelectionModel().selectFirst();
            }
            cambiarPanel("ACCESOS");
        });
        this.vista.getBtnIrUsuarios().setOnAction(e -> {
            Usuarios();
            if (!listausuarios.obtenerTodos().isEmpty()) {
                this.vista.getTusuarios().getSelectionModel().selectFirst();
            }
            cambiarPanel("USUARIOS");
        });
        this.vista.getBtnIrCuentas().setOnAction(e -> {
            if (!this.rolSesion.equalsIgnoreCase("Jefatura")) {
                mostrarAlerta(AlertType.WARNING, "Acceso Restringido", "Solo Jefatura puede administrar cuentas de operadores.");
                return;
            }
            buscarCuentasEnTiempoReal();
            cambiarPanel("CUENTAS");
        });

        // Botones Volver a Inicio
        this.vista.getBtnVolverCatalogo().setOnAction(e -> cambiarPanel("INICIO"));
        this.vista.getBtnVolverPrestamos().setOnAction(e -> cambiarPanel("INICIO"));
        this.vista.getBtnVolverDevoluciones().setOnAction(e -> cambiarPanel("INICIO"));
        this.vista.getBtnVolverAccesos().setOnAction(e -> cambiarPanel("INICIO"));
        this.vista.getBtnVolverUsuarios().setOnAction(e -> cambiarPanel("INICIO"));
        this.vista.getBtnVolverCuentas().setOnAction(e -> cambiarPanel("INICIO"));

        // Eventos del Catálogo
        this.vista.getBtnBuscarLibro().setOnAction(e -> buscarLibrosCatalogo());
        this.vista.getBtnApartarSeleccionado().setOnAction(e -> enviarLibroAVentanilla());

        // Eventos de Préstamos y Prórrogas
        this.vista.getBtnValidarUsuario().setOnAction(e -> validarSemaforoUsuario());
        this.vista.getBtnRegistrarPrestamo().setOnAction(e -> registrarNuevoPrestamo());
        this.vista.getBtnAplicarProrroga().setOnAction(e -> aplicarProrrogaSeleccionada());
        this.vista.getBtnDeshacerPrestamo().setOnAction(e -> eliminarPrestamoSeleccionado());

        // Eventos de Devoluciones, Multas y Corte de Caja
        this.vista.getBtnProcesarDevolucion().setOnAction(e -> procesarDevolucionLibro());
        this.vista.getBtnCobrarMulta().setOnAction(e -> cambiarEstadoMultaSeleccionada("Pagada"));
        this.vista.getBtnCondonarMulta().setOnAction(e -> cambiarEstadoMultaSeleccionada("Condonada"));
        this.vista.getBtnCorteCaja().setOnAction(e -> generarCorteDeCaja());

        // Eventos de Sala y Cómputo
        this.vista.getBtnRegistrarAcceso().setOnAction(e -> registrarNuevoAcceso());
        this.vista.getBtnFinalizarAcceso().setOnAction(e -> finalizarAccesoSeleccionado());

        // Eventos de Padrón de Lectores y Reportes
        this.vista.getBtnEmitirConstancia().setOnAction(e -> emitirConstanciaNoAdeudo());
        this.vista.getBtnReporteEstadisticas().setOnAction(e -> generarReporteEstadisticas());

        // Cuentas de Operadores (CRUD)
        this.vista.getBtnNuevaCuenta().setOnAction(e -> limpiarCamposCuenta());
        this.vista.getBtnGuardarCuenta().setOnAction(e -> guardarCuentaCrud());
        this.vista.getBtnEliminarCuenta().setOnAction(e -> eliminarCuentaCrud());
    }

    private void cambiarPanel(String panel) {
        this.vista.getPaneLogin().setVisible(panel.equals("LOGIN"));
        this.vista.getPaneLogin().setManaged(panel.equals("LOGIN"));

        this.vista.getPaneInicio().setVisible(panel.equals("INICIO"));
        this.vista.getPaneInicio().setManaged(panel.equals("INICIO"));

        this.vista.getPaneCatalogo().setVisible(panel.equals("CATALOGO"));
        this.vista.getPaneCatalogo().setManaged(panel.equals("CATALOGO"));

        this.vista.getPanePrestamos().setVisible(panel.equals("PRESTAMOS"));
        this.vista.getPanePrestamos().setManaged(panel.equals("PRESTAMOS"));

        this.vista.getPaneDevoluciones().setVisible(panel.equals("DEVOLUCIONES"));
        this.vista.getPaneDevoluciones().setManaged(panel.equals("DEVOLUCIONES"));

        this.vista.getPaneAccesos().setVisible(panel.equals("ACCESOS"));
        this.vista.getPaneAccesos().setManaged(panel.equals("ACCESOS"));

        this.vista.getPaneUsuarios().setVisible(panel.equals("USUARIOS"));
        this.vista.getPaneUsuarios().setManaged(panel.equals("USUARIOS"));

        this.vista.getPaneCuentas().setVisible(panel.equals("CUENTAS"));
        this.vista.getPaneCuentas().setManaged(panel.equals("CUENTAS"));
    }

    // =========================================================================
    // INICIO DE SESIÓN POR ROLES
    // =========================================================================

    private void iniciarSesion() {
        String user = this.vista.getTxtUsuarioLogin().getText().trim();
        String pass = this.vista.getTxtPasswordLogin().getText().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            mostrarErrorLogin("Ingrese su usuario y contraseña.");
            return;
        }

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        ArrayList<String[]> datos = bd.consultar("Cuentas", "*", "Usuario = ? AND Password = '" + pass.replace("'", "") + "'", user);
        conexion.cerrarConexion();

        if (datos.isEmpty()) {
            mostrarErrorLogin("Usuario o contraseña incorrectos.");
            return;
        }

        this.usuarioSesion = datos.get(0)[0];
        this.nombreOperador = datos.get(0)[2];
        this.rolSesion = datos.get(0)[3];

        this.vista.getLblErrorLogin().setVisible(false);
        this.vista.getLblErrorLogin().setManaged(false);
        this.vista.getLblUsuarioSesion().setText("👤 " + rolSesion + ": " + nombreOperador);
        this.vista.getLblUsuarioSesion().setVisible(true);
        this.vista.getLblUsuarioSesion().setManaged(true);
        this.vista.getBtnCerrarSesion().setVisible(true);
        this.vista.getBtnCerrarSesion().setManaged(true);

        aplicarPermisosPorRol();
        cambiarPanel("INICIO");
    }

    private void mostrarErrorLogin(String msg) {
        this.vista.getLblErrorLogin().setText("❌ " + msg);
        this.vista.getLblErrorLogin().setVisible(true);
        this.vista.getLblErrorLogin().setManaged(true);
    }

    private void cerrarSesion() {
        this.usuarioSesion = "";
        this.nombreOperador = "";
        this.rolSesion = "";
        this.vista.getTxtUsuarioLogin().clear();
        this.vista.getTxtPasswordLogin().clear();
        this.vista.getLblUsuarioSesion().setVisible(false);
        this.vista.getLblUsuarioSesion().setManaged(false);
        this.vista.getBtnCerrarSesion().setVisible(false);
        this.vista.getBtnCerrarSesion().setManaged(false);
        cambiarPanel("LOGIN");
        this.vista.getTxtUsuarioLogin().requestFocus();
    }

    private void aplicarPermisosPorRol() {
        boolean esJefatura = this.rolSesion.equalsIgnoreCase("Jefatura");
        this.vista.getBtnCondonarMulta().setDisable(!esJefatura);
        this.vista.getBtnDeshacerPrestamo().setDisable(!esJefatura);
        this.vista.getCardCuentas().setVisible(esJefatura);
        this.vista.getCardCuentas().setManaged(esJefatura);
    }

    private void buscarLibrosCatalogo() {
        String filtro = this.vista.getTxtBuscarLibro().getText().trim().toLowerCase();
        Libros("");
        if (!filtro.isEmpty()) {
            ArrayList<Libro> filtrados = new ArrayList<>();
            for (Libro l : listalibros.obtenerTodos()) {
                if (l.getTitulo().toLowerCase().contains(filtro)
                        || l.getAutor().toLowerCase().contains(filtro)
                        || l.getClasificacionDewey().toLowerCase().contains(filtro)
                        || l.getPalabrasClave().toLowerCase().contains(filtro)
                        || l.getFolioTarjeta().toLowerCase().contains(filtro)
                        || l.getCodigoBarras().toLowerCase().contains(filtro)) {
                    filtrados.add(l);
                }
            }
            listalibros.obtenerTodos().clear();
            for (Libro l : filtrados) {
                listalibros.agregar(l);
            }
        }
        if (!listalibros.obtenerTodos().isEmpty()) {
            this.vista.getTlibros().getSelectionModel().selectFirst();
        }
        this.vista.getTlibros().refresh();
    }

    private void enviarLibroAVentanilla() {
        Libro sel = this.vista.getTlibros().getSelectionModel().getSelectedItem();
        if (sel != null) {
            this.vista.getTxtCodigoLibroPrestamo().setText(sel.getFolioTarjeta());
            Prestamos();
            cambiarPanel("PRESTAMOS");
        }
    }

    private Usuario buscarUsuarioPorMatricula(String matricula) {
        Usuarios();
        for (Usuario u : listausuarios.obtenerTodos()) {
            if (u.getMatricula().equalsIgnoreCase(matricula)) {
                return u;
            }
        }
        return null;
    }

    private Libro buscarLibroPorCodigoOTarjeta(String codigo) {
        Libros("");
        for (Libro l : listalibros.obtenerTodos()) {
            if (l.getFolioTarjeta().equalsIgnoreCase(codigo) || l.getCodigoBarras().equalsIgnoreCase(codigo)) {
                return l;
            }
        }
        return null;
    }

    private void validarSemaforoUsuario() {
        String mat = this.vista.getTxtMatriculaPrestamo().getText().trim();
        Usuario u = buscarUsuarioPorMatricula(mat);
        if (u == null) {
            this.vista.getLblSemaforoUsuario().setText("SEMÁFORO ROJO: Matrícula no encontrada en la Base de Datos.");
            mostrarAlerta(AlertType.WARNING, "Lector no registrado", "No se encontró ningún alumno o docente con matrícula: " + mat);
            return;
        }
        this.vista.getLblSemaforoUsuario().setText(
                "Lector: " + u.getNombre() + " (" + u.getTipo() + ")  |  Libros: "
                + u.getPrestamosActivos() + "/" + u.getLimiteLibros()
                + "  |  Adeudo: $" + u.getAdeudo()
                + "  |  Semáforo: " + u.getSemaforo()
        );
    }

    private LocalDate calcularFechaVencimientoHabiles(LocalDate inicio, int diasHabiles) {
        LocalDate fecha = inicio;
        int cont = 0;
        while (cont < diasHabiles) {
            fecha = fecha.plusDays(1);
            DayOfWeek dia = fecha.getDayOfWeek();
            if (dia != DayOfWeek.SATURDAY && dia != DayOfWeek.SUNDAY) {
                cont++;
            }
        }
        return fecha;
    }

    private void registrarNuevoPrestamo() {
        String mat = this.vista.getTxtMatriculaPrestamo().getText().trim();
        String cod = this.vista.getTxtCodigoLibroPrestamo().getText().trim();

        if (mat.isEmpty() || cod.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos requeridos", "Ingrese la Matrícula del lector y el Folio de Tarjeta Dewey o Código del libro.");
            return;
        }

        Usuario u = buscarUsuarioPorMatricula(mat);
        if (u == null) {
            mostrarAlerta(AlertType.WARNING, "Lector no encontrado", "La matrícula ingresada no existe en la base de datos.");
            return;
        }

        double adeudo = 0.0;
        int activos = 0;
        int limite = 3;
        try {
            adeudo = Double.parseDouble(u.getAdeudo());
            activos = Integer.parseInt(u.getPrestamosActivos());
            limite = Integer.parseInt(u.getLimiteLibros());
        } catch (Exception e) {
        }

        if (adeudo > 0) {
            mostrarAlerta(AlertType.WARNING, "Bloqueo por Multa (RN-04)",
                    "El usuario " + u.getNombre() + " tiene un adeudo pendiente de $" + u.getAdeudo() + ". Debe liquidar en caja.");
            return;
        }

        if (activos >= limite) {
            mostrarAlerta(AlertType.WARNING, "Límite Alcanzado (RN-01)",
                    "El lector ya alcanzó su límite máximo de " + limite + " libros prestados.");
            return;
        }

        Libro lib = buscarLibroPorCodigoOTarjeta(cod);
        if (lib == null) {
            mostrarAlerta(AlertType.WARNING, "Libro no encontrado", "No existe ningún ejemplar con tarjeta o código: " + cod);
            return;
        }

        if (lib.getEstado().equalsIgnoreCase("Solo Sala")) {
            mostrarAlerta(AlertType.WARNING, "Restricción de Consulta Interna (RN-03)",
                    "El ejemplar '" + lib.getTitulo() + "' es de Reserva / Solo Sala y no puede salir a domicilio.");
            return;
        }

        if (!lib.getEstado().equalsIgnoreCase("Disponible")) {
            mostrarAlerta(AlertType.WARNING, "Ejemplar no disponible",
                    "El ejemplar seleccionado se encuentra actualmente: " + lib.getEstado() + " (" + lib.getLectorActual() + ").");
            return;
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate hoy = LocalDate.now();
        LocalDate limiteFecha = calcularFechaVencimientoHabiles(hoy, 2);

        String idPrestamo = "PR-" + (System.currentTimeMillis() % 100000);
        String fSalida = hoy.format(fmt);
        String fLimite = limiteFecha.format(fmt);

        int nuevosActivos = activos + 1;
        String nuevoSemaforo = (nuevosActivos >= limite) ? "AMARILLO (Límite)" : "VERDE (Apto)";

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        bd.insertar("Prestamos",
                "IdPrestamo, Matricula, NombreUsuario, FolioTarjeta, TituloLibro, FechaPrestamo, FechaLimite, Prorrogas, Estado",
                new String[] { idPrestamo, u.getMatricula(), u.getNombre(), lib.getFolioTarjeta(), lib.getTitulo(), fSalida, fLimite, "0", "Activo" });

        bd.modificar("Libros", "Estado", "Prestado", "FolioTarjeta = '" + lib.getFolioTarjeta() + "'");
        bd.modificar("Libros", "LectorActual", u.getMatricula() + " - " + u.getNombre(), "FolioTarjeta = '" + lib.getFolioTarjeta() + "'");

        bd.modificar("Usuarios", "PrestamosActivos", String.valueOf(nuevosActivos), "Matricula = '" + u.getMatricula() + "'");
        bd.modificar("Usuarios", "Semaforo", nuevoSemaforo, "Matricula = '" + u.getMatricula() + "'");

        conexion.cerrarConexion();

        Libros("");
        Usuarios();
        Prestamos();
        validarSemaforoUsuario();

        for (Prestamo p : listaprestamos.obtenerTodos()) {
            if (p.getIdPrestamo().equals(idPrestamo)) {
                this.vista.getTprestamos().getSelectionModel().select(p);
                break;
            }
        }

        mostrarAlerta(AlertType.INFORMATION, "Apartado / Préstamo Registrado",
                "Préstamo " + idPrestamo + " guardado en SQL.\nFecha límite de entrega (2 días hábiles): " + fLimite);
    }

    private void aplicarProrrogaSeleccionada() {
        Prestamo sel = this.vista.getTprestamos().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione un préstamo", "Seleccione un préstamo activo en la tabla para otorgar prórroga.");
            return;
        }

        if (!sel.getEstado().equalsIgnoreCase("Activo")) {
            mostrarAlerta(AlertType.WARNING, "Préstamo no activo", "Solo se pueden prorrogar préstamos con estado Activo.");
            return;
        }

        int numProrrogas = 0;
        try {
            numProrrogas = Integer.parseInt(sel.getProrrogas());
        } catch (Exception e) {
        }

        if (numProrrogas >= 2) {
            mostrarAlerta(AlertType.WARNING, "Límite de Prórrogas (RN-06)",
                    "Este préstamo ya utilizó el máximo permitido de 2 prórrogas. Debe devolver el libro físicamente.");
            return;
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaActualLim;
        try {
            fechaActualLim = LocalDate.parse(sel.getFechaLimite(), fmt);
        } catch (Exception e) {
            fechaActualLim = LocalDate.now();
        }

        LocalDate nuevaFechaLim = calcularFechaVencimientoHabiles(fechaActualLim, 2);
        String nuevaFechaStr = nuevaFechaLim.format(fmt);
        String nuevasProrrogas = String.valueOf(numProrrogas + 1);

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.modificar("Prestamos", "FechaLimite", nuevaFechaStr, "IdPrestamo = '" + sel.getIdPrestamo() + "'");
        bd.modificar("Prestamos", "Prorrogas", nuevasProrrogas, "IdPrestamo = '" + sel.getIdPrestamo() + "'");
        conexion.cerrarConexion();

        Prestamos();
        if (!listaprestamos.obtenerTodos().isEmpty()) {
            this.vista.getTprestamos().getSelectionModel().selectFirst();
        }

        mostrarAlerta(AlertType.INFORMATION, "Prórroga Autorizada",
                "Se otorgaron 2 días hábiles adicionales.\nNueva fecha límite: " + nuevaFechaStr + " (Prórroga " + nuevasProrrogas + "/2).");
    }

    private void eliminarPrestamoSeleccionado() {
        Prestamo sel = this.vista.getTprestamos().getSelectionModel().getSelectedItem();
        if (sel != null) {
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());

            if (sel.getEstado().equalsIgnoreCase("Activo")) {
                bd.modificar("Libros", "Estado", "Disponible", "FolioTarjeta = '" + sel.getFolioTarjeta() + "'");
                bd.modificar("Libros", "LectorActual", "Disponible en Estantería", "FolioTarjeta = '" + sel.getFolioTarjeta() + "'");

                Usuario u = buscarUsuarioPorMatricula(sel.getMatricula());
                if (u != null) {
                    int act = Math.max(0, Integer.parseInt(u.getPrestamosActivos()) - 1);
                    String sem = Double.parseDouble(u.getAdeudo()) > 0 ? "ROJO (Moroso)" : "VERDE (Apto)";
                    bd.modificar("Usuarios", "PrestamosActivos", String.valueOf(act), "Matricula = '" + u.getMatricula() + "'");
                    bd.modificar("Usuarios", "Semaforo", sem, "Matricula = '" + u.getMatricula() + "'");
                }
            }

            bd.eliminar("Prestamos", "IdPrestamo", sel.getIdPrestamo());
            conexion.cerrarConexion();

            Libros("");
            Usuarios();
            Prestamos();
            if (!listaprestamos.obtenerTodos().isEmpty()) {
                this.vista.getTprestamos().getSelectionModel().selectFirst();
            } else {
                this.vista.getTxtTicketPrestamo().clear();
            }
        }
    }

    private void procesarDevolucionLibro() {
        String tarjeta = this.vista.getTxtTarjetaDevolucion().getText().trim();
        String diasStr = this.vista.getTxtDiasRetraso().getText().trim();

        if (tarjeta.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos requeridos", "Ingrese el Folio de Tarjeta Dewey del libro a devolver (ej. TARJ-0001).");
            return;
        }

        int diasRetraso = 0;
        try {
            diasRetraso = Integer.parseInt(diasStr);
        } catch (Exception e) {
            diasRetraso = 0;
        }

        Prestamos();
        Prestamo prestamoActivo = null;
        for (Prestamo p : listaprestamos.obtenerTodos()) {
            if (p.getFolioTarjeta().equalsIgnoreCase(tarjeta) && p.getEstado().equalsIgnoreCase("Activo")) {
                prestamoActivo = p;
                break;
            }
        }

        if (prestamoActivo == null) {
            mostrarAlerta(AlertType.WARNING, "Préstamo no encontrado", "No hay ningún préstamo Activo para la tarjeta: " + tarjeta);
            return;
        }

        String nuevoEstadoPrestamo = (diasRetraso > 0) ? "Devuelto con Retraso" : "Devuelto a Tiempo";

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        bd.modificar("Prestamos", "Estado", nuevoEstadoPrestamo, "IdPrestamo = '" + prestamoActivo.getIdPrestamo() + "'");
        bd.modificar("Libros", "Estado", "Disponible", "FolioTarjeta = '" + prestamoActivo.getFolioTarjeta() + "'");
        bd.modificar("Libros", "LectorActual", "Disponible en Estantería", "FolioTarjeta = '" + prestamoActivo.getFolioTarjeta() + "'");

        Usuario u = buscarUsuarioPorMatricula(prestamoActivo.getMatricula());
        if (u != null) {
            int activos = Math.max(0, Integer.parseInt(u.getPrestamosActivos()) - 1);
            double adeudoActual = Double.parseDouble(u.getAdeudo());

            if (diasRetraso > 0) {
                double montoMulta = diasRetraso * 20.0;
                adeudoActual += montoMulta;
                String idMulta = "MUL-" + (System.currentTimeMillis() % 100000);
                String fechaHoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                String motivo = "Retraso de " + diasRetraso + " día(s) hábil(es) en " + prestamoActivo.getTituloLibro() + " ($20/día)";

                bd.insertar("Multas",
                        "IdMulta, IdPrestamo, Matricula, NombreUsuario, Monto, Fecha, Motivo, Estado",
                        new String[] { idMulta, prestamoActivo.getIdPrestamo(), u.getMatricula(), u.getNombre(),
                                String.format("%.2f", montoMulta), fechaHoy, motivo, "Pendiente" });
            }

            String semaforo = (adeudoActual > 0) ? "ROJO (Moroso)" : "VERDE (Apto)";
            bd.modificar("Usuarios", "PrestamosActivos", String.valueOf(activos), "Matricula = '" + u.getMatricula() + "'");
            bd.modificar("Usuarios", "Adeudo", String.format("%.2f", adeudoActual), "Matricula = '" + u.getMatricula() + "'");
            bd.modificar("Usuarios", "Semaforo", semaforo, "Matricula = '" + u.getMatricula() + "'");
        }

        conexion.cerrarConexion();

        Libros("");
        Usuarios();
        Prestamos();
        Multas();
        if (!listamultas.obtenerTodos().isEmpty()) {
            this.vista.getTmultas().getSelectionModel().selectFirst();
        }

        this.vista.getTxtTarjetaDevolucion().clear();
        this.vista.getTxtDiasRetraso().setText("0");

        if (diasRetraso > 0) {
            mostrarAlerta(AlertType.WARNING, "Devolución con Multa ($20/día)",
                    "Se registró la devolución con " + diasRetraso + " día(s) hábil(es) de retraso.\nMulta generada: $" + (diasRetraso * 20.0));
        } else {
            mostrarAlerta(AlertType.INFORMATION, "Devolución Exitosa",
                    "Ejemplar " + tarjeta + " devuelto a tiempo y disponible en estantería.");
        }
    }

    private void cambiarEstadoMultaSeleccionada(String nuevoEstado) {
        Multa sel = this.vista.getTmultas().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione una multa", "Seleccione una multa de la tabla.");
            return;
        }

        if (!sel.getEstado().equalsIgnoreCase("Pendiente")) {
            mostrarAlerta(AlertType.INFORMATION, "Multa ya procesada", "La multa seleccionada ya tiene estado: " + sel.getEstado());
            return;
        }

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        bd.modificar("Multas", "Estado", nuevoEstado, "IdMulta = '" + sel.getIdMulta() + "'");

        Usuario u = buscarUsuarioPorMatricula(sel.getMatricula());
        if (u != null) {
            double adeudo = Double.parseDouble(u.getAdeudo()) - Double.parseDouble(sel.getMonto());
            if (adeudo < 0) {
                adeudo = 0.0;
            }
            int activos = Integer.parseInt(u.getPrestamosActivos());
            int limite = Integer.parseInt(u.getLimiteLibros());
            String semaforo = (adeudo > 0) ? "ROJO (Moroso)" : (activos >= limite ? "AMARILLO (Límite)" : "VERDE (Apto)");

            bd.modificar("Usuarios", "Adeudo", String.format("%.2f", adeudo), "Matricula = '" + u.getMatricula() + "'");
            bd.modificar("Usuarios", "Semaforo", semaforo, "Matricula = '" + u.getMatricula() + "'");
        }

        conexion.cerrarConexion();

        Usuarios();
        Multas();
        if (!listamultas.obtenerTodos().isEmpty()) {
            this.vista.getTmultas().getSelectionModel().selectFirst();
        }

        mostrarAlerta(AlertType.INFORMATION, "Multa " + nuevoEstado,
                "La multa " + sel.getIdMulta() + " por $" + sel.getMonto() + " fue marcada como " + nuevoEstado + " en SQL.");
    }

    private void generarCorteDeCaja() {
        Multas();
        double totalCobrado = 0.0;
        double totalPendiente = 0.0;
        int cantPagadas = 0;

        StringBuilder sb = new StringBuilder();
        sb.append("==================================================================\n");
        sb.append("     FACULTAD DE INGENIERÍA (FIT · UAT) — CORTE DE CAJA SQL       \n");
        sb.append("==================================================================\n");
        for (Multa m : listamultas.obtenerTodos()) {
            double monto = 0.0;
            try {
                monto = Double.parseDouble(m.getMonto());
            } catch (Exception e) {
            }
            if (m.getEstado().equalsIgnoreCase("Pagada")) {
                totalCobrado += monto;
                cantPagadas++;
                sb.append(" [PAGADA]    ").append(m.getIdMulta()).append(" | ").append(m.getNombreUsuario())
                  .append(" | $").append(m.getMonto()).append("\n");
            } else if (m.getEstado().equalsIgnoreCase("Pendiente")) {
                totalPendiente += monto;
                sb.append(" [PENDIENTE] ").append(m.getIdMulta()).append(" | ").append(m.getNombreUsuario())
                  .append(" | $").append(m.getMonto()).append("\n");
            }
        }
        sb.append("------------------------------------------------------------------\n");
        sb.append("Multas Cobradas en Turno : ").append(cantPagadas).append("\n");
        sb.append("Total Efectivo en Caja   : $").append(String.format("%.2f", totalCobrado)).append("\n");
        sb.append("Total Cartera Pendiente  : $").append(String.format("%.2f", totalPendiente)).append("\n");
        sb.append("==================================================================");

        this.vista.getTxtDetalleMultaCorte().setText(sb.toString());
    }

    private void registrarNuevoAcceso() {
        String mat = this.vista.getTxtMatriculaAcceso().getText().trim();
        if (mat.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Matrícula requerida", "Ingrese la matrícula del alumno o docente para registrar su entrada.");
            return;
        }

        Usuario u = buscarUsuarioPorMatricula(mat);
        if (u == null) {
            mostrarAlerta(AlertType.WARNING, "Usuario no encontrado", "No existe la matrícula: " + mat);
            return;
        }

        String servicio = this.vista.getCtipoServicio().getSelectionModel().getSelectedItem();
        String pc = this.vista.getCcomputadora().getSelectionModel().getSelectedItem();
        String horas = this.vista.getTxtHorasPc().getText().trim();
        if (horas.isEmpty()) {
            horas = "1";
        }
        if (servicio.equals("Consulta en Sala")) {
            pc = "N/A (Sala)";
            horas = "0";
        }

        String idAcceso = "ACC-" + (System.currentTimeMillis() % 100000);
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.insertar("Accesos",
                "IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado",
                new String[] { idAcceso, u.getMatricula(), u.getNombre(), u.getCarrera(), servicio, pc, horas, fechaHora, "En Sesión" });
        conexion.cerrarConexion();

        Accesos();
        if (!listaaccesos.obtenerTodos().isEmpty()) {
            this.vista.getTaccesos().getSelectionModel().selectFirst();
        }
        this.vista.getTxtMatriculaAcceso().clear();

        mostrarAlerta(AlertType.INFORMATION, "Acceso Registrado",
                "Entrada registrada en SQL para " + u.getNombre() + " (" + servicio + ").");
    }

    private void finalizarAccesoSeleccionado() {
        RegistroAcceso sel = this.vista.getTaccesos().getSelectionModel().getSelectedItem();
        if (sel != null) {
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());
            bd.modificar("Accesos", "Estado", "Finalizada", "IdAcceso = '" + sel.getIdAcceso() + "'");
            conexion.cerrarConexion();

            Accesos();
            if (!listaaccesos.obtenerTodos().isEmpty()) {
                this.vista.getTaccesos().getSelectionModel().selectFirst();
            }
        }
    }

    private void emitirConstanciaNoAdeudo() {
        Usuario sel = this.vista.getTusuarios().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione un lector", "Seleccione un alumno o docente en la tabla.");
            return;
        }

        double adeudo = 0.0;
        int prestados = 0;
        try {
            adeudo = Double.parseDouble(sel.getAdeudo());
            prestados = Integer.parseInt(sel.getPrestamosActivos());
        } catch (Exception e) {
        }

        if (adeudo > 0 || prestados > 0) {
            String msg = "CONSTANCIA DENEGADA (RN-10):\nEl lector " + sel.getNombre() + " (" + sel.getMatricula() + ") presenta:\n"
                    + "- Libros actualmente en préstamo: " + prestados + "\n"
                    + "- Adeudo pendiente en multas: $" + sel.getAdeudo() + "\n"
                    + "Debe devolver todo el material y liquidar sanciones para obtener su Constancia de No Adeudo.";
            this.vista.getTxtReporteUsuario().setText(msg);
            mostrarAlerta(AlertType.WARNING, "Constancia Denegada", msg);
            return;
        }

        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String constancia = "=======================================================================\n"
                + "           UNIVERSIDAD AUTÓNOMA DE TAMAULIPAS (UAT)                    \n"
                + "                  FACULTAD DE INGENIERÍA (FIT)                         \n"
                + "         CONSTANCIA OFICIAL DE NO ADEUDO BIBLIOGRÁFICO                 \n"
                + "=======================================================================\n"
                + "A QUIEN CORRESPONDA:\n\n"
                + "La Jefatura de Biblioteca de la Facultad de Ingeniería hace constar que:\n"
                + "  NOMBRE    : " + sel.getNombre().toUpperCase() + "\n"
                + "  MATRÍCULA : " + sel.getMatricula() + "   |   TIPO: " + sel.getTipo() + "\n"
                + "  CARRERA   : " + sel.getCarrera() + "\n\n"
                + "NO REGISTRA ADEUDOS DE MATERIAL BIBLIOGRÁFICO NI MULTAS PENDIENTES.\n"
                + "Se expide para trámites de Titulación en Tampico, Tam., a " + fecha + ".\n"
                + "=======================================================================";

        this.vista.getTxtReporteUsuario().setText(constancia);
    }

    private void generarReporteEstadisticas() {
        Libros("");
        Usuarios();
        Prestamos();

        int disponibles = 0;
        int prestados = 0;
        int soloSala = 0;
        for (Libro l : listalibros.obtenerTodos()) {
            if (l.getEstado().equalsIgnoreCase("Disponible")) {
                disponibles++;
            } else if (l.getEstado().equalsIgnoreCase("Prestado")) {
                prestados++;
            } else {
                soloSala++;
            }
        }

        int civil = 0;
        int industrial = 0;
        int negocios = 0;
        for (Prestamo p : listaprestamos.obtenerTodos()) {
            Usuario u = buscarUsuarioPorMatricula(p.getMatricula());
            if (u != null) {
                if (u.getCarrera().contains("Civil")) {
                    civil++;
                } else if (u.getCarrera().contains("Industrial")) {
                    industrial++;
                } else if (u.getCarrera().contains("Negocios")) {
                    negocios++;
                }
            }
        }

        int morosos = 0;
        for (Usuario u : listausuarios.obtenerTodos()) {
            try {
                if (Double.parseDouble(u.getAdeudo()) > 0) {
                    morosos++;
                }
            } catch (Exception e) {
            }
        }

        String reporte = "=======================================================================\n"
                + "    REPORTE DE INDICADORES Y ESTADÍSTICAS DE BIBLIOTECA FIT (CACEI)    \n"
                + "=======================================================================\n"
                + "1. INVENTARIO DEL ACERVO:\n"
                + "   - Total de Ejemplares Catalogados : " + listalibros.cantidad() + "\n"
                + "   - Ejemplares Disponibles          : " + disponibles + "\n"
                + "   - Ejemplares Prestados            : " + prestados + "\n"
                + "   - Ejemplares Reserva / Solo Sala  : " + soloSala + "\n\n"
                + "2. DEMANDA DE PRÉSTAMOS POR CARRERA:\n"
                + "   - Ingeniería Civil                : " + civil + " préstamo(s)\n"
                + "   - Ingeniería Industrial           : " + industrial + " préstamo(s)\n"
                + "   - Lic. en Negocios y Tecnologías  : " + negocios + " préstamo(s)\n\n"
                + "3. PADRÓN DE LECTORES:\n"
                + "   - Total Lectores Registrados      : " + listausuarios.cantidad() + "\n"
                + "   - Lectores con Adeudo (Morosos)   : " + morosos + "\n"
                + "=======================================================================";

        this.vista.getTxtReporteUsuario().setText(reporte);
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public static void Libros(String condicion) {
        listalibros.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Libros", "*", condicion);

        try {
            for (String[] d : datos) {
                Libro nodo = new Libro(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8], d[9], d[10]);
                listalibros.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    public static void Usuarios() {
        listausuarios.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Usuarios", "*", "");

        try {
            for (String[] d : datos) {
                Usuario nodo = new Usuario(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8]);
                listausuarios.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    public static void Prestamos() {
        listaprestamos.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Prestamos", "*", "");

        try {
            for (String[] d : datos) {
                Prestamo nodo = new Prestamo(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8]);
                listaprestamos.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    public static void Multas() {
        listamultas.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Multas", "*", "");

        try {
            for (String[] d : datos) {
                Multa nodo = new Multa(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7]);
                listamultas.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    public static void Accesos() {
        listaaccesos.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Accesos", "*", "");

        try {
            for (String[] d : datos) {
                RegistroAcceso nodo = new RegistroAcceso(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8]);
                listaaccesos.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    // =========================================================================
    // GESTIÓN DE CUENTAS DE OPERADORES (SOLO JEFATURA)
    // =========================================================================

    private void buscarCuentasEnTiempoReal() {
        Cuentas();
        String filtro = this.vista.getTxtBuscarCuenta().getText().trim().toLowerCase();
        if (!filtro.isEmpty()) {
            ArrayList<Cuenta> filtradas = new ArrayList<>();
            for (Cuenta c : listacuentas.obtenerTodos()) {
                if (c.getUsuario().toLowerCase().contains(filtro)
                        || c.getNombre().toLowerCase().contains(filtro)
                        || c.getRol().toLowerCase().contains(filtro)) {
                    filtradas.add(c);
                }
            }
            listacuentas.obtenerTodos().clear();
            for (Cuenta c : filtradas) {
                listacuentas.agregar(c);
            }
        }
        if (!listacuentas.obtenerTodos().isEmpty()) {
            this.vista.getTcuentas().getSelectionModel().selectFirst();
        }
        this.vista.getTcuentas().refresh();
    }

    private void limpiarCamposCuenta() {
        this.vista.getTxtCrudCuentaUser().clear();
        this.vista.getTxtCrudCuentaPass().clear();
        this.vista.getTxtCrudCuentaNombre().clear();
        this.vista.getCcrudCuentaRol().getSelectionModel().selectFirst();
        this.vista.getTxtCrudCuentaUser().requestFocus();
    }

    private void guardarCuentaCrud() {
        String user = this.vista.getTxtCrudCuentaUser().getText().trim();
        String pass = this.vista.getTxtCrudCuentaPass().getText().trim();
        String nombre = this.vista.getTxtCrudCuentaNombre().getText().trim();
        String rol = this.vista.getCcrudCuentaRol().getSelectionModel().getSelectedItem();

        if (user.isEmpty() || pass.isEmpty() || nombre.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos requeridos", "Ingrese Usuario, Contraseña y Nombre Completo.");
            return;
        }

        Cuentas();
        Cuenta existente = null;
        for (Cuenta c : listacuentas.obtenerTodos()) {
            if (c.getUsuario().equalsIgnoreCase(user)) {
                existente = c;
                break;
            }
        }

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        if (existente == null) {
            bd.insertar("Cuentas", "Usuario, Password, Nombre, Rol",
                    new String[] { user, pass, nombre, rol });
            mostrarAlerta(AlertType.INFORMATION, "Cuenta Creada", "La cuenta '" + user + "' con rol " + rol + " se guardó en SQL.");
        } else {
            bd.modificar("Cuentas", "Password", pass, "Usuario = '" + existente.getUsuario() + "'");
            bd.modificar("Cuentas", "Nombre", nombre, "Usuario = '" + existente.getUsuario() + "'");
            bd.modificar("Cuentas", "Rol", rol, "Usuario = '" + existente.getUsuario() + "'");
            mostrarAlerta(AlertType.INFORMATION, "Cuenta Actualizada", "Se actualizaron los datos de la cuenta '" + existente.getUsuario() + "'.");
        }
        conexion.cerrarConexion();
        buscarCuentasEnTiempoReal();
    }

    private void eliminarCuentaCrud() {
        Cuenta sel = this.vista.getTcuentas().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione una cuenta", "Seleccione una cuenta de la tabla para eliminar.");
            return;
        }
        if (sel.getUsuario().equalsIgnoreCase(this.usuarioSesion)) {
            mostrarAlerta(AlertType.WARNING, "Operación No Permitida", "No puede eliminar la cuenta con la que tiene la sesión activa.");
            return;
        }

        Alert conf = new Alert(AlertType.CONFIRMATION);
        conf.setTitle("Eliminar Cuenta");
        conf.setHeaderText(null);
        conf.setContentText("¿Seguro que desea eliminar la cuenta '" + sel.getUsuario() + "' (" + sel.getNombre() + ")?");
        Optional<ButtonType> res = conf.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());
            bd.eliminar("Cuentas", "Usuario", sel.getUsuario());
            conexion.cerrarConexion();
            limpiarCamposCuenta();
            buscarCuentasEnTiempoReal();
        }
    }

    public static void Cuentas() {
        listacuentas.obtenerTodos().clear();

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        ArrayList<String[]> datos = bd.consultar("Cuentas", "*", "");

        try {
            for (String[] d : datos) {
                Cuenta nodo = new Cuenta(d[0], d[1], d[2], d[3]);
                listacuentas.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }
}
