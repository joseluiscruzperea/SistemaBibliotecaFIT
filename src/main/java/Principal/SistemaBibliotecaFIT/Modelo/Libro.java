package Principal.SistemaBibliotecaFIT.Modelo;

import java.util.Objects;

public class Libro {
    private String folioTarjeta;
    private String codigoBarras;
    private String isbn;
    private String titulo;
    private String autor;
    private String carrera;
    private String clasificacionDewey;
    private String palabrasClave;
    private String ubicacionEstante;
    private String estado;
    private String lectorActual;

    public Libro(String folioTarjeta, String codigoBarras, String isbn, String titulo, String autor,
            String carrera, String clasificacionDewey, String palabrasClave,
            String ubicacionEstante, String estado, String lectorActual) {
        super();
        this.folioTarjeta = folioTarjeta;
        this.codigoBarras = codigoBarras;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.carrera = carrera;
        this.clasificacionDewey = clasificacionDewey;
        this.palabrasClave = palabrasClave;
        this.ubicacionEstante = ubicacionEstante;
        this.estado = estado;
        this.lectorActual = lectorActual;
    }

    public String getFolioTarjeta() { return folioTarjeta; }
    public void setFolioTarjeta(String folioTarjeta) { this.folioTarjeta = folioTarjeta; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public String getClasificacionDewey() { return clasificacionDewey; }
    public void setClasificacionDewey(String clasificacionDewey) { this.clasificacionDewey = clasificacionDewey; }

    public String getPalabrasClave() { return palabrasClave; }
    public void setPalabrasClave(String palabrasClave) { this.palabrasClave = palabrasClave; }

    public String getUbicacionEstante() { return ubicacionEstante; }
    public void setUbicacionEstante(String ubicacionEstante) { this.ubicacionEstante = ubicacionEstante; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getLectorActual() { return lectorActual; }
    public void setLectorActual(String lectorActual) { this.lectorActual = lectorActual; }

    @Override
    public int hashCode() {
        return Objects.hash(folioTarjeta);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Libro other = (Libro) obj;
        return Objects.equals(folioTarjeta, other.folioTarjeta);
    }

    @Override
    public String toString() {
        return folioTarjeta + " - " + titulo + " (" + estado + ")";
    }
}
