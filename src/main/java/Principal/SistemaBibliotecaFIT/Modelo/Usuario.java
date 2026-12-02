package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class Usuario {
    private String matricula;
    private String nombre;
    private String tipo;
    private String carrera;
    private String correo;
    private String prestamosActivos;
    private String limiteLibros;
    private String adeudo;
    private String semaforo;

    public Usuario(String matricula, String nombre, String tipo, String carrera, String correo,
            String prestamosActivos, String limiteLibros, String adeudo, String semaforo) {
        super();
        this.matricula = matricula;
        this.nombre = nombre;
        this.tipo = tipo;
        this.carrera = carrera;
        this.correo = correo;
        this.prestamosActivos = prestamosActivos;
        this.limiteLibros = limiteLibros;
        this.adeudo = adeudo;
        this.semaforo = semaforo;
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPrestamosActivos() { return prestamosActivos; }
    public void setPrestamosActivos(String prestamosActivos) { this.prestamosActivos = prestamosActivos; }

    public String getLimiteLibros() { return limiteLibros; }
    public void setLimiteLibros(String limiteLibros) { this.limiteLibros = limiteLibros; }

    public String getAdeudo() { return adeudo; }
    public void setAdeudo(String adeudo) { this.adeudo = adeudo; }

    public String getSemaforo() { return semaforo; }
    public void setSemaforo(String semaforo) { this.semaforo = semaforo; }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Usuario other = (Usuario) obj;
        return Objects.equals(matricula, other.matricula);
    }

    @Override
    public String toString() {
        return matricula + " - " + nombre;
    }
}
