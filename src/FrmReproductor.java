import Entidades.*;
import Servicios.MusicaServicio;
import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class FrmReproductor extends JFrame {

    private JTree arbol;
    private JLabel lblImagen;
    private JButton btnPlay, btnStop;
    private List<Artista> artistas;
    private DefaultMutableTreeNode nodoRaiz;

    public FrmReproductor() {
        setTitle("🎧 Musiteca - Reproductor de Música");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        nodoRaiz = new DefaultMutableTreeNode("Musiteca");
        arbol = new JTree(nodoRaiz);
        JScrollPane scroll = new JScrollPane(arbol);

        lblImagen = new JLabel("", SwingConstants.CENTER);

        btnPlay = new JButton(new ImageIcon("src/Iconos/play.png"));
        btnStop = new JButton(new ImageIcon("src/Iconos/stop.png"));

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnPlay);
        panelBotones.add(btnStop);

        JSplitPane panel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, lblImagen);
        add(panel, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatos();

        btnPlay.addActionListener(e -> reproducirCancion());
        btnStop.addActionListener(e -> ReproductorAudio.detener());
        arbol.addTreeSelectionListener(e -> mostrarImagen());
    }

    private void cargarDatos() {
        artistas = MusicaServicio.cargarMusiteca("src/Datos/Musiteca.json");
        for (Artista artista : artistas) {
            DefaultMutableTreeNode nodoArtista = new DefaultMutableTreeNode(artista.getNombre());
            for (Album album : artista.getAlbumes()) {
                DefaultMutableTreeNode nodoAlbum = new DefaultMutableTreeNode(album.getTitulo());
                for (Cancion cancion : album.getCanciones()) {
                    nodoAlbum.add(new DefaultMutableTreeNode(cancion.getTitulo()));
                }
                nodoArtista.add(nodoAlbum);
            }
            nodoRaiz.add(nodoArtista);
        }
        ((DefaultTreeModel) arbol.getModel()).reload();
    }

    private void mostrarImagen() {
        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
        if (nodo == null) return;

        for (Artista a : artistas) {
            if (a.getNombre().equals(nodo.toString())) {
                File img = new File("src/Fotos/" + a.getImagen());
                if (img.exists())
                    lblImagen.setIcon(new ImageIcon(img.getPath()));
                else
                    lblImagen.setIcon(null);
            }
        }
    }

    private void reproducirCancion() {
        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
        if (nodo == null) return;

        for (Artista a : artistas) {
            for (Album al : a.getAlbumes()) {
                for (Cancion c : al.getCanciones()) {
                    if (c.getTitulo().equals(nodo.toString())) {
                        String ruta = "src/Canciones/" + c.getArchivo();
                        ReproductorAudio.reproducir(ruta);
                    }
                }
            }
        }
    }
}
