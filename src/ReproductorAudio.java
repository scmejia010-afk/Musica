import java.io.*;
import javax.swing.*;

public class ReproductorAudio {
    private static Player reproductor;

    public static void detener() {
        if (reproductor != null) {
            reproductor.clone();
            reproductor = null;
        }
    }

    public static void reproducir(String archivo) {
        detener();
        try {
            FileInputStream fis = new FileInputStream(archivo);
            BufferedInputStream bis = new BufferedInputStream(fis);
            reproductor = new Player();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

        new Thread(() -> {
            try {
                reproductor.play();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error de reproducción: " + e.getMessage());
            }
        }).start();
    }
}
