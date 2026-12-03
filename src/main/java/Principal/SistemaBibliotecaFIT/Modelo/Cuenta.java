package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class Cuenta {
    private String usuario;
    private String password;
    private String nombre;
    private String rol;

    public Cuenta(String usuario, String password, String nombre, String rol) {
        super();
        this.usuario = usuario;
        this.password = password;
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    @Override
    public int hashCode() {
        return Objects.hash(usuario);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cuenta other = (Cuenta) obj;
        return Objects.equals(usuario, other.usuario);
    }

    @Override
    public String toString() {
        return usuario + " - " + nombre + " (" + rol + ")";
    }
}
