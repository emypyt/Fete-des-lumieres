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
    private static ArrayList<Arete> listeParcours; //Tableau pour stocker l'ordre de parcour
    private double coeff;
    
    public MonComposant(ArrayList<PointCoordonnee> liste) {
        this.listeOriginale = liste;
        this.listeParcours = new ArrayList<>();
        Distances.MettreAJourDistance(); //Remplissage de la matrice d'adjacence avec les distances
       
    
        this.listeEchelle = new ArrayList<>();
        
        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();  
        Dimension max = max_xy(liste);
        
        double coeffLargeur = (double) ecran.width * 0.8 / max.width;  // on garde une marge de 20%
        double coeffHauteur = (double) ecran.height * 0.8 / max.height;        
        
        coeff = Math.min(coeffLargeur, coeffHauteur);
        System.out.println("COEFFICIENT : " + coeff);
        //Algorithmes.ChristofidesSimplifie();
        Algorithmes.Prim();
        for (PointCoordonnee p : listeOriginale) {
            int indice = p.getIndice();
            double x = p.getLatitude() * coeff;
            double y = p.getLongitude() * coeff;
            listeEchelle.add(new PointCoordonnee(indice,x, y));
        }
        for(Arete arete  : listeParcours){
            
            PointCoordonnee p1 = arete.GetP1();
            PointCoordonnee p2 = arete.GetP2();
    
    // Crée de nouveaux objets de type PointCoordonnee mis à l'échelle pour chaque arête
            double x1 = p1.getLatitude() * coeff;
            double y1 = p1.getLongitude() * coeff;
            double x2 = p2.getLatitude() * coeff;
            double y2 = p2.getLongitude() * coeff;
    
    // On met à jour les arêtes avec les nouveaux points mis à l'échelle
            arete.SetP1(new PointCoordonnee(p1.getIndice(), x1, y1));
            arete.SetP2(new PointCoordonnee(p2.getIndice(), x2, y2));
            }
        //Algorithmes.glouton();
        
        //Algorithmes.Insertion();

        this.setPreferredSize(new Dimension((int)(max.width * coeff), (int)(max.height * coeff))); 
    }
    
   
    public static ArrayList<PointCoordonnee> GetListeOriginale(){
        return listeOriginale;
    }
    
    public static ArrayList<PointCoordonnee> GetListeEchelle(){
        return listeEchelle;
    }
     public static ArrayList<Arete> GetListeParcours(){
        return listeParcours;
    }
     
    public static void setListeParcours(ArrayList<Arete> parcours) {
        listeParcours = parcours;
    }

    
    @Override
    protected void paintComponent(Graphics g) { 
        int diametre_cercle = 10;
        int rayon = diametre_cercle / 2;
        
        
        for(int i = 0; i<listeEchelle.size(); i++){  //On trace les sommets
            PointCoordonnee p = listeEchelle.get(i);
            int x = (int) p.getLatitude();
            int y = (int) p.getLongitude();   
            g.setColor(Color.red);
            if((p.indice == 9)) {
            
                g.setColor(Color.darkGray);
            }
            g.drawOval(x - rayon, y - rayon, diametre_cercle, diametre_cercle);
              // *** AJOUTER L'INDICE DANS LE CERCLE ***
            g.setColor(Color.BLACK); // Le texte en noir pour bien voir
            String indiceTexte = String.valueOf(p.getIndice());
            g.drawString(indiceTexte, x - 3, y + 4); // Ajuster légèrement pour centrer dans le rond
            
        }
        for (int i = 0; i < listeParcours.size(); i++) { //Pour tracer les lignes
            g.setColor(Color.BLUE);
            if((i == listeParcours.size()-1)){ //Le point de départ et d'arrivé est colorié en noir pour plus de clarté
               g.setColor(Color.BLACK);
            }
            Arete arete = listeParcours.get(i);
            PointCoordonnee p = arete.GetP1();
            int x1 = (int) p.getLatitude();
            int y1 = (int) p.getLongitude();
            PointCoordonnee p2 = arete.GetP2();
            int x2 = (int) p2.getLatitude();
            int y2 = (int) p2.getLongitude();
            g.drawLine(x1, y1, x2, y2);
  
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