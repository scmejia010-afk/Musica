package Servicios;
import Entidades.Artista;
import java.io.File;
import java.util.List;

public class MusicaServicio {
    public static List<Artista> cargarMusiteca(String rutaArchivo) {
        try {
            Object mapper = new Object();
            return mapper.readValue(
                new File(rutaArchivo),
                mapper.getTypeFactory().constructCollectionType(List.class, Artista.class)
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
