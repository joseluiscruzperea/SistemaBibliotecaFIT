package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class Prestamo {
    private String idPrestamo;
    private String matricula;
    private String nombreUsuario;
    private String folioTarjeta;
    private String tituloLibro;
    private String fechaPrestamo;
    private String fechaLimite;
    private String prorrogas;
    private String estado;

    public Prestamo(String idPrestamo, String matricula, String nombreUsuario, String folioTarjeta,
            String tituloLibro, String fechaPrestamo, String fechaLimite, String prorrogas, String estado) {
        super();
        this.idPrestamo = idPrestamo;
        this.matricula = matricula;
        this.nombreUsuario = nombreUsuario;
        this.folioTarjeta = folioTarjeta;
        this.tituloLibro = tituloLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
        this.prorrogas = prorrogas;
        this.estado = estado;
    }

    public String getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(String idPrestamo) { this.idPrestamo = idPrestamo; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getFolioTarjeta() { return folioTarjeta; }
    public void setFolioTarjeta(String folioTarjeta) { this.folioTarjeta = folioTarjeta; }

    public String getTituloLibro() { return tituloLibro; }
    public void setTituloLibro(String tituloLibro) { this.tituloLibro = tituloLibro; }

    public String getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(String fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public String getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(String fechaLimite) { this.fechaLimite = fechaLimite; }

    public String getProrrogas() { return prorrogas; }
    public void setProrrogas(String prorrogas) { this.prorrogas = prorrogas; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public int hashCode() {
        return Objects.hash(idPrestamo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Prestamo other = (Prestamo) obj;
        return Objects.equals(idPrestamo, other.idPrestamo);
    }

    @Override
    public String toString() {
        return idPrestamo + " - " + tituloLibro + " (" + nombreUsuario + ")";
    }
}
