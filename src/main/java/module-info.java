module Principal.SistemaBibliotecaFIT 
{
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires transitive javafx.graphics;
    requires transitive javafx.base;
    requires transitive java.sql;
    requires ucanaccess;
    requires org.slf4j;
    exports Principal.SistemaBibliotecaFIT;
    opens Principal.SistemaBibliotecaFIT to javafx.fxml, javafx.graphics;
    opens Principal.SistemaBibliotecaFIT.Controlador to javafx.fxml, javafx.graphics;
    opens Principal.SistemaBibliotecaFIT.Modelo to javafx.base;
}
