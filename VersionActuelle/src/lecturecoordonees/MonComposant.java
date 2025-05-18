/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
//import java.awt.Point;
import java.awt.Toolkit;
import java.util.ArrayList;
import javax.swing.JComponent;

/**
 *
 * @author leiaquilichini
 */
public class MonComposant extends JComponent {
    
    private static ArrayList<PointCoordonnee> listeOriginale;
    private static ArrayList<PointCoordonnee> listeEchelle; //Les tailles des points de coordonné sont ajustés
    private static ArrayList<PointCoordonnee> listeParcours; //Tableau pour stocker l'ordre de parcour
    private double coeff;
    
    public MonComposant(ArrayList<PointCoordonnee> liste) {
        this.listeOriginale = liste;
        this.listeParcours = new ArrayList<>();
        Distances.MettreAJourDistance(); //Remplissage de la matrice d'adjacence avec les distances
        
      //  Algorithmes.glouton();
     //   Algorithmes.aleatoire2();
     //   Algorithmes.ChristofidesSimplifie();
        Algorithmes.Insertion();
        Algorithmes.threeOpt();
        System.out.println(Distances.CalculDistanceTotale(listeParcours));
        this.listeEchelle = new ArrayList<>();
        
        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();  
        Dimension max = max_xy(liste);
        
        double coeffLargeur = (double) ecran.width * 0.8 / max.width;  // on garde une marge de 20%
        double coeffHauteur = (double) ecran.height * 0.8 / max.height;        
        
        coeff = Math.min(coeffLargeur, coeffHauteur);
        System.out.println("COEwFFICIENT : " + coeff);
        
        for (PointCoordonnee p : listeParcours) {
            int indice = p.getIndice();
            double x = p.getLatitude() * coeff;
            double y = p.getLongitude() * coeff;
            listeEchelle.add(new PointCoordonnee(indice,x, y));
        }

        this.setPreferredSize(new Dimension((int)(max.width * coeff), (int)(max.height * coeff))); 
    }
    
   
    public static ArrayList<PointCoordonnee> GetListeOriginale(){
        return listeOriginale;
    }
    
    public static ArrayList<PointCoordonnee> GetListeEchelle(){
        return listeEchelle;
    }
     public static ArrayList<PointCoordonnee> GetListeParcours(){
        return listeParcours;
    }
     
    public static void setListeParcours(ArrayList<PointCoordonnee> parcours) {
        listeParcours = parcours;
    }

    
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
            
            /*
            // *** AJOUTER L'INDICE DANS LE CERCLE ***
            g.setColor(Color.BLACK); // Le texte en noir pour bien voir
            String indiceTexte = String.valueOf(p.getIndice());
            g.drawString(indiceTexte, x - 3, y + 4); // Ajuster légèrement pour centrer dans le rond
            
            **/
            //ligne entre les points
            if (i < listeEchelle.size() - 1) {
                PointCoordonnee suivant = listeEchelle.get(i + 1);
                g.setColor(Color.BLUE);
                g.drawLine(x, y, (int) suivant.getLatitude(), (int) suivant.getLongitude());
                
           
            }
        }
    }
    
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