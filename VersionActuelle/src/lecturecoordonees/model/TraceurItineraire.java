/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.viewer.GeoPosition;

/**
 *
 * @author jorda
 */
public class TraceurItineraire implements Painter<JXMapViewer> {

    private final List<GeoPosition> positions;

    public TraceurItineraire(List<GeoPosition> positions) {
        this.positions = positions;
    }

    @Override
    public void paint(Graphics2D g2d, JXMapViewer carte, int largeur, int hauteur) {
        Graphics2D g = (Graphics2D) g2d.create();

        // Récupération des coordonnées du viewport (la zone visible)
        Rectangle viewport = carte.getViewportBounds();

        // Conversion des positions géographiques en coordonnées pixels relatives au viewport
        List<Point2D> listePixels = new ArrayList<>();
        for (GeoPosition position : positions) {
            Point2D ptPixel = carte.getTileFactory().geoToPixel(position, carte.getZoom());
            // Soustraction du coin supérieur gauche du viewport pour rester dans la zone visible
            ptPixel.setLocation(ptPixel.getX() - viewport.getX(), ptPixel.getY() - viewport.getY());
            listePixels.add(ptPixel);
        }

        // Dessin du tracé et des points
        g.setStroke(new BasicStroke(3));

        for (int i = 0; i < listePixels.size() - 1; i++) {
            Point2D p1 = listePixels.get(i);
            Point2D p2 = listePixels.get(i + 1);

            // Tracer les cercles bleus aux points
            g.setColor(Color.BLUE);
            g.fillOval((int) p1.getX() - 5, (int) p1.getY() - 5, 10, 10);
            g.fillOval((int) p2.getX() - 5, (int) p2.getY() - 5, 10, 10);

            // Tracer la ligne rouge entre les points
            g.setColor(Color.RED);
            g.draw(new Line2D.Double(p1, p2));
        }

        g.dispose();
    }
}
