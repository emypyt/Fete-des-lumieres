/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue;

import lecturecoordonees.model.PointCoordonnee;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
//import java.awt.Point;
import java.awt.Toolkit;
import java.util.ArrayList;
import javax.swing.JComponent;

/**
 * Cette classe crée un composant qui affiche une parcours avec des points 
 * reliés entre eux
 * @author leiaquilichini
 */
public class MonComposant extends JComponent {
    
   
    private ArrayList<PointCoordonnee> listeOriginale;
    private ArrayList<PointCoordonnee> listeParcours;
    private ArrayList<PointCoordonnee> listeEchelle;
    private double coeff;
    
    public MonComposant(ArrayList<PointCoordonnee> liste, ArrayList<PointCoordonnee> parcours) {
        this.listeOriginale = liste;
        this.listeParcours = parcours;
    
        this.listeEchelle = new ArrayList<>();
        
        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();  
        Dimension max = max_xy(liste);
        
        double coeffLargeur = (double) ecran.width * 0.8 / max.width;  // on garde une marge de 20%
        double coeffHauteur = (double) ecran.height * 0.8 / max.height;        
        
        coeff = Math.min(coeffLargeur, coeffHauteur);
        System.out.println("COEFFICIENT : " + coeff);
        
        for (PointCoordonnee p : listeParcours) {
            int indice = p.getIndice();
            double x = p.getLatitude() * coeff;
            double y = p.getLongitude() * coeff;
            listeEchelle.add(new PointCoordonnee(indice,x, y));
        }

        this.setPreferredSize(new Dimension((int)(max.width * coeff), (int)(max.height * coeff))); 
    }
    
   
    public  ArrayList<PointCoordonnee> GetListeOriginale(){
        return listeOriginale;
    }
    
    public  ArrayList<PointCoordonnee> GetListeEchelle(){
        return listeEchelle;
    }
     public  ArrayList<PointCoordonnee> GetListeParcours(){
        return listeParcours;
    }
     
    public  void setListeParcours(ArrayList<PointCoordonnee> parcours) {
        listeParcours = parcours;
    }

    /**
     * Redéfinit le rendu du composant en tracant les cercles rouges/noirs, les 
     * indices des points et les lignes bleues entre eux.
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
            if((i == listeEchelle.size()-1) || (i == 0)){ //Le point de départ et d'arrivé est colorié en noir pour plus de clarté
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
    }
    
    /**
     * Calcule la largeur et la longueur maximale d'une liste de points pour 
     * adapter le composant à l'échelle.
     * @param liste liste de points
     * @return objet de type Dimension, contenant les dimensions
     */
    public static Dimension max_xy (ArrayList<PointCoordonnee> liste){
        double max_x = 0; 
        double max_y = 0; 
        
        for (PointCoordonnee point : liste) {
            if (point.getLatitude() > max_x)
                max_x = point.getLatitude();
            if (point.getLongitude() > max_y)
                max_y = point.getLongitude();
        }
        
        return new Dimension((int) max_x + 1, (int) max_y + 1);
    }
}