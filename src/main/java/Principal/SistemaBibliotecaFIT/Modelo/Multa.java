package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class Multa {
    private String idMulta;
    private String idPrestamo;
    private String matricula;
    private String nombreUsuario;
    private String monto;
    private String fecha;
    private String motivo;
    private String estado;

    public Multa(String idMulta, String idPrestamo, String matricula, String nombreUsuario,
            String monto, String fecha, String motivo, String estado) {
        super();
        this.idMulta = idMulta;
        this.idPrestamo = idPrestamo;
        this.matricula = matricula;
        this.nombreUsuario = nombreUsuario;
        this.monto = monto;
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
    }

    public String getIdMulta() { return idMulta; }
    public void setIdMulta(String idMulta) { this.idMulta = idMulta; }

    public String getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(String idPrestamo) { this.idPrestamo = idPrestamo; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getMonto() { return monto; }
    public void setMonto(String monto) { this.monto = monto; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public int hashCode() {
        return Objects.hash(idMulta);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Multa other = (Multa) obj;
        return Objects.equals(idMulta, other.idMulta);
    }

    @Override
    public String toString() {
        return idMulta + " - $" + monto + " (" + nombreUsuario + ")";
    }
}
