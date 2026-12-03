package Principal.SistemaBibliotecaFIT.Controlador;

import Principal.SistemaBibliotecaFIT.Modelo.Cuenta;
import Principal.SistemaBibliotecaFIT.Modelo.Libro;
import Principal.SistemaBibliotecaFIT.Modelo.Multa;
import Principal.SistemaBibliotecaFIT.Modelo.Prestamo;
import Principal.SistemaBibliotecaFIT.Modelo.RegistroAcceso;
import Principal.SistemaBibliotecaFIT.Modelo.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Cvista {

    @FXML
    Label lblEstadoBD;
    @FXML
    Label lblUsuarioSesion;
    @FXML
    Button btnCerrarSesion;

    // Paneles principales
    @FXML
    VBox paneLogin;
    @FXML
    VBox paneInicio;
    @FXML
    VBox paneCatalogo;
    @FXML
    VBox panePrestamos;
    @FXML
    VBox paneDevoluciones;
    @FXML
    VBox paneAccesos;
    @FXML
    VBox paneUsuarios;
    @FXML
    VBox paneCuentas;

    // 0. Login
    @FXML
    TextField txtUsuarioLogin;
    @FXML
    PasswordField txtPasswordLogin;
    @FXML
    Label lblErrorLogin;
    @FXML
    Button btnIniciarSesion;

    // 1. Inicio (Recepción Express + Trámites)
    @FXML
    TextField txtMatriculaInicio;
    @FXML
    Button btnDarAccesoInicio;
    @FXML
    Button btnRegistrarSalidaInicio;
    @FXML
    Button btnLimpiarAlumnoInicio;
    @FXML
    Label lblErrorAccesoInicio;
    @FXML
    HBox boxAlumnoActivo;
    @FXML
    Label lblAlumnoActivoInfo;
    @FXML
    Label lblAlumnoActivoSemaforo;
    @FXML
    Label lblPaso2Titulo;
    @FXML
    Button btnIrCatalogo;
    @FXML
    Button btnIrPrestamos;
    @FXML
    Button btnIrDevoluciones;
    @FXML
    Button btnIrAccesos;
    @FXML
    Button btnIrUsuarios;
    @FXML
    VBox cardCuentas;
    @FXML
    Button btnIrCuentas;

    // 2. Panel de Catálogo y CRUD de Libros
    @FXML
    Button btnVolverCatalogo;
    @FXML
    ComboBox<String> CcarreraFiltro;
    @FXML
    ComboBox<String> CordenarLibros;
    @FXML
    TextField txtBuscarLibro;
    @FXML
    Button btnBuscarLibro;
    @FXML
    Button btnApartarSeleccionado;
    @FXML
    TableView<Libro> Tlibros;
    @FXML
    TableColumn<Libro, String> colFolioTarjeta;
    @FXML
    TableColumn<Libro, String> colCodigoBarras;
    @FXML
    TableColumn<Libro, String> colTituloLibro;
    @FXML
    TableColumn<Libro, String> colAutorLibro;
    @FXML
    TableColumn<Libro, String> colCarreraLibro;
    @FXML
    TableColumn<Libro, String> colDeweyLibro;
    @FXML
    TableColumn<Libro, String> colEstanteLibro;
    @FXML
    TableColumn<Libro, String> colEstadoLibro;
    @FXML
    TableColumn<Libro, String> colLectorActual;
    @FXML
    TextField txtCrudFolio;
    @FXML
    TextField txtCrudCodigo;
    @FXML
    TextField txtCrudIsbn;
    @FXML
    TextField txtCrudTitulo;
    @FXML
    TextField txtCrudAutor;
    @FXML
    ComboBox<String> CcrudCarrera;
    @FXML
    TextField txtCrudDewey;
    @FXML
    TextField txtCrudEstante;
    @FXML
    TextField txtCrudPalabras;
    @FXML
    Button btnNuevoLibro;
    @FXML
    Button btnGuardarLibro;
    @FXML
    Button btnEliminarLibro;
    @FXML
    TextArea txtDetalleLibro;

    // 3. Panel de Préstamos y Prórrogas
    @FXML
    Button btnVolverPrestamos;
    @FXML
    TextField txtMatriculaPrestamo;
    @FXML
    Button btnValidarUsuario;
    @FXML
    TextField txtCodigoLibroPrestamo;
    @FXML
    Button btnRegistrarPrestamo;
    @FXML
    Button btnAplicarProrroga;
    @FXML
    Button btnDeshacerPrestamo;
    @FXML
    Label lblSemaforoUsuario;
    @FXML
    TextField txtBuscarPrestamo;
    @FXML
    ComboBox<String> CordenarPrestamos;
    @FXML
    TableView<Prestamo> Tprestamos;
    @FXML
    TableColumn<Prestamo, String> colIdPrestamo;
    @FXML
    TableColumn<Prestamo, String> colMatPrestamo;
    @FXML
    TableColumn<Prestamo, String> colNomPrestamo;
    @FXML
    TableColumn<Prestamo, String> colTarjetaPrestamo;
    @FXML
    TableColumn<Prestamo, String> colLibroPrestamo;
    @FXML
    TableColumn<Prestamo, String> colFechaPrestamo;
    @FXML
    TableColumn<Prestamo, String> colFechaLimite;
    @FXML
    TableColumn<Prestamo, String> colProrrogas;
    @FXML
    TableColumn<Prestamo, String> colEstadoPrestamo;
    @FXML
    Button btnExportarTicket;
    @FXML
    Button btnImprimirTicket;
    @FXML
    TextArea txtTicketPrestamo;

    // 4. Panel de Devoluciones y Multas
    @FXML
    Button btnVolverDevoluciones;
    @FXML
    TextField txtTarjetaDevolucion;
    @FXML
    TextField txtDiasRetraso;
    @FXML
    Button btnProcesarDevolucion;
    @FXML
    Button btnCobrarMulta;
    @FXML
    Button btnCondonarMulta;
    @FXML
    Button btnCorteCaja;
    @FXML
    Label lblInfoDevolucion;
    @FXML
    TableView<Multa> Tmultas;
    @FXML
    TableColumn<Multa, String> colIdMulta;
    @FXML
    TableColumn<Multa, String> colPrestamoMulta;
    @FXML
    TableColumn<Multa, String> colMatMulta;
    @FXML
    TableColumn<Multa, String> colNomMulta;
    @FXML
    TableColumn<Multa, String> colMontoMulta;
    @FXML
    TableColumn<Multa, String> colFechaMulta;
    @FXML
    TableColumn<Multa, String> colMotivoMulta;
    @FXML
    TableColumn<Multa, String> colEstadoMulta;
    @FXML
    Button btnExportarCorte;
    @FXML
    Button btnImprimirCorte;
    @FXML
    TextArea txtDetalleMultaCorte;

    // 5. Panel de Recepción, Sala y Cómputo
    @FXML
    Button btnVolverAccesos;
    @FXML
    TextField txtMatriculaAcceso;
    @FXML
    ComboBox<String> CtipoServicio;
    @FXML
    ComboBox<String> Ccomputadora;
    @FXML
    TextField txtHorasPc;
    @FXML
    Button btnRegistrarAcceso;
    @FXML
    Button btnFinalizarAcceso;
    @FXML
    ComboBox<String> CcarreraAcceso;
    @FXML
    Button btnActualizarCarreraAcceso;
    @FXML
    TableView<RegistroAcceso> Taccesos;
    @FXML
    TableColumn<RegistroAcceso, String> colIdAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colMatAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colNomAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colCarreraAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colServicioAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colPcAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colHorasAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colEntradaAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colSalidaAcceso;
    @FXML
    TableColumn<RegistroAcceso, String> colEstadoAcceso;

    // 6. Panel de Padrón de Lectores y Reportes
    @FXML
    Button btnVolverUsuarios;
    @FXML
    TextField txtBuscarUsuario;
    @FXML
    ComboBox<String> CordenarUsuarios;
    @FXML
    Button btnEmitirConstancia;
    @FXML
    Button btnReporteEstadisticas;
    @FXML
    TableView<Usuario> Tusuarios;
    @FXML
    TableColumn<Usuario, String> colMatUsuario;
    @FXML
    TableColumn<Usuario, String> colNomUsuario;
    @FXML
    TableColumn<Usuario, String> colTipoUsuario;
    @FXML
    TableColumn<Usuario, String> colCarreraUsuario;
    @FXML
    TableColumn<Usuario, String> colCorreoUsuario;
    @FXML
    TableColumn<Usuario, String> colPrestamosUsuario;
    @FXML
    TableColumn<Usuario, String> colLimiteUsuario;
    @FXML
    TableColumn<Usuario, String> colAdeudoUsuario;
    @FXML
    TableColumn<Usuario, String> colSemaforoUsuario;
    @FXML
    TextField txtCrudMatricula;
    @FXML
    TextField txtCrudNombre;
    @FXML
    ComboBox<String> CcrudTipoUsuario;
    @FXML
    ComboBox<String> CcrudCarreraUsuario;
    @FXML
    TextField txtCrudCorreo;
    @FXML
    Button btnNuevoUsuario;
    @FXML
    Button btnGuardarUsuario;
    @FXML
    Button btnEliminarUsuario;
    @FXML
    Button btnExportarReporte;
    @FXML
    Button btnImprimirReporte;
    @FXML
    TextArea txtReporteUsuario;

    // 7. Panel de Cuentas de Operadores
    @FXML
    Button btnVolverCuentas;
    @FXML
    TextField txtBuscarCuenta;
    @FXML
    ComboBox<String> CordenarCuentas;
    @FXML
    TableView<Cuenta> Tcuentas;
    @FXML
    TableColumn<Cuenta, String> colCuentaUsuario;
    @FXML
    TableColumn<Cuenta, String> colCuentaPassword;
    @FXML
    TableColumn<Cuenta, String> colCuentaNombre;
    @FXML
    TableColumn<Cuenta, String> colCuentaRol;
    @FXML
    TextField txtCrudCuentaUser;
    @FXML
    TextField txtCrudCuentaPass;
    @FXML
    TextField txtCrudCuentaNombre;
    @FXML
    ComboBox<String> CcrudCuentaRol;
    @FXML
    Button btnNuevaCuenta;
    @FXML
    Button btnGuardarCuenta;
    @FXML
    Button btnEliminarCuenta;

    // Getters
    public Label getLblEstadoBD() { return lblEstadoBD; }
    public Label getLblUsuarioSesion() { return lblUsuarioSesion; }
    public Button getBtnCerrarSesion() { return btnCerrarSesion; }

    public VBox getPaneLogin() { return paneLogin; }
    public VBox getPaneInicio() { return paneInicio; }
    public VBox getPaneCatalogo() { return paneCatalogo; }
    public VBox getPanePrestamos() { return panePrestamos; }
    public VBox getPaneDevoluciones() { return paneDevoluciones; }
    public VBox getPaneAccesos() { return paneAccesos; }
    public VBox getPaneUsuarios() { return paneUsuarios; }
    public VBox getPaneCuentas() { return paneCuentas; }

    public TextField getTxtUsuarioLogin() { return txtUsuarioLogin; }
    public PasswordField getTxtPasswordLogin() { return txtPasswordLogin; }
    public Label getLblErrorLogin() { return lblErrorLogin; }
    public Button getBtnIniciarSesion() { return btnIniciarSesion; }

    public TextField getTxtMatriculaInicio() { return txtMatriculaInicio; }
    public Button getBtnDarAccesoInicio() { return btnDarAccesoInicio; }
    public Button getBtnRegistrarSalidaInicio() { return btnRegistrarSalidaInicio; }
    public Button getBtnLimpiarAlumnoInicio() { return btnLimpiarAlumnoInicio; }
    public Label getLblErrorAccesoInicio() { return lblErrorAccesoInicio; }
    public HBox getBoxAlumnoActivo() { return boxAlumnoActivo; }
    public Label getLblAlumnoActivoInfo() { return lblAlumnoActivoInfo; }
    public Label getLblAlumnoActivoSemaforo() { return lblAlumnoActivoSemaforo; }
    public Label getLblPaso2Titulo() { return lblPaso2Titulo; }

    public Button getBtnIrCatalogo() { return btnIrCatalogo; }
    public Button getBtnIrPrestamos() { return btnIrPrestamos; }
    public Button getBtnIrDevoluciones() { return btnIrDevoluciones; }
    public Button getBtnIrAccesos() { return btnIrAccesos; }
    public Button getBtnIrUsuarios() { return btnIrUsuarios; }
    public VBox getCardCuentas() { return cardCuentas; }
    public Button getBtnIrCuentas() { return btnIrCuentas; }

    public Button getBtnVolverCatalogo() { return btnVolverCatalogo; }
    public ComboBox<String> getCcarreraFiltro() { return CcarreraFiltro; }
    public ComboBox<String> getCordenarLibros() { return CordenarLibros; }
    public TextField getTxtBuscarLibro() { return txtBuscarLibro; }
    public Button getBtnBuscarLibro() { return btnBuscarLibro; }
    public Button getBtnApartarSeleccionado() { return btnApartarSeleccionado; }
    public TableView<Libro> getTlibros() { return Tlibros; }
    public TableColumn<Libro, String> getColFolioTarjeta() { return colFolioTarjeta; }
    public TableColumn<Libro, String> getColCodigoBarras() { return colCodigoBarras; }
    public TableColumn<Libro, String> getColTituloLibro() { return colTituloLibro; }
    public TableColumn<Libro, String> getColAutorLibro() { return colAutorLibro; }
    public TableColumn<Libro, String> getColCarreraLibro() { return colCarreraLibro; }
    public TableColumn<Libro, String> getColDeweyLibro() { return colDeweyLibro; }
    public TableColumn<Libro, String> getColEstanteLibro() { return colEstanteLibro; }
    public TableColumn<Libro, String> getColEstadoLibro() { return colEstadoLibro; }
    public TableColumn<Libro, String> getColLectorActual() { return colLectorActual; }
    public TextField getTxtCrudFolio() { return txtCrudFolio; }
    public TextField getTxtCrudCodigo() { return txtCrudCodigo; }
    public TextField getTxtCrudIsbn() { return txtCrudIsbn; }
    public TextField getTxtCrudTitulo() { return txtCrudTitulo; }
    public TextField getTxtCrudAutor() { return txtCrudAutor; }
    public ComboBox<String> getCcrudCarrera() { return CcrudCarrera; }
    public TextField getTxtCrudDewey() { return txtCrudDewey; }
    public TextField getTxtCrudEstante() { return txtCrudEstante; }
    public TextField getTxtCrudPalabras() { return txtCrudPalabras; }
    public Button getBtnNuevoLibro() { return btnNuevoLibro; }
    public Button getBtnGuardarLibro() { return btnGuardarLibro; }
    public Button getBtnEliminarLibro() { return btnEliminarLibro; }
    public TextArea getTxtDetalleLibro() { return txtDetalleLibro; }

    public Button getBtnVolverPrestamos() { return btnVolverPrestamos; }
    public TextField getTxtMatriculaPrestamo() { return txtMatriculaPrestamo; }
    public Button getBtnValidarUsuario() { return btnValidarUsuario; }
    public TextField getTxtCodigoLibroPrestamo() { return txtCodigoLibroPrestamo; }
    public Button getBtnRegistrarPrestamo() { return btnRegistrarPrestamo; }
    public Button getBtnAplicarProrroga() { return btnAplicarProrroga; }
    public Button getBtnDeshacerPrestamo() { return btnDeshacerPrestamo; }
    public Label getLblSemaforoUsuario() { return lblSemaforoUsuario; }
    public TextField getTxtBuscarPrestamo() { return txtBuscarPrestamo; }
    public ComboBox<String> getCordenarPrestamos() { return CordenarPrestamos; }
    public TableView<Prestamo> getTprestamos() { return Tprestamos; }
    public TableColumn<Prestamo, String> getColIdPrestamo() { return colIdPrestamo; }
    public TableColumn<Prestamo, String> getColMatPrestamo() { return colMatPrestamo; }
    public TableColumn<Prestamo, String> getColNomPrestamo() { return colNomPrestamo; }
    public TableColumn<Prestamo, String> getColTarjetaPrestamo() { return colTarjetaPrestamo; }
    public TableColumn<Prestamo, String> getColLibroPrestamo() { return colLibroPrestamo; }
    public TableColumn<Prestamo, String> getColFechaPrestamo() { return colFechaPrestamo; }
    public TableColumn<Prestamo, String> getColFechaLimite() { return colFechaLimite; }
    public TableColumn<Prestamo, String> getColProrrogas() { return colProrrogas; }
    public TableColumn<Prestamo, String> getColEstadoPrestamo() { return colEstadoPrestamo; }
    public Button getBtnExportarTicket() { return btnExportarTicket; }
    public Button getBtnImprimirTicket() { return btnImprimirTicket; }
    public TextArea getTxtTicketPrestamo() { return txtTicketPrestamo; }

    public Button getBtnVolverDevoluciones() { return btnVolverDevoluciones; }
    public TextField getTxtTarjetaDevolucion() { return txtTarjetaDevolucion; }
    public TextField getTxtDiasRetraso() { return txtDiasRetraso; }
    public Button getBtnProcesarDevolucion() { return btnProcesarDevolucion; }
    public Button getBtnCobrarMulta() { return btnCobrarMulta; }
    public Button getBtnCondonarMulta() { return btnCondonarMulta; }
    public Button getBtnCorteCaja() { return btnCorteCaja; }
    public Label getLblInfoDevolucion() { return lblInfoDevolucion; }
    public TableView<Multa> getTmultas() { return Tmultas; }
    public TableColumn<Multa, String> getColIdMulta() { return colIdMulta; }
    public TableColumn<Multa, String> getColPrestamoMulta() { return colPrestamoMulta; }
    public TableColumn<Multa, String> getColMatMulta() { return colMatMulta; }
    public TableColumn<Multa, String> getColNomMulta() { return colNomMulta; }
    public TableColumn<Multa, String> getColMontoMulta() { return colMontoMulta; }
    public TableColumn<Multa, String> getColFechaMulta() { return colFechaMulta; }
    public TableColumn<Multa, String> getColMotivoMulta() { return colMotivoMulta; }
    public TableColumn<Multa, String> getColEstadoMulta() { return colEstadoMulta; }
    public Button getBtnExportarCorte() { return btnExportarCorte; }
    public Button getBtnImprimirCorte() { return btnImprimirCorte; }
    public TextArea getTxtDetalleMultaCorte() { return txtDetalleMultaCorte; }

    public Button getBtnVolverAccesos() { return btnVolverAccesos; }
    public TextField getTxtMatriculaAcceso() { return txtMatriculaAcceso; }
    public ComboBox<String> getCtipoServicio() { return CtipoServicio; }
    public ComboBox<String> getCcomputadora() { return Ccomputadora; }
    public TextField getTxtHorasPc() { return txtHorasPc; }
    public Button getBtnRegistrarAcceso() { return btnRegistrarAcceso; }
    public Button getBtnFinalizarAcceso() { return btnFinalizarAcceso; }
    public ComboBox<String> getCcarreraAcceso() { return CcarreraAcceso; }
    public Button getBtnActualizarCarreraAcceso() { return btnActualizarCarreraAcceso; }
    public TableView<RegistroAcceso> getTaccesos() { return Taccesos; }
    public TableColumn<RegistroAcceso, String> getColIdAcceso() { return colIdAcceso; }
    public TableColumn<RegistroAcceso, String> getColMatAcceso() { return colMatAcceso; }
    public TableColumn<RegistroAcceso, String> getColNomAcceso() { return colNomAcceso; }
    public TableColumn<RegistroAcceso, String> getColCarreraAcceso() { return colCarreraAcceso; }
    public TableColumn<RegistroAcceso, String> getColServicioAcceso() { return colServicioAcceso; }
    public TableColumn<RegistroAcceso, String> getColPcAcceso() { return colPcAcceso; }
    public TableColumn<RegistroAcceso, String> getColHorasAcceso() { return colHorasAcceso; }
    public TableColumn<RegistroAcceso, String> getColEntradaAcceso() { return colEntradaAcceso; }
    public TableColumn<RegistroAcceso, String> getColSalidaAcceso() { return colSalidaAcceso; }
    public TableColumn<RegistroAcceso, String> getColEstadoAcceso() { return colEstadoAcceso; }

    public Button getBtnVolverUsuarios() { return btnVolverUsuarios; }
    public TextField getTxtBuscarUsuario() { return txtBuscarUsuario; }
    public ComboBox<String> getCordenarUsuarios() { return CordenarUsuarios; }
    public Button getBtnEmitirConstancia() { return btnEmitirConstancia; }
    public Button getBtnReporteEstadisticas() { return btnReporteEstadisticas; }
    public TableView<Usuario> getTusuarios() { return Tusuarios; }
    public TableColumn<Usuario, String> getColMatUsuario() { return colMatUsuario; }
    public TableColumn<Usuario, String> getColNomUsuario() { return colNomUsuario; }
    public TableColumn<Usuario, String> getColTipoUsuario() { return colTipoUsuario; }
    public TableColumn<Usuario, String> getColCarreraUsuario() { return colCarreraUsuario; }
    public TableColumn<Usuario, String> getColCorreoUsuario() { return colCorreoUsuario; }
    public TableColumn<Usuario, String> getColPrestamosUsuario() { return colPrestamosUsuario; }
    public TableColumn<Usuario, String> getColLimiteUsuario() { return colLimiteUsuario; }
    public TableColumn<Usuario, String> getColAdeudoUsuario() { return colAdeudoUsuario; }
    public TableColumn<Usuario, String> getColSemaforoUsuario() { return colSemaforoUsuario; }
    public TextField getTxtCrudMatricula() { return txtCrudMatricula; }
    public TextField getTxtCrudNombre() { return txtCrudNombre; }
    public ComboBox<String> getCcrudTipoUsuario() { return CcrudTipoUsuario; }
    public ComboBox<String> getCcrudCarreraUsuario() { return CcrudCarreraUsuario; }
    public TextField getTxtCrudCorreo() { return txtCrudCorreo; }
    public Button getBtnNuevoUsuario() { return btnNuevoUsuario; }
    public Button getBtnGuardarUsuario() { return btnGuardarUsuario; }
    public Button getBtnEliminarUsuario() { return btnEliminarUsuario; }
    public Button getBtnExportarReporte() { return btnExportarReporte; }
    public Button getBtnImprimirReporte() { return btnImprimirReporte; }
    public TextArea getTxtReporteUsuario() { return txtReporteUsuario; }

    public Button getBtnVolverCuentas() { return btnVolverCuentas; }
    public TextField getTxtBuscarCuenta() { return txtBuscarCuenta; }
    public ComboBox<String> getCordenarCuentas() { return CordenarCuentas; }
    public TableView<Cuenta> getTcuentas() { return Tcuentas; }
    public TableColumn<Cuenta, String> getColCuentaUsuario() { return colCuentaUsuario; }
    public TableColumn<Cuenta, String> getColCuentaPassword() { return colCuentaPassword; }
    public TableColumn<Cuenta, String> getColCuentaNombre() { return colCuentaNombre; }
    public TableColumn<Cuenta, String> getColCuentaRol() { return colCuentaRol; }
    public TextField getTxtCrudCuentaUser() { return txtCrudCuentaUser; }
    public TextField getTxtCrudCuentaPass() { return txtCrudCuentaPass; }
    public TextField getTxtCrudCuentaNombre() { return txtCrudCuentaNombre; }
    public ComboBox<String> getCcrudCuentaRol() { return CcrudCuentaRol; }
    public Button getBtnNuevaCuenta() { return btnNuevaCuenta; }
    public Button getBtnGuardarCuenta() { return btnGuardarCuenta; }
    public Button getBtnEliminarCuenta() { return btnEliminarCuenta; }
}
