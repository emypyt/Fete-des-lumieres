/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue.composants;

import lecturecoordonees.model.PointCoordonnee;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
//import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 * Cette classe crée un composant qui affiche un parcours avec des points
 * reliés entre eux
 *
 *
 * @author leiaquilichini
 * @author jordanamouyal
 */
public class CarteEuc extends JComponent {

    private ArrayList<PointCoordonnee> listeOriginale;
    private ArrayList<PointCoordonnee> listeParcours;
    private ArrayList<PointCoordonnee> listeEchelle;
    private ArrayList<PointCoordonnee> pointsAjoutesManuellement = new ArrayList<>();
    private static final int MARGE_PIXELS = 40;
    private double coeff;
    private JLabel labelCoordonnees;

    public CarteEuc(ArrayList<PointCoordonnee> liste, ArrayList<PointCoordonnee> parcours, JLabel label) {
        this.listeOriginale = liste;
        this.listeParcours = parcours;

        this.listeEchelle = new ArrayList<>();
        this.labelCoordonnees = label;

        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension max = max_xy(liste);

        double coeffLargeur = ((double) ecran.width * 0.8 - 2 * MARGE_PIXELS)/ max.width;  // on garde une marge de 20%
        double coeffHauteur = ((double) ecran.height * 0.8- 2 * MARGE_PIXELS )/ max.height;

        coeff = Math.min(coeffLargeur, coeffHauteur);
        
        for (PointCoordonnee p : listeParcours) {
            int indice = p.getIndice();
            double x = p.getLatitude() * coeff + MARGE_PIXELS;
            double y = p.getLongitude() * coeff + MARGE_PIXELS;
            listeEchelle.add(new PointCoordonnee(indice, x, y));
        }

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    int x = e.getX();
                    int y = e.getY();

                    // conversion écran en coordonnées (en divisant par le coefficient)
                    double xOriginal = x / coeff;
                    double yOriginal = y / coeff;

                    int nouvelIndice = listeOriginale.size() + 1;
                    PointCoordonnee nouveau = new PointCoordonnee(nouvelIndice, xOriginal, yOriginal);

                    // Ajout à la liste des points ajoutés manuellement
                    pointsAjoutesManuellement.add(new PointCoordonnee(nouvelIndice, x, y));
                    // Ajout dans la matrice de distances

                    lecturecoordonees.algo.GestionnaireDistances.ajouterPointEtMettreAJour(nouveau);

                    repaint();

                }
            }
        });
        
        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                double x = (e.getX() - MARGE_PIXELS) / coeff;
                double y = (e.getY() - MARGE_PIXELS) / coeff;
                String coord = String.format("x : %.2f, y : %.2f", x, y);
                labelCoordonnees.setText(coord); // ou coordonneesTextArea.setText(coord);
            }
        });

        

        // Récupère la taille de l'ecran
        Dimension tailleEcran = Toolkit.getDefaultToolkit().getScreenSize();

        // Définit un facteur de mise à l’echelle (ex: 80% de la taille de l'ecran)
        double facteurEchelle = 0.8;

        // Calcule les dimensions à utiliser pour le composant
        int largeurComposant = (int) (tailleEcran.width * facteurEchelle + MARGE_PIXELS * 2);
        int hauteurComposant = (int) (tailleEcran.height * facteurEchelle + MARGE_PIXELS * 2);

        // Applique la taille calculée comme taille préférée
        this.setPreferredSize(new Dimension(largeurComposant, hauteurComposant));
    }

    public ArrayList<PointCoordonnee> GetListeOriginale() {
        return listeOriginale;
    }

    public ArrayList<PointCoordonnee> GetListeEchelle() {
        return listeEchelle;
    }

    public ArrayList<PointCoordonnee> GetListeParcours() {
        return listeParcours;
    }

    public void setListeParcours(ArrayList<PointCoordonnee> parcours) {
        listeParcours = parcours;
    }

    /**
     * Redéfinit le rendu du composant en tracant les cercles rouges/noirs, les
     * indices des points et les lignes bleues entre eux.
     *
     * @param g objet graphique
     */
    @Override
    protected void paintComponent(Graphics g) {
        int diametre_cercle = 10;
        int rayon = diametre_cercle / 2;

        for (int i = 0; i < listeEchelle.size(); i++) {
            PointCoordonnee p = listeEchelle.get(i);
            int x = (int) p.getLatitude();
            int y = (int) p.getLongitude();

            //point
            g.setColor(Color.RED);
            if ((i == listeEchelle.size() - 1) || (i == 0)) { //Le point de départ et d'arrivé est colorié en noir pour plus de clarté
                g.setColor(Color.BLACK);
            }

            g.drawOval(x - rayon, y - rayon, diametre_cercle, diametre_cercle);

            // *** AJOUTER L'INDICE DANS LE CERCLE ***
            g.setColor(Color.BLACK); // Le texte en noir pour bien voir
            String indiceTexte = String.valueOf(p.getIndice());
            g.drawString(indiceTexte, x - 3, y + 4); // Ajuster légèrement pour centrer dans le rond

            //ligne entre les points
            if (i < listeEchelle.size() - 1) {
                PointCoordonnee suivant = listeEchelle.get(i + 1);
                g.setColor(Color.BLUE);
                g.drawLine(x, y, (int) suivant.getLatitude(), (int) suivant.getLongitude());

            }
        }

        // Affiche les points ajoutés à la volée (sans traits)
        for (PointCoordonnee p : pointsAjoutesManuellement) {
            int x = (int) p.getLatitude();  // ici déjà en pixels
            int y = (int) p.getLongitude();

            g.setColor(Color.RED);
            g.fillOval(x - rayon, y - rayon, diametre_cercle, diametre_cercle);
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(p.getIndice()), x - 3, y + 4);
        }
    }

    /**
     * Calcule la largeur et la longueur maximale d'une liste de points pour
     * adapter le composant à l'échelle.
     *
     * @param liste liste de points
     * @return objet de type Dimension, contenant les dimensions
     */
    public static Dimension max_xy(ArrayList<PointCoordonnee> liste) {
        double max_x = 0;
        double max_y = 0;

        for (PointCoordonnee point : liste) {
            if (point.getLatitude() > max_x) {
                max_x = point.getLatitude();
            }
            if (point.getLongitude() > max_y) {
                max_y = point.getLongitude();
            }
        }

        return new Dimension((int) max_x + 1, (int) max_y + 1);
    }
    
    
    
}
