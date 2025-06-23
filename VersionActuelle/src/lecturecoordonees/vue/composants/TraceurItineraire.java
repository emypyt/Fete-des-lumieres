package lecturecoordonees.vue.composants;

/**
 *
 * @author jordanamouyal
 */

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import lecturecoordonees.model.PointCoordonnee;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.viewer.GeoPosition;

/**
 * Peintre personnalisé pour tracer un itinéraire et afficher les indices des
 * points.
 */
public class TraceurItineraire implements Painter<JXMapViewer> {

    private final List<PointCoordonnee> points; // On stocke les objets complets pour avoir accès à l'indice

    public TraceurItineraire(List<PointCoordonnee> points) {
        this.points = points;
    }

    @Override
    public void paint(Graphics2D g2d, JXMapViewer carte, int largeur, int hauteur) {
        Graphics2D g = (Graphics2D) g2d.create();
        g.setStroke(new BasicStroke(3));
        g.setColor(Color.RED);

        Rectangle viewport = carte.getViewportBounds();
        List<Point2D> listePixels = new ArrayList<>();

        // Conversion en coordonnée pixel
        for (PointCoordonnee p : points) {

            double lat = PointCoordonnee.GeoVersDecimal(p.getLatitude());
            double lon = PointCoordonnee.GeoVersDecimal(p.getLongitude());
            GeoPosition geo = new GeoPosition(lat, lon);
            Point2D pixel = carte.getTileFactory().geoToPixel(geo, carte.getZoom());
            pixel.setLocation(pixel.getX() - viewport.getX(), pixel.getY() - viewport.getY());
            listePixels.add(pixel);
        }

        // Dessin des traits et des points + indices
        for (int i = 0; i < listePixels.size(); i++) {
            Point2D pt = listePixels.get(i);
            int x = (int) pt.getX();
            int y = (int) pt.getY();

            // Cercle
            // les points géographiques sont rangé dans l'ordre graphique et le dernier point est colorié en noir (on le voit que si on l'agrandit)
            if (i == 0) {
                g.setColor(Color.BLACK); // Premier point en noir
                g.fillOval(x - 5, y - 5, 10, 10);
            } else {
                g.setColor(Color.BLUE);  // Les autres en bleu
                g.fillOval(x - 5, y - 5, 10, 10);
            }

            // Indice du point (venant de pointCoordonnee)
            g.setColor(Color.BLACK);
            int indice = points.get(i).getIndice();
            g.drawString(String.valueOf(indice), x - 4, y - 7);

            // Ligne avec le suivant
            if (i < listePixels.size() - 1) {
                Point2D suivant = listePixels.get(i + 1);
                g.setColor(Color.RED);
                g.draw(new Line2D.Double(pt, suivant));
            }
        }

        g.dispose();
    }

}
