package Principal.SistemaBibliotecaFIT.Controlador;

import java.io.File;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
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
import javafx.print.PrinterJob;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.FileChooser;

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
    private Usuario usuarioActivoVentanilla = null;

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

        // 1. Carga de opciones en ComboBox
        this.vista.getCcarreraFiltro().getItems().addAll(
                "Todas las Carreras",
                "Ingeniería Civil",
                "Ingeniería Industrial",
                "Lic. en Negocios y Tecnologías",
                "Ciencias Básicas / Tronco Común"
        );
        this.vista.getCcrudCarrera().getItems().addAll(
                "Ingeniería Civil",
                "Ingeniería Industrial",
                "Lic. en Negocios y Tecnologías",
                "Ciencias Básicas / Tronco Común"
        );
        this.vista.getCcrudCarreraUsuario().getItems().addAll(
                "General",
                "Ingeniería Civil",
                "Ingeniería Industrial",
                "Lic. en Negocios y Tecnologías",
                "Ciencias Básicas / Tronco Común"
        );
        this.vista.getCcrudTipoUsuario().getItems().addAll("Alumno", "Docente");
        this.vista.getCcrudCuentaRol().getItems().addAll("Auxiliar", "Jefatura");

        this.vista.getCordenarLibros().getItems().addAll("Por Tarjeta", "Por Título", "Por Dewey", "Por Carrera");
        this.vista.getCordenarPrestamos().getItems().addAll("Por Folio", "Por Alumno", "Por Matrícula");
        this.vista.getCordenarUsuarios().getItems().addAll("Por Matrícula", "Por Nombre", "Por Carrera");
        this.vista.getCordenarCuentas().getItems().addAll("Por Usuario", "Por Nombre", "Por Rol");

        this.vista.getCtipoServicio().getItems().addAll("Consulta en Sala", "Uso de Computadora");
        this.vista.getCcomputadora().getItems().addAll(
                "N/A (Sala)", "PC-01", "PC-02", "PC-03", "PC-04", "PC-05",
                "PC-06", "PC-07", "PC-08", "PC-09", "PC-10"
        );
        this.vista.getCcarreraAcceso().getItems().addAll(
                "General",
                "Ingeniería Civil",
                "Ingeniería Industrial",
                "Lic. en Negocios y Tecnologías",
                "Ciencias Básicas / Tronco Común"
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
        this.vista.getColSalidaAcceso().setCellValueFactory(new PropertyValueFactory<>("fechaHoraSalida"));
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

        // 4. Configuración de Listeners
        configurarListeners();

        // 5. Eventos de Botones y Lector de Código de Barras
        configurarEventosBotones();

        // 6. Selección inicial automática
        this.vista.getCcarreraFiltro().getSelectionModel().selectFirst();
        this.vista.getCcrudCarrera().getSelectionModel().selectFirst();
        this.vista.getCcrudCarreraUsuario().getSelectionModel().selectFirst();
        this.vista.getCcrudTipoUsuario().getSelectionModel().selectFirst();
        this.vista.getCordenarLibros().getSelectionModel().selectFirst();
        this.vista.getCordenarPrestamos().getSelectionModel().selectFirst();
        this.vista.getCordenarUsuarios().getSelectionModel().selectFirst();
        this.vista.getCordenarCuentas().getSelectionModel().selectFirst();
        this.vista.getCcrudCuentaRol().getSelectionModel().selectFirst();
        this.vista.getCtipoServicio().getSelectionModel().selectFirst();
        this.vista.getCcomputadora().getSelectionModel().selectFirst();
        this.vista.getCcarreraAcceso().getSelectionModel().selectFirst();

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

    private void configurarListeners() {
        // Listener Tabla Libros (llena ficha técnica y campos CRUD)
        this.vista.getTlibros().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getTxtDetalleLibro().setText(
                        "FOLIO TARJETA DEWEY: " + newValue.getFolioTarjeta()
                        + "   |   CÓDIGO: " + newValue.getCodigoBarras()
                        + "   |   ISBN: " + newValue.getIsbn()
                        + "   |   DEWEY: " + newValue.getClasificacionDewey() + "\n"
                        + "TÍTULO: " + newValue.getTitulo() + "   —   AUTOR: " + newValue.getAutor()
                        + "   |   ESTADO: " + newValue.getEstado() + " (" + newValue.getLectorActual() + ")"
                );
                this.vista.getTxtCrudFolio().setText(newValue.getFolioTarjeta());
                this.vista.getTxtCrudCodigo().setText(newValue.getCodigoBarras());
                this.vista.getTxtCrudIsbn().setText(newValue.getIsbn());
                this.vista.getTxtCrudTitulo().setText(newValue.getTitulo());
                this.vista.getTxtCrudAutor().setText(newValue.getAutor());
                this.vista.getCcrudCarrera().getSelectionModel().select(newValue.getCarrera());
                this.vista.getTxtCrudDewey().setText(newValue.getClasificacionDewey());
                this.vista.getTxtCrudEstante().setText(newValue.getUbicacionEstante());
                this.vista.getTxtCrudPalabras().setText(newValue.getPalabrasClave());
            }
        });

        // Listener ComboBox Filtro Carrera + Búsqueda en tiempo real (Catálogo)
        this.vista.getCcarreraFiltro().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                buscarLibrosCatalogo();
            }
        });
        this.vista.getTxtBuscarLibro().textProperty().addListener((observable, oldValue, newValue) -> {
            buscarLibrosCatalogo();
        });

        // Listener Ordenar Libros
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

        // Listener Tabla Préstamos + Búsqueda en tiempo real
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
        this.vista.getTxtBuscarPrestamo().textProperty().addListener((observable, oldValue, newValue) -> {
            buscarPrestamosEnTiempoReal();
        });

        // Listener Ordenar Préstamos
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

        // Listener Devolución automática al escribir o escanear tarjeta
        this.vista.getTxtTarjetaDevolucion().textProperty().addListener((observable, oldValue, newValue) -> {
            calcularRetrasoAutomatico(newValue);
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

        // Listener Tipo de Servicio en Sala / Cómputo + Tabla Accesos
        this.vista.getTaccesos().getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.vista.getCcarreraAcceso().setValue(newValue.getCarrera());
                this.vista.getCcarreraAcceso().getEditor().setText(newValue.getCarrera());
            }
        });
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

        // Listener Tabla Usuarios (llena resumen y campos CRUD) + Búsqueda en tiempo real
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
                this.vista.getTxtCrudMatricula().setText(newValue.getMatricula());
                this.vista.getTxtCrudNombre().setText(newValue.getNombre());
                this.vista.getCcrudTipoUsuario().getSelectionModel().select(newValue.getTipo());
                this.vista.getCcrudCarreraUsuario().getSelectionModel().select(newValue.getCarrera());
                this.vista.getTxtCrudCorreo().setText(newValue.getCorreo());
            }
        });
        this.vista.getTxtBuscarUsuario().textProperty().addListener((observable, oldValue, newValue) -> {
            buscarUsuariosEnTiempoReal();
        });

        // Listener Ordenar Usuarios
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
    }

    private void configurarEventosBotones() {
        // Login y cierre de sesión
        this.vista.getBtnIniciarSesion().setOnAction(e -> iniciarSesion());
        this.vista.getTxtPasswordLogin().setOnAction(e -> iniciarSesion());
        this.vista.getBtnCerrarSesion().setOnAction(e -> cerrarSesion());

        // Paso 1: Acceso Rápido por Matrícula en Pantalla Principal
        this.vista.getBtnDarAccesoInicio().setOnAction(e -> registrarAccesoRapidoInicio());
        this.vista.getTxtMatriculaInicio().setOnAction(e -> registrarAccesoRapidoInicio());
        this.vista.getBtnRegistrarSalidaInicio().setOnAction(e -> registrarSalidaRapidaInicio());
        this.vista.getBtnLimpiarAlumnoInicio().setOnAction(e -> limpiarAlumnoActivoInicio());

        // Navegación desde Inicio (precargando datos del estudiante activo para agilizar trámites)
        this.vista.getBtnIrCatalogo().setOnAction(e -> {
            buscarLibrosCatalogo();
            cambiarPanel("CATALOGO");
        });
        this.vista.getBtnIrPrestamos().setOnAction(e -> {
            buscarPrestamosEnTiempoReal();
            cambiarPanel("PRESTAMOS");
            if (this.usuarioActivoVentanilla != null) {
                this.vista.getTxtMatriculaPrestamo().setText(this.usuarioActivoVentanilla.getMatricula());
                validarSemaforoUsuario();
                this.vista.getTxtCodigoLibroPrestamo().requestFocus();
            } else {
                this.vista.getTxtMatriculaPrestamo().requestFocus();
            }
        });
        this.vista.getBtnIrDevoluciones().setOnAction(e -> {
            Multas();
            if (!listamultas.obtenerTodos().isEmpty()) {
                boolean seleccionado = false;
                if (this.usuarioActivoVentanilla != null) {
                    for (Multa m : listamultas.obtenerTodos()) {
                        if (m.getMatricula().equalsIgnoreCase(this.usuarioActivoVentanilla.getMatricula())
                                && m.getEstado().equalsIgnoreCase("Pendiente")) {
                            this.vista.getTmultas().getSelectionModel().select(m);
                            seleccionado = true;
                            break;
                        }
                    }
                }
                if (!seleccionado) {
                    this.vista.getTmultas().getSelectionModel().selectFirst();
                }
            }
            cambiarPanel("DEVOLUCIONES");
            this.vista.getTxtTarjetaDevolucion().requestFocus();
        });
        this.vista.getBtnIrAccesos().setOnAction(e -> {
            Accesos();
            if (!listaaccesos.obtenerTodos().isEmpty()) {
                this.vista.getTaccesos().getSelectionModel().selectFirst();
            }
            cambiarPanel("ACCESOS");
            if (this.usuarioActivoVentanilla != null) {
                this.vista.getTxtMatriculaAcceso().setText(this.usuarioActivoVentanilla.getMatricula());
                this.vista.getCtipoServicio().getSelectionModel().select("Uso de Computadora");
                this.vista.getCcomputadora().requestFocus();
            } else {
                this.vista.getTxtMatriculaAcceso().requestFocus();
            }
        });
        this.vista.getBtnIrUsuarios().setOnAction(e -> {
            buscarUsuariosEnTiempoReal();
            if (this.usuarioActivoVentanilla != null) {
                for (Usuario u : listausuarios.obtenerTodos()) {
                    if (u.getMatricula().equalsIgnoreCase(this.usuarioActivoVentanilla.getMatricula())) {
                        this.vista.getTusuarios().getSelectionModel().select(u);
                        break;
                    }
                }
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
        this.vista.getBtnVolverCatalogo().setOnAction(e -> volverAInicio());
        this.vista.getBtnVolverPrestamos().setOnAction(e -> volverAInicio());
        this.vista.getBtnVolverDevoluciones().setOnAction(e -> volverAInicio());
        this.vista.getBtnVolverAccesos().setOnAction(e -> volverAInicio());
        this.vista.getBtnVolverUsuarios().setOnAction(e -> volverAInicio());
        this.vista.getBtnVolverCuentas().setOnAction(e -> volverAInicio());

        // Catálogo y CRUD de Libros
        this.vista.getBtnBuscarLibro().setOnAction(e -> buscarLibrosCatalogo());
        this.vista.getBtnApartarSeleccionado().setOnAction(e -> enviarLibroAVentanilla());
        this.vista.getBtnNuevoLibro().setOnAction(e -> limpiarCamposLibro());
        this.vista.getBtnGuardarLibro().setOnAction(e -> guardarLibroCrud());
        this.vista.getBtnEliminarLibro().setOnAction(e -> eliminarLibroCrud());

        // Préstamos, Lector de Código de Barras (Enter) y Exportar/Imprimir Ticket
        this.vista.getBtnValidarUsuario().setOnAction(e -> validarSemaforoUsuario());
        this.vista.getTxtMatriculaPrestamo().setOnAction(e -> {
            validarSemaforoUsuario();
            this.vista.getTxtCodigoLibroPrestamo().requestFocus();
        });
        this.vista.getTxtCodigoLibroPrestamo().setOnAction(e -> registrarNuevoPrestamo());
        this.vista.getBtnRegistrarPrestamo().setOnAction(e -> registrarNuevoPrestamo());
        this.vista.getBtnAplicarProrroga().setOnAction(e -> aplicarProrrogaSeleccionada());
        this.vista.getBtnDeshacerPrestamo().setOnAction(e -> eliminarPrestamoSeleccionado());
        this.vista.getBtnExportarTicket().setOnAction(e -> exportarTexto("Ticket_Prestamo.txt", this.vista.getTxtTicketPrestamo().getText()));
        this.vista.getBtnImprimirTicket().setOnAction(e -> imprimirTexto(this.vista.getTxtTicketPrestamo().getText()));

        // Devoluciones, Escáner (Enter), Multas y Exportar/Imprimir Corte
        this.vista.getTxtTarjetaDevolucion().setOnAction(e -> procesarDevolucionLibro());
        this.vista.getBtnProcesarDevolucion().setOnAction(e -> procesarDevolucionLibro());
        this.vista.getBtnCobrarMulta().setOnAction(e -> cambiarEstadoMultaSeleccionada("Pagada"));
        this.vista.getBtnCondonarMulta().setOnAction(e -> cambiarEstadoMultaSeleccionada("Condonada"));
        this.vista.getBtnCorteCaja().setOnAction(e -> generarCorteDeCaja());
        this.vista.getBtnExportarCorte().setOnAction(e -> exportarTexto("Corte_Caja_FIT.txt", this.vista.getTxtDetalleMultaCorte().getText()));
        this.vista.getBtnImprimirCorte().setOnAction(e -> imprimirTexto(this.vista.getTxtDetalleMultaCorte().getText()));

        // Sala y Cómputo (+ Enter de escáner + Asignar/Modificar Carrera)
        this.vista.getTxtMatriculaAcceso().setOnAction(e -> registrarNuevoAcceso());
        this.vista.getBtnRegistrarAcceso().setOnAction(e -> registrarNuevoAcceso());
        this.vista.getBtnFinalizarAcceso().setOnAction(e -> finalizarAccesoSeleccionado());
        this.vista.getBtnActualizarCarreraAcceso().setOnAction(e -> actualizarCarreraAccesoSeleccionado());

        // Lectores CRUD, Constancia, Reportes y Exportar/Imprimir
        this.vista.getBtnNuevoUsuario().setOnAction(e -> limpiarCamposUsuario());
        this.vista.getBtnGuardarUsuario().setOnAction(e -> guardarUsuarioCrud());
        this.vista.getBtnEliminarUsuario().setOnAction(e -> eliminarUsuarioCrud());
        this.vista.getBtnEmitirConstancia().setOnAction(e -> emitirConstanciaNoAdeudo());
        this.vista.getBtnReporteEstadisticas().setOnAction(e -> generarReporteEstadisticas());
        this.vista.getBtnExportarReporte().setOnAction(e -> exportarTexto("Documento_Biblioteca_FIT.txt", this.vista.getTxtReporteUsuario().getText()));
        this.vista.getBtnImprimirReporte().setOnAction(e -> imprimirTexto(this.vista.getTxtReporteUsuario().getText()));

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
    // 1. INICIO DE SESIÓN BÁSICO POR ROLES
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
        limpiarAlumnoActivoInicio();
        cambiarPanel("INICIO");
        this.vista.getTxtMatriculaInicio().requestFocus();
    }

    private void volverAInicio() {
        if (this.usuarioActivoVentanilla != null) {
            Usuario actualizado = buscarUsuarioPorMatricula(this.usuarioActivoVentanilla.getMatricula());
            if (actualizado != null) {
                this.usuarioActivoVentanilla = actualizado;
                actualizarBannerAlumnoActivo(actualizado, null);
            }
        }
        cambiarPanel("INICIO");
        this.vista.getTxtMatriculaInicio().requestFocus();
    }

    private void registrarAccesoRapidoInicio() {
        String mat = this.vista.getTxtMatriculaInicio().getText().trim();
        if (mat.isEmpty()) {
            this.vista.getLblErrorAccesoInicio().setText("⚠️ Ingrese o escanee la matrícula del estudiante (ej. 2223390043).");
            this.vista.getLblErrorAccesoInicio().setVisible(true);
            this.vista.getLblErrorAccesoInicio().setManaged(true);
            this.vista.getTxtMatriculaInicio().requestFocus();
            return;
        }

        Usuario u = buscarUsuarioPorMatricula(mat);
        if (u == null) {
            this.usuarioActivoVentanilla = null;
            this.vista.getBoxAlumnoActivo().setVisible(false);
            this.vista.getBoxAlumnoActivo().setManaged(false);
            this.vista.getBtnLimpiarAlumnoInicio().setVisible(false);
            this.vista.getBtnLimpiarAlumnoInicio().setManaged(false);
            this.vista.getLblPaso2Titulo().setText("Paso 2 · Seleccione el trámite que el estudiante va a realizar:");
            this.vista.getLblErrorAccesoInicio().setText("❌ Matrícula '" + mat + "' no encontrada en el padrón. Puede darla de alta en 'Lectores y Reportes'.");
            this.vista.getLblErrorAccesoInicio().setVisible(true);
            this.vista.getLblErrorAccesoInicio().setManaged(true);
            return;
        }

        this.vista.getLblErrorAccesoInicio().setVisible(false);
        this.vista.getLblErrorAccesoInicio().setManaged(false);
        this.usuarioActivoVentanilla = u;

        // Registrar acceso inmediato a la biblioteca en tabla Accesos (con hora de entrada)
        Accesos();
        int sig = listaaccesos.cantidad() + 1;
        String idAcceso = String.format("ACC-%04d", sig);
        DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String entrada = LocalDateTime.now().format(fmtHora);

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.insertar("Accesos",
                "IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado, FechaHoraSalida",
                new String[] { idAcceso, u.getMatricula(), u.getNombre(), u.getCarrera(),
                        "Acceso Biblioteca", "N/A (Sala)", "0", entrada, "En Sesión", "En curso" });
        conexion.cerrarConexion();
        Accesos();

        actualizarBannerAlumnoActivo(u, idAcceso, entrada, null);
    }

    private void registrarSalidaRapidaInicio() {
        String mat = this.vista.getTxtMatriculaInicio().getText().trim();
        if (mat.isEmpty() && this.usuarioActivoVentanilla != null) {
            mat = this.usuarioActivoVentanilla.getMatricula();
        }
        if (mat.isEmpty()) {
            this.vista.getLblErrorAccesoInicio().setText("⚠️ Ingrese o escanee la matrícula del estudiante para registrar su salida.");
            this.vista.getLblErrorAccesoInicio().setVisible(true);
            this.vista.getLblErrorAccesoInicio().setManaged(true);
            this.vista.getTxtMatriculaInicio().requestFocus();
            return;
        }

        Accesos();
        RegistroAcceso sesionActiva = null;
        for (int i = listaaccesos.obtenerTodos().size() - 1; i >= 0; i--) {
            RegistroAcceso a = listaaccesos.obtenerTodos().get(i);
            if (a.getMatricula().equalsIgnoreCase(mat) && a.getEstado().equalsIgnoreCase("En Sesión")) {
                sesionActiva = a;
                break;
            }
        }

        if (sesionActiva == null) {
            this.vista.getLblErrorAccesoInicio().setText("⚠️ No hay una sesión activa ('En Sesión') para la matrícula " + mat + ".");
            this.vista.getLblErrorAccesoInicio().setVisible(true);
            this.vista.getLblErrorAccesoInicio().setManaged(true);
            return;
        }

        String salida = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.modificar("Accesos", "FechaHoraSalida", salida, "IdAcceso = '" + sesionActiva.getIdAcceso() + "'");
        bd.modificar("Accesos", "Estado", "Finalizada", "IdAcceso = '" + sesionActiva.getIdAcceso() + "'");
        conexion.cerrarConexion();
        Accesos();

        this.vista.getLblErrorAccesoInicio().setVisible(false);
        this.vista.getLblErrorAccesoInicio().setManaged(false);
        Usuario u = buscarUsuarioPorMatricula(mat);
        if (u != null) {
            this.usuarioActivoVentanilla = u;
            actualizarBannerAlumnoActivo(u, sesionActiva.getIdAcceso(), sesionActiva.getFechaHoraEntrada(), salida);
        }
    }

    private void actualizarBannerAlumnoActivo(Usuario u, String idAcceso) {
        actualizarBannerAlumnoActivo(u, idAcceso, null, null);
    }

    private void actualizarBannerAlumnoActivo(Usuario u, String idAcceso, String horaEntrada, String horaSalida) {
        String prefijo;
        if (idAcceso != null && horaSalida != null) {
            prefijo = "👋 Salida registrada (" + idAcceso + ") · Entrada: " + horaEntrada + " · Salida: " + horaSalida + " · ";
        } else if (idAcceso != null && horaEntrada != null) {
            prefijo = "✅ Acceso otorgado (" + idAcceso + ") · Entrada: " + horaEntrada + " · ";
        } else {
            prefijo = "✅ Estudiante activo · ";
        }
        String carreraTxt = (u.getCarrera() != null && !u.getCarrera().isEmpty() && !u.getCarrera().equalsIgnoreCase("General"))
                ? " · " + u.getCarrera()
                : "";
        this.vista.getLblAlumnoActivoInfo().setText(
                prefijo + u.getNombre() + " (" + u.getMatricula() + ")" + carreraTxt
                + " · Préstamos: " + u.getPrestamosActivos() + "/" + u.getLimiteLibros()
                + " · Adeudo: $" + u.getAdeudo()
        );
        this.vista.getLblAlumnoActivoSemaforo().setText(u.getSemaforo());
        this.vista.getLblAlumnoActivoSemaforo().getStyleClass().removeAll("semaforo-verde", "semaforo-amarillo", "semaforo-rojo");
        String sem = u.getSemaforo().toUpperCase();
        if (sem.contains("ROJO")) {
            this.vista.getLblAlumnoActivoSemaforo().getStyleClass().add("semaforo-rojo");
        } else if (sem.contains("AMARILLO")) {
            this.vista.getLblAlumnoActivoSemaforo().getStyleClass().add("semaforo-amarillo");
        } else {
            this.vista.getLblAlumnoActivoSemaforo().getStyleClass().add("semaforo-verde");
        }

        this.vista.getBoxAlumnoActivo().setVisible(true);
        this.vista.getBoxAlumnoActivo().setManaged(true);
        this.vista.getBtnLimpiarAlumnoInicio().setVisible(true);
        this.vista.getBtnLimpiarAlumnoInicio().setManaged(true);
        this.vista.getLblPaso2Titulo().setText(
                "Paso 2 · Elija el trámite para " + u.getNombre() + " (" + u.getMatricula() + ") — sus datos se cargarán automáticamente:"
        );
    }

    private void limpiarAlumnoActivoInicio() {
        this.usuarioActivoVentanilla = null;
        this.vista.getTxtMatriculaInicio().clear();
        this.vista.getLblErrorAccesoInicio().setVisible(false);
        this.vista.getLblErrorAccesoInicio().setManaged(false);
        this.vista.getBoxAlumnoActivo().setVisible(false);
        this.vista.getBoxAlumnoActivo().setManaged(false);
        this.vista.getBtnLimpiarAlumnoInicio().setVisible(false);
        this.vista.getBtnLimpiarAlumnoInicio().setManaged(false);
        this.vista.getLblPaso2Titulo().setText("Paso 2 · Seleccione el trámite que el estudiante va a realizar:");
        this.vista.getTxtMatriculaInicio().requestFocus();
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
        limpiarAlumnoActivoInicio();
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
        this.vista.getBtnEliminarLibro().setDisable(!esJefatura);
        this.vista.getBtnEliminarUsuario().setDisable(!esJefatura);
        this.vista.getBtnDeshacerPrestamo().setDisable(!esJefatura);
        this.vista.getCardCuentas().setVisible(esJefatura);
        this.vista.getCardCuentas().setManaged(esJefatura);
    }

    // =========================================================================
    // 2. BÚSQUEDA EN TIEMPO REAL Y CRUD DE LIBROS
    // =========================================================================

    private void buscarLibrosCatalogo() {
        String carrera = this.vista.getCcarreraFiltro().getSelectionModel().getSelectedItem();
        if (carrera == null || carrera.equals("Todas las Carreras")) {
            Libros("");
        } else {
            Libros("Carrera = '" + carrera + "'");
        }

        String filtro = this.vista.getTxtBuscarLibro().getText().trim().toLowerCase();
        if (!filtro.isEmpty()) {
            ArrayList<Libro> filtrados = new ArrayList<>();
            for (Libro l : listalibros.obtenerTodos()) {
                if (l.getTitulo().toLowerCase().contains(filtro)
                        || l.getAutor().toLowerCase().contains(filtro)
                        || l.getClasificacionDewey().toLowerCase().contains(filtro)
                        || l.getPalabrasClave().toLowerCase().contains(filtro)
                        || l.getFolioTarjeta().toLowerCase().contains(filtro)
                        || l.getCodigoBarras().toLowerCase().contains(filtro)
                        || l.getIsbn().toLowerCase().contains(filtro)) {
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
        } else {
            this.vista.getTxtDetalleLibro().clear();
        }
        this.vista.getTlibros().refresh();
    }

    private void limpiarCamposLibro() {
        this.vista.getTxtCrudFolio().clear();
        this.vista.getTxtCrudCodigo().clear();
        this.vista.getTxtCrudIsbn().clear();
        this.vista.getTxtCrudTitulo().clear();
        this.vista.getTxtCrudAutor().clear();
        this.vista.getTxtCrudDewey().clear();
        this.vista.getTxtCrudEstante().clear();
        this.vista.getTxtCrudPalabras().clear();
        this.vista.getTxtCrudFolio().requestFocus();
    }

    private void guardarLibroCrud() {
        String folio = this.vista.getTxtCrudFolio().getText().trim().toUpperCase();
        String codigo = this.vista.getTxtCrudCodigo().getText().trim().toUpperCase();
        String isbn = this.vista.getTxtCrudIsbn().getText().trim();
        String titulo = this.vista.getTxtCrudTitulo().getText().trim();
        String autor = this.vista.getTxtCrudAutor().getText().trim();
        String carrera = this.vista.getCcrudCarrera().getSelectionModel().getSelectedItem();
        String dewey = this.vista.getTxtCrudDewey().getText().trim();
        String estante = this.vista.getTxtCrudEstante().getText().trim();
        String palabras = this.vista.getTxtCrudPalabras().getText().trim();

        if (folio.isEmpty() || codigo.isEmpty() || titulo.isEmpty() || autor.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos requeridos", "Capture al menos Folio Tarjeta, Código, Título y Autor.");
            return;
        }
        if (isbn.isEmpty()) isbn = "S/N";
        if (dewey.isEmpty()) dewey = "000 GEN";
        if (estante.isEmpty()) estante = "General";
        if (palabras.isEmpty()) palabras = titulo.toLowerCase();

        Libro existente = buscarLibroPorCodigoOTarjeta(folio);

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        if (existente == null) {
            bd.insertar("Libros",
                    "FolioTarjeta, CodigoBarras, Isbn, Titulo, Autor, Carrera, ClasificacionDewey, PalabrasClave, UbicacionEstante, Estado, LectorActual",
                    new String[] { folio, codigo, isbn, titulo, autor, carrera, dewey, palabras, estante, "Disponible", "Disponible en Estantería" });
            mostrarAlerta(AlertType.INFORMATION, "Libro Registrado", "El ejemplar " + folio + " se dio de alta en SQL.");
        } else {
            bd.modificar("Libros", "CodigoBarras", codigo, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "Isbn", isbn, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "Titulo", titulo, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "Autor", autor, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "Carrera", carrera, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "ClasificacionDewey", dewey, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "UbicacionEstante", estante, "FolioTarjeta = '" + folio + "'");
            bd.modificar("Libros", "PalabrasClave", palabras, "FolioTarjeta = '" + folio + "'");
            mostrarAlerta(AlertType.INFORMATION, "Libro Actualizado", "Se actualizaron los datos del ejemplar " + folio + ".");
        }
        conexion.cerrarConexion();
        buscarLibrosCatalogo();
    }

    private void eliminarLibroCrud() {
        if (!this.rolSesion.equalsIgnoreCase("Jefatura")) {
            mostrarAlerta(AlertType.WARNING, "Acceso Restringido", "Solo Jefatura puede eliminar libros del catálogo.");
            return;
        }
        Libro sel = this.vista.getTlibros().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione un libro", "Seleccione un ejemplar de la tabla para eliminar.");
            return;
        }
        if (sel.getEstado().equalsIgnoreCase("Prestado")) {
            mostrarAlerta(AlertType.WARNING, "Ejemplar Prestado", "No se puede eliminar un libro que está actualmente en préstamo.");
            return;
        }

        Alert conf = new Alert(AlertType.CONFIRMATION);
        conf.setTitle("Eliminar Libro");
        conf.setHeaderText(null);
        conf.setContentText("¿Seguro que desea dar de baja el ejemplar " + sel.getFolioTarjeta() + " (" + sel.getTitulo() + ")?");
        Optional<ButtonType> res = conf.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());
            bd.eliminar("Libros", "FolioTarjeta", sel.getFolioTarjeta());
            conexion.cerrarConexion();
            limpiarCamposLibro();
            buscarLibrosCatalogo();
        }
    }

    private void enviarLibroAVentanilla() {
        Libro sel = this.vista.getTlibros().getSelectionModel().getSelectedItem();
        if (sel != null) {
            this.vista.getTxtCodigoLibroPrestamo().setText(sel.getFolioTarjeta());
            buscarPrestamosEnTiempoReal();
            cambiarPanel("PRESTAMOS");
            if (this.usuarioActivoVentanilla != null) {
                this.vista.getTxtMatriculaPrestamo().setText(this.usuarioActivoVentanilla.getMatricula());
                validarSemaforoUsuario();
                this.vista.getBtnRegistrarPrestamo().requestFocus();
            } else {
                this.vista.getTxtMatriculaPrestamo().requestFocus();
            }
        }
    }

    // =========================================================================
    // 3. PRÉSTAMOS, COOLDOWN DE 1 DÍA HÁBIL Y BÚSQUEDA EN TIEMPO REAL
    // =========================================================================

    private void buscarPrestamosEnTiempoReal() {
        Prestamos();
        String filtro = this.vista.getTxtBuscarPrestamo().getText().trim().toLowerCase();
        if (!filtro.isEmpty()) {
            ArrayList<Prestamo> filtrados = new ArrayList<>();
            for (Prestamo p : listaprestamos.obtenerTodos()) {
                if (p.getIdPrestamo().toLowerCase().contains(filtro)
                        || p.getMatricula().toLowerCase().contains(filtro)
                        || p.getNombreUsuario().toLowerCase().contains(filtro)
                        || p.getFolioTarjeta().toLowerCase().contains(filtro)
                        || p.getTituloLibro().toLowerCase().contains(filtro)
                        || p.getEstado().toLowerCase().contains(filtro)) {
                    filtrados.add(p);
                }
            }
            listaprestamos.obtenerTodos().clear();
            for (Prestamo p : filtrados) {
                listaprestamos.agregar(p);
            }
        }
        if (!listaprestamos.obtenerTodos().isEmpty()) {
            this.vista.getTprestamos().getSelectionModel().selectFirst();
        }
        this.vista.getTprestamos().refresh();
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

    private int calcularDiasHabilesRetraso(LocalDate fechaLimite, LocalDate fechaRetorno) {
        if (!fechaRetorno.isAfter(fechaLimite)) {
            return 0;
        }
        int dias = 0;
        LocalDate cur = fechaLimite.plusDays(1);
        while (!cur.isAfter(fechaRetorno)) {
            DayOfWeek dia = cur.getDayOfWeek();
            if (dia != DayOfWeek.SATURDAY && dia != DayOfWeek.SUNDAY) {
                dias++;
            }
            cur = cur.plusDays(1);
        }
        return dias;
    }

    private String verificarCooldown(String matricula, String isbn) {
        String clave = matricula.toUpperCase() + "_" + isbn;
        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        ArrayList<String[]> datos = bd.consultar("Cooldown", "*", "Clave = '" + clave + "'");
        conexion.cerrarConexion();

        if (!datos.isEmpty()) {
            try {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate fechaDev = LocalDate.parse(datos.get(0)[3], fmt);
                LocalDate fechaPermitida = calcularFechaVencimientoHabiles(fechaDev, 1);
                if (LocalDate.now().isBefore(fechaPermitida)) {
                    return fechaPermitida.format(fmt);
                }
            } catch (Exception e) {
            }
        }
        return null;
    }

    private void registrarNuevoPrestamo() {
        String mat = this.vista.getTxtMatriculaPrestamo().getText().trim();
        String cod = this.vista.getTxtCodigoLibroPrestamo().getText().trim();

        if (mat.isEmpty() || cod.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos requeridos", "Ingrese o escanee la Matrícula y el Folio de Tarjeta Dewey o Código.");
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

        // Regla de Enfriamiento (Cooldown de 1 día hábil)
        String fechaDesbloqueo = verificarCooldown(u.getMatricula(), lib.getIsbn());
        if (fechaDesbloqueo != null) {
            mostrarAlerta(AlertType.WARNING, "Regla de Enfriamiento / Cooldown (RN-07)",
                    "El lector devolvió recientemente un ejemplar con este mismo título/ISBN.\nDebe esperar 1 día hábil (hasta el " + fechaDesbloqueo + ") para volver a solicitarlo.");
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
        buscarPrestamosEnTiempoReal();
        validarSemaforoUsuario();
        this.vista.getTxtCodigoLibroPrestamo().clear();
        this.vista.getTxtCodigoLibroPrestamo().requestFocus();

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

        buscarPrestamosEnTiempoReal();
        mostrarAlerta(AlertType.INFORMATION, "Prórroga Autorizada",
                "Se otorgaron 2 días hábiles adicionales.\nNueva fecha límite: " + nuevaFechaStr + " (Prórroga " + nuevasProrrogas + "/2).");
    }

    private void eliminarPrestamoSeleccionado() {
        if (!this.rolSesion.equalsIgnoreCase("Jefatura")) {
            mostrarAlerta(AlertType.WARNING, "Acceso Restringido", "Solo Jefatura puede eliminar registros de préstamos.");
            return;
        }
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
            buscarPrestamosEnTiempoReal();
            if (listaprestamos.obtenerTodos().isEmpty()) {
                this.vista.getTxtTicketPrestamo().clear();
            }
        }
    }

    // =========================================================================
    // 4. DEVOLUCIONES (CÁLCULO AUTOMÁTICO + COOLDOWN), MULTAS Y CORTE
    // =========================================================================

    private void calcularRetrasoAutomatico(String codigoOTarjeta) {
        String criterio = codigoOTarjeta == null ? "" : codigoOTarjeta.trim();
        if (criterio.isEmpty()) {
            this.vista.getTxtDiasRetraso().setText("0");
            this.vista.getLblInfoDevolucion().setText("Ingrese o escanee la Tarjeta Dewey para calcular automáticamente los días hábiles de retraso ($20/día).");
            return;
        }

        Libro lib = buscarLibroPorCodigoOTarjeta(criterio);
        String folioBuscar = (lib != null) ? lib.getFolioTarjeta() : criterio;

        Prestamos();
        Prestamo activo = null;
        for (Prestamo p : listaprestamos.obtenerTodos()) {
            if (p.getFolioTarjeta().equalsIgnoreCase(folioBuscar) && p.getEstado().equalsIgnoreCase("Activo")) {
                activo = p;
                break;
            }
        }

        if (activo == null) {
            this.vista.getTxtDiasRetraso().setText("0");
            this.vista.getLblInfoDevolucion().setText("Sin préstamo activo encontrado para '" + criterio + "'.");
            return;
        }

        int dias = 0;
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fLim = LocalDate.parse(activo.getFechaLimite(), fmt);
            dias = calcularDiasHabilesRetraso(fLim, LocalDate.now());
        } catch (Exception e) {
        }

        this.vista.getTxtDiasRetraso().setText(String.valueOf(dias));
        this.vista.getLblInfoDevolucion().setText(
                "Préstamo " + activo.getIdPrestamo() + " | Lector: " + activo.getNombreUsuario()
                + " | Fecha Límite: " + activo.getFechaLimite()
                + " | Retraso calculado: " + dias + " día(s) hábil(es) ($" + String.format("%.2f", dias * 20.0) + ")"
        );
    }

    private void procesarDevolucionLibro() {
        String criterio = this.vista.getTxtTarjetaDevolucion().getText().trim();
        String diasStr = this.vista.getTxtDiasRetraso().getText().trim();

        if (criterio.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos requeridos", "Ingrese o escanee el Folio de Tarjeta Dewey o Código del libro a devolver.");
            return;
        }

        Libro lib = buscarLibroPorCodigoOTarjeta(criterio);
        String tarjeta = (lib != null) ? lib.getFolioTarjeta() : criterio;

        int diasRetraso = 0;
        try {
            diasRetraso = Math.max(0, Integer.parseInt(diasStr));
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
            mostrarAlerta(AlertType.WARNING, "Préstamo no encontrado", "No hay ningún préstamo Activo para: " + criterio);
            return;
        }

        String nuevoEstadoPrestamo = (diasRetraso > 0) ? "Devuelto con Retraso" : "Devuelto a Tiempo";
        String fechaHoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        bd.modificar("Prestamos", "Estado", nuevoEstadoPrestamo, "IdPrestamo = '" + prestamoActivo.getIdPrestamo() + "'");
        bd.modificar("Libros", "Estado", "Disponible", "FolioTarjeta = '" + prestamoActivo.getFolioTarjeta() + "'");
        bd.modificar("Libros", "LectorActual", "Disponible en Estantería", "FolioTarjeta = '" + prestamoActivo.getFolioTarjeta() + "'");

        // Registrar Cooldown de 1 día hábil para este usuario + ISBN
        if (lib != null) {
            String claveCooldown = prestamoActivo.getMatricula().toUpperCase() + "_" + lib.getIsbn();
            bd.eliminar("Cooldown", "Clave", claveCooldown);
            bd.insertar("Cooldown", "Clave, Matricula, Isbn, FechaDevolucion",
                    new String[] { claveCooldown, prestamoActivo.getMatricula(), lib.getIsbn(), fechaHoy });
        }

        Usuario u = buscarUsuarioPorMatricula(prestamoActivo.getMatricula());
        if (u != null) {
            int activos = Math.max(0, Integer.parseInt(u.getPrestamosActivos()) - 1);
            double adeudoActual = Double.parseDouble(u.getAdeudo());

            if (diasRetraso > 0) {
                double montoMulta = diasRetraso * 20.0;
                adeudoActual += montoMulta;
                String idMulta = "MUL-" + (System.currentTimeMillis() % 100000);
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
        this.vista.getTxtTarjetaDevolucion().requestFocus();

        if (diasRetraso > 0) {
            mostrarAlerta(AlertType.WARNING, "Devolución con Multa ($20/día)",
                    "Se registró la devolución con " + diasRetraso + " día(s) hábil(es) de retraso.\nMulta generada: $" + String.format("%.2f", diasRetraso * 20.0)
                    + "\nAplica regla de enfriamiento (Cooldown) de 1 día hábil.");
        } else {
            mostrarAlerta(AlertType.INFORMATION, "Devolución Exitosa",
                    "Ejemplar " + prestamoActivo.getFolioTarjeta() + " devuelto a tiempo y disponible en estantería.\nAplica regla de enfriamiento (Cooldown) de 1 día hábil.");
        }
    }

    private void cambiarEstadoMultaSeleccionada(String nuevoEstado) {
        if (nuevoEstado.equalsIgnoreCase("Condonada") && !this.rolSesion.equalsIgnoreCase("Jefatura")) {
            mostrarAlerta(AlertType.WARNING, "Acceso Restringido", "Solo Jefatura puede condonar multas.");
            return;
        }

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
        sb.append("     Responsable: ").append(nombreOperador).append(" (").append(rolSesion).append(")\n");
        sb.append("     Fecha      : ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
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

    // =========================================================================
    // 5. RECEPCIÓN, SALA Y CENTRO DE CÓMPUTO
    // =========================================================================

    private void registrarNuevoAcceso() {
        String mat = this.vista.getTxtMatriculaAcceso().getText().trim();
        if (mat.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Matrícula requerida", "Ingrese o escanee la matrícula del alumno o docente para registrar su entrada.");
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
        String carreraElegida = this.vista.getCcarreraAcceso().getEditor().getText().trim();
        if (carreraElegida.isEmpty()) {
            carreraElegida = (u.getCarrera() != null && !u.getCarrera().isEmpty()) ? u.getCarrera() : "General";
        }

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.insertar("Accesos",
                "IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado, FechaHoraSalida",
                new String[] { idAcceso, u.getMatricula(), u.getNombre(), carreraElegida, servicio, pc, horas, fechaHora, "En Sesión", "En curso" });
        if (!carreraElegida.equalsIgnoreCase("General") && u.getCarrera().equalsIgnoreCase("General")) {
            bd.modificar("Usuarios", "Carrera", carreraElegida, "Matricula = '" + u.getMatricula() + "'");
        }
        conexion.cerrarConexion();

        Accesos();
        if (!listaaccesos.obtenerTodos().isEmpty()) {
            this.vista.getTaccesos().getSelectionModel().selectFirst();
        }
        this.vista.getTxtMatriculaAcceso().clear();
        this.vista.getTxtMatriculaAcceso().requestFocus();

        mostrarAlerta(AlertType.INFORMATION, "Acceso Registrado",
                "Entrada registrada en SQL para " + u.getNombre() + " (" + servicio + ").");
    }

    private void finalizarAccesoSeleccionado() {
        RegistroAcceso sel = this.vista.getTaccesos().getSelectionModel().getSelectedItem();
        if (sel != null) {
            String fechaHoraSalida = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());
            bd.modificar("Accesos", "FechaHoraSalida", fechaHoraSalida, "IdAcceso = '" + sel.getIdAcceso() + "'");
            bd.modificar("Accesos", "Estado", "Finalizada", "IdAcceso = '" + sel.getIdAcceso() + "'");
            conexion.cerrarConexion();

            Accesos();
            if (!listaaccesos.obtenerTodos().isEmpty()) {
                this.vista.getTaccesos().getSelectionModel().selectFirst();
            }
        }
    }

    private void actualizarCarreraAccesoSeleccionado() {
        RegistroAcceso sel = this.vista.getTaccesos().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione un registro", "Seleccione una fila de la tabla de accesos para asignar o modificar su carrera.");
            return;
        }
        String nuevaCarrera = this.vista.getCcarreraAcceso().getEditor().getText().trim();
        if (nuevaCarrera.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Carrera requerida", "Seleccione o escriba una carrera antes de guardar.");
            return;
        }

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());
        bd.modificar("Accesos", "Carrera", nuevaCarrera, "IdAcceso = '" + sel.getIdAcceso() + "'");
        bd.modificar("Usuarios", "Carrera", nuevaCarrera, "Matricula = '" + sel.getMatricula() + "'");
        conexion.cerrarConexion();

        Accesos();
        Usuarios();
        for (RegistroAcceso a : listaaccesos.obtenerTodos()) {
            if (a.getIdAcceso().equalsIgnoreCase(sel.getIdAcceso())) {
                this.vista.getTaccesos().getSelectionModel().select(a);
                break;
            }
        }
        this.vista.getTaccesos().refresh();
        mostrarAlerta(AlertType.INFORMATION, "Carrera Actualizada",
                "Se asignó la carrera '" + nuevaCarrera + "' al registro " + sel.getIdAcceso() + " (" + sel.getNombreUsuario() + ").");
    }

    // =========================================================================
    // 6. LECTORES (CRUD + BÚSQUEDA EN TIEMPO REAL), CONSTANCIA Y REPORTES
    // =========================================================================

    private void buscarUsuariosEnTiempoReal() {
        Usuarios();
        String filtro = this.vista.getTxtBuscarUsuario().getText().trim().toLowerCase();
        if (!filtro.isEmpty()) {
            ArrayList<Usuario> filtrados = new ArrayList<>();
            for (Usuario u : listausuarios.obtenerTodos()) {
                if (u.getMatricula().toLowerCase().contains(filtro)
                        || u.getNombre().toLowerCase().contains(filtro)
                        || u.getCarrera().toLowerCase().contains(filtro)
                        || u.getTipo().toLowerCase().contains(filtro)) {
                    filtrados.add(u);
                }
            }
            listausuarios.obtenerTodos().clear();
            for (Usuario u : filtrados) {
                listausuarios.agregar(u);
            }
        }
        if (!listausuarios.obtenerTodos().isEmpty()) {
            this.vista.getTusuarios().getSelectionModel().selectFirst();
        }
        this.vista.getTusuarios().refresh();
    }

    private void limpiarCamposUsuario() {
        this.vista.getTxtCrudMatricula().clear();
        this.vista.getTxtCrudNombre().clear();
        this.vista.getTxtCrudCorreo().clear();
        this.vista.getCcrudTipoUsuario().getSelectionModel().selectFirst();
        this.vista.getCcrudCarreraUsuario().getSelectionModel().selectFirst();
        this.vista.getTxtCrudMatricula().requestFocus();
    }

    private void guardarUsuarioCrud() {
        String mat = this.vista.getTxtCrudMatricula().getText().trim().toUpperCase();
        String nombre = this.vista.getTxtCrudNombre().getText().trim();
        String tipo = this.vista.getCcrudTipoUsuario().getSelectionModel().getSelectedItem();
        String carrera = this.vista.getCcrudCarreraUsuario().getSelectionModel().getSelectedItem();
        String correo = this.vista.getTxtCrudCorreo().getText().trim();

        if (mat.isEmpty() || nombre.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos requeridos", "Ingrese Matrícula y Nombre Completo del lector.");
            return;
        }
        if (correo.isEmpty()) correo = mat.toLowerCase() + "@uat.edu.mx";
        String limite = tipo.equalsIgnoreCase("Docente") ? "5" : "3";

        Usuario existente = buscarUsuarioPorMatricula(mat);

        Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
        BaseDatos bd = new BaseDatos(conexion.getConexion());

        if (existente == null) {
            bd.insertar("Usuarios",
                    "Matricula, Nombre, Tipo, Carrera, Correo, PrestamosActivos, LimiteLibros, Adeudo, Semaforo",
                    new String[] { mat, nombre, tipo, carrera, correo, "0", limite, "0.00", "VERDE (Apto)" });
            mostrarAlerta(AlertType.INFORMATION, "Lector Registrado", "El lector " + nombre + " (" + mat + ") fue guardado en SQL.");
        } else {
            bd.modificar("Usuarios", "Nombre", nombre, "Matricula = '" + mat + "'");
            bd.modificar("Usuarios", "Tipo", tipo, "Matricula = '" + mat + "'");
            bd.modificar("Usuarios", "Carrera", carrera, "Matricula = '" + mat + "'");
            bd.modificar("Usuarios", "Correo", correo, "Matricula = '" + mat + "'");
            bd.modificar("Usuarios", "LimiteLibros", limite, "Matricula = '" + mat + "'");
            mostrarAlerta(AlertType.INFORMATION, "Lector Actualizado", "Se actualizaron los datos del lector " + mat + ".");
        }
        conexion.cerrarConexion();
        buscarUsuariosEnTiempoReal();
    }

    private void eliminarUsuarioCrud() {
        if (!this.rolSesion.equalsIgnoreCase("Jefatura")) {
            mostrarAlerta(AlertType.WARNING, "Acceso Restringido", "Solo Jefatura puede eliminar lectores del padrón.");
            return;
        }
        Usuario sel = this.vista.getTusuarios().getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(AlertType.WARNING, "Seleccione un lector", "Seleccione un alumno o docente de la tabla para eliminar.");
            return;
        }
        if (!sel.getPrestamosActivos().equals("0") || !sel.getAdeudo().equals("0.00")) {
            mostrarAlerta(AlertType.WARNING, "Lector con Pendientes", "No se puede eliminar un lector que tiene préstamos activos o adeudos.");
            return;
        }

        Alert conf = new Alert(AlertType.CONFIRMATION);
        conf.setTitle("Eliminar Lector");
        conf.setHeaderText(null);
        conf.setContentText("¿Seguro que desea eliminar del padrón a " + sel.getNombre() + " (" + sel.getMatricula() + ")?");
        Optional<ButtonType> res = conf.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            Conexion_SQL conexion = new Conexion_SQL("localhost:1433", "BibliotecaFIT", "sa", "12345");
            BaseDatos bd = new BaseDatos(conexion.getConexion());
            bd.eliminar("Usuarios", "Matricula", sel.getMatricula());
            conexion.cerrarConexion();
            limpiarCamposUsuario();
            buscarUsuariosEnTiempoReal();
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
                + "Emitido por: " + nombreOperador + " (" + rolSesion + ")\n"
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

    // =========================================================================
    // 7. EXPORTACIÓN A TXT E IMPRESIÓN DE COMPROBANTES
    // =========================================================================

    private void exportarTexto(String nombreSugerido, String contenido) {
        if (contenido == null || contenido.trim().isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Sin contenido", "No hay ningún comprobante o reporte generado para exportar.");
            return;
        }
        FileChooser fc = new FileChooser();
        fc.setTitle("Guardar Comprobante");
        fc.setInitialFileName(nombreSugerido);
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivo de Texto (*.txt)", "*.txt"));
        File archivo = fc.showSaveDialog(this.vista.getLblEstadoBD().getScene().getWindow());
        if (archivo != null) {
            try (FileWriter fw = new FileWriter(archivo, StandardCharsets.UTF_8)) {
                fw.write(contenido);
                mostrarAlerta(AlertType.INFORMATION, "Archivo Exportado", "Comprobante guardado en:\n" + archivo.getAbsolutePath());
            } catch (Exception e) {
                mostrarAlerta(AlertType.ERROR, "Error al exportar", e.getMessage());
            }
        }
    }

    private void imprimirTexto(String contenido) {
        if (contenido == null || contenido.trim().isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Sin contenido", "No hay ningún comprobante o reporte generado para imprimir.");
            return;
        }
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job == null) {
            mostrarAlerta(AlertType.WARNING, "Sin impresora", "No se detectó ninguna impresora disponible en el equipo.");
            return;
        }
        if (job.showPrintDialog(this.vista.getLblEstadoBD().getScene().getWindow())) {
            Text t = new Text(contenido);
            t.setFont(Font.font("Consolas", 10));
            TextFlow flow = new TextFlow(t);
            flow.setPrefWidth(500);
            if (job.printPage(flow)) {
                job.endJob();
                mostrarAlerta(AlertType.INFORMATION, "Impresión Enviada", "El comprobante se envió a la impresora.");
            }
        }
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // =========================================================================
    // CONSULTAS BASE DE DATOS
    // =========================================================================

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
                String salida = (d.length > 9 && d[9] != null && !d[9].isEmpty()) ? d[9] : "En curso";
                RegistroAcceso nodo = new RegistroAcceso(d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], d[8], salida);
                listaaccesos.agregar(nodo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        conexion.cerrarConexion();
    }

    // =========================================================================
    // 8. GESTIÓN DE CUENTAS DE OPERADORES (SOLO JEFATURA)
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
