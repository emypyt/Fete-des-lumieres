package lecturecoordonees.vue.composants;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author leiaquilichini
 * @author jordanamouyal

 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashSet;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.viewer.*;
import org.jxmapviewer.input.*;
import org.jxmapviewer.painter.Painter;
import javax.swing.event.MouseInputListener;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;
import org.jxmapviewer.painter.CompoundPainter;

public class CarteGeo extends JPanel {

    private ArrayList<GeoPosition> pointsAjoutes = new ArrayList<>();
    private JXMapViewer mapViewer;

    private Painter<JXMapViewer> painterTrajet;     // itinéraire
    private Painter<JXMapViewer> painterPoints;     // les ronds rouges (les points de l'itinéraire)
    private JLabel labelCoordonnees; //Label pour actualiser les coordonnés
    private CompoundPainter<JXMapViewer> painterComposé;

    public CarteGeo(JLabel labelCoordonnees) {
        setLayout(new BorderLayout());
        this.labelCoordonnees = labelCoordonnees;
        TileFactoryInfo info = new OSMTileFactoryInfoHTTPS();
        DefaultTileFactory tileFactory = new DefaultTileFactory(info);
        mapViewer = new JXMapViewer();
        mapViewer.setTileFactory(tileFactory);

        //à changer en fonction des lieux de la liste
        GeoPosition lyon = new GeoPosition(45.75, 4.85);
        mapViewer.setZoom(5);
        mapViewer.setAddressLocation(lyon);

        int width = Toolkit.getDefaultToolkit().getScreenSize().width;
        int height = Toolkit.getDefaultToolkit().getScreenSize().height;
        mapViewer.setPreferredSize(new Dimension(width - 300, height));

        mapViewer.addMouseWheelListener(new ZoomMouseWheelListenerCenter(mapViewer));
        MouseInputListener mil = new PanMouseInputListener(mapViewer);
        mapViewer.addMouseListener(mil);
        mapViewer.addMouseMotionListener(mil);
        mapViewer.addMouseListener(new CenterMapListener(mapViewer));

        Dimension buttonSize = new Dimension(50, 50);

        JButton zoomInButton = new JButton("+");
        zoomInButton.setFocusable(false);
        zoomInButton.setPreferredSize(buttonSize);
        zoomInButton.addActionListener(e -> {
            int zoom = mapViewer.getZoom();
            if (zoom > 1) {
                mapViewer.setZoom(zoom - 1);
            }
        });

        JButton zoomOutButton = new JButton("–");
        zoomOutButton.setFocusable(false);
        zoomOutButton.setPreferredSize(buttonSize);
        zoomOutButton.addActionListener(e -> {
            int zoom = mapViewer.getZoom();
            if (zoom < 19) {
                mapViewer.setZoom(zoom + 1);
            }
        });

        JPanel zoomPanel = new JPanel();
        zoomPanel.setLayout(new BoxLayout(zoomPanel, BoxLayout.Y_AXIS));
        zoomPanel.setOpaque(false);
        zoomPanel.add(zoomInButton);
        zoomPanel.add(zoomOutButton);

        JPanel bottomRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 10));
        bottomRightPanel.setOpaque(false);
        bottomRightPanel.add(zoomPanel);

        mapViewer.setLayout(new BorderLayout());
        mapViewer.add(bottomRightPanel, BorderLayout.SOUTH);
        add(mapViewer, BorderLayout.CENTER);

        //Listener pour ajouter un point lorsqu'on clique sur la carte
        mapViewer.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Seulement clic droit pour ajouter un point
                if (SwingUtilities.isRightMouseButton(e)) {
                    Point pointClique = e.getPoint();
                    GeoPosition pos = mapViewer.convertPointToGeoPosition(pointClique);

                    int nouvIndice = LectureCoordonnees.GetListe().size() + 1;
                    PointCoordonnee nouveau = new PointCoordonnee(nouvIndice, pos.getLatitude(), pos.getLongitude());

                    GestionnaireDistances.ajouterPointEtMettreAJour(nouveau);
                    // Ajoute à la liste graphique
                    pointsAjoutes.add(pos);
                    afficherPoints();
                    repaint();

                }
            }
        });

        //Listner pour mettre à jour les coordonnés du jlabel en fonction de la position de la souris sur la carte
        mapViewer.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                GeoPosition geo = mapViewer.convertPointToGeoPosition(e.getPoint());
                labelCoordonnees.setText(String.format("lat : %.5f, long : %.5f", geo.getLatitude(), geo.getLongitude()));

            }
        });
    }

    /**
     * Affiche un parcours sur la carte à partir d'une liste de points.
     *
     * Cette méthode convertit chaque point du parcours en une position
     * géographique compréhensible par JXMapViewer, puis crée un itinéraire
     * graphique pour les relier. Le tracé est stocké dans le painter de
     * l'itinéraire, et les éléments d'affichage existants (comme les points
     * ajoutés à la volée) sont conservés grâce à l'appel à
     * reconstruireOverlay().
     *
     * Enfin, la carte est automatiquement recentrée et zoomée pour englober
     * l'ensemble du parcours affiché.
     *
     * @param parcours liste de points représentant l'ordre du parcours à tracer
     */
    public void afficherParcours(ArrayList<PointCoordonnee> parcours) {
        // Création d'une liste de GeoPosition uniquement pour le zoom
        HashSet<GeoPosition> geoPourZoom = new HashSet<>();
        for (PointCoordonnee point : parcours) {
            geoPourZoom.add(new GeoPosition(point.getLatitude(), point.getLongitude()));
        }

        // Le peintre utilise directement les objets PointCoordonnee pour accéder à l'indice
        painterTrajet = new TraceurItineraire(parcours);

        // Reconstruit l'overlay combiné (trajet + points ajoutés)
        reconstruireOverlay();

        // Fait un zoom automatique centré sur l’ensemble du parcours
        mapViewer.zoomToBestFit(geoPourZoom, 0.7);
    }

    /**
     * Met à jour l'affichage des points ajoutés dynamiquement sur la carte.
     *
     * Cette méthode crée un peintre chargé de dessiner les points rouges
     * correspondant aux positions ajoutées à la volée par l'utilisateur. Elle
     * met ensuite à jour le système de superposition graphique de la carte pour
     * y inclure ces points (via reconstruireOverlay), tout en conservant les
     * éventuels tracés existants (itinéraires).
     *
     * Elle doit être appelée à chaque ajout de point afin que celui-ci soit
     * immédiatement visible à l'écran.
     */
    private void afficherPoints() {
        Painter<JXMapViewer> painter = new Painter<JXMapViewer>() {
            @Override
            public void paint(Graphics2D g, JXMapViewer map, int w, int h) {
                g = (Graphics2D) g.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Rectangle viewport = map.getViewportBounds();

                for (GeoPosition pos : pointsAjoutes) {
                    Point2D pt = map.getTileFactory().geoToPixel(pos, map.getZoom());
                    int x = (int) (pt.getX() - viewport.getX());
                    int y = (int) (pt.getY() - viewport.getY());

                    g.setColor(Color.RED);
                    g.fillOval(x - 5, y - 5, 10, 10);
                }

                g.dispose();
            }
        };

        painterPoints = construirePeintrePoints(); // Met à jour le peintre des points
        reconstruireOverlay();
    }

    /**
     * Construit un peintre qui dessine les points ajoutés en rouge sur la
     * carte.
     *
     * @return un Painter<JXMapViewer> qui dessine des cercles rouges pour
     * chaque point ajouté
     */
    private Painter<JXMapViewer> construirePeintrePoints() {
        return new Painter<JXMapViewer>() {
            @Override
            public void paint(Graphics2D g, JXMapViewer carte, int largeur, int hauteur) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Récupère la partie visible de la carte
                Rectangle zoneVisible = carte.getViewportBounds();

                // Pour chaque point ajouté
                for (GeoPosition position : pointsAjoutes) {
                    // Conversion en coordonnées pixels
                    Point2D pointPixel = carte.getTileFactory().geoToPixel(position, carte.getZoom());
                    int x = (int) (pointPixel.getX() - zoneVisible.getX());
                    int y = (int) (pointPixel.getY() - zoneVisible.getY());

                    // Dessin d'un petit cercle rouge
                    g2.setColor(Color.RED);
                    g2.fillOval(x - 5, y - 5, 10, 10);
                }

                g2.dispose(); // Nettoyage
            }
        };
    }

    /**
     * Met à jour les éléments graphiques affichés sur la carte.
     *
     * Cette méthode regroupe les différents peintres graphiques (itinéraire et
     * points) dans un objet CompoundPainter, puis applique cet ensemble à la
     * carte (mapViewer).
     *
     * Elle garantit que tous les éléments visuels (tracé du parcours et points
     * ajoutés) sont correctement affichés simultanément sans perte
     * d'information graphique.
     *
     * Appeler cette méthode après toute modification de l'affichage (nouveau
     * tracé ou ajout de points).
     */
    private void reconstruireOverlay() {
        ArrayList<Painter<JXMapViewer>> couche = new ArrayList<>();
        if (painterTrajet != null) {
            couche.add(painterTrajet);
        }
        if (painterPoints != null) {
            couche.add(painterPoints);
        }

        painterComposé = new CompoundPainter<>(couche);
        mapViewer.setOverlayPainter(painterComposé);
        mapViewer.repaint();
    }
    
    public class OSMTileFactoryInfoHTTPS extends TileFactoryInfo
    {
        private static final int max = 19;

        /**
         * Default constructor
         */
        public OSMTileFactoryInfoHTTPS()
        {
            super("OpenStreetMap",
                    1, max - 2, max,
                    256, true, true,                     // tile size is 256 and x/y orientation is normal
                    "https://tile.openstreetmap.org",
                    "x", "y", "z");                        // 5/15/10.png
        }

        @Override
        public String getTileUrl(int x, int y, int zoom)
        {
            zoom = max - zoom;
            String url = this.baseURL + "/" + zoom + "/" + x + "/" + y + ".png";
            return url;
        }

    }

}


