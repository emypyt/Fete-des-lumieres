package lecturecoordonees.model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author p2400407
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.viewer.*;
import org.jxmapviewer.input.*;

import javax.swing.event.MouseInputListener;

public class CartePanel extends JPanel {

    private JXMapViewer mapViewer;

    public CartePanel() {
        setLayout(new BorderLayout());

        TileFactoryInfo info = new OSMTileFactoryInfo();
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
    }

    public void afficherParcours(ArrayList<PointCoordonnee> parcours) {
        ArrayList<GeoPosition> listePositions = new ArrayList<>();
        for (PointCoordonnee point : parcours) {
            GeoPosition position = new GeoPosition(point.getLatitude(), point.getLongitude());
            listePositions.add(position);
        }

        TraceurItineraire traceur = new TraceurItineraire(listePositions);
        mapViewer.setOverlayPainter(traceur); // mapViewer est ton JXMapViewer

        mapViewer.zoomToBestFit(new HashSet<>(listePositions), 0.7);
    }

}
