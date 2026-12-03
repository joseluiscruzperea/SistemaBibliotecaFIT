package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class RegistroAcceso {
    private String idAcceso;
    private String matricula;
    private String nombreUsuario;
    private String carrera;
    private String tipoServicio;
    private String computadora;
    private String horas;
    private String fechaHoraEntrada;
    private String estado;
    private String fechaHoraSalida;

    public RegistroAcceso(String idAcceso, String matricula, String nombreUsuario, String carrera,
            String tipoServicio, String computadora, String horas, String fechaHoraEntrada, String estado) {
        this(idAcceso, matricula, nombreUsuario, carrera, tipoServicio, computadora, horas, fechaHoraEntrada, estado, "En curso");
    }

    public RegistroAcceso(String idAcceso, String matricula, String nombreUsuario, String carrera,
            String tipoServicio, String computadora, String horas, String fechaHoraEntrada, String estado,
            String fechaHoraSalida) {
        super();
        this.idAcceso = idAcceso;
        this.matricula = matricula;
        this.nombreUsuario = nombreUsuario;
        this.carrera = carrera;
        this.tipoServicio = tipoServicio;
        this.computadora = computadora;
        this.horas = horas;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.estado = estado;
        this.fechaHoraSalida = (fechaHoraSalida == null || fechaHoraSalida.isEmpty()) ? "En curso" : fechaHoraSalida;
    }

    public String getIdAcceso() { return idAcceso; }
    public void setIdAcceso(String idAcceso) { this.idAcceso = idAcceso; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    public String getComputadora() { return computadora; }
    public void setComputadora(String computadora) { this.computadora = computadora; }

    public String getHoras() { return horas; }
    public void setHoras(String horas) { this.horas = horas; }

    public String getFechaHoraEntrada() { return fechaHoraEntrada; }
    public void setFechaHoraEntrada(String fechaHoraEntrada) { this.fechaHoraEntrada = fechaHoraEntrada; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaHoraSalida() { return fechaHoraSalida; }
    public void setFechaHoraSalida(String fechaHoraSalida) { this.fechaHoraSalida = fechaHoraSalida; }

    @Override
    public int hashCode() {
        return Objects.hash(idAcceso);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        RegistroAcceso other = (RegistroAcceso) obj;
        return Objects.equals(idAcceso, other.idAcceso);
    }

    @Override
    public String toString() {
        return idAcceso + " - " + nombreUsuario + " (" + tipoServicio + ")";
    }
}
