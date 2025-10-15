package Entidades;
import java.util.List;

public class Artista {
    private String nombre;
    private String genero;
    private String pais;
    private String imagen;
    private List<Album> albumes;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public List<Album> getAlbumes() { return albumes; }
    public void setAlbumes(List<Album> albumes) { this.albumes = albumes; }
}