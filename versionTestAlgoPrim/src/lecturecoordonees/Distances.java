/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.util.ArrayList;

/**
 *
 * @author Jordan
 */
public class Distances {
    public static ArrayList<ArrayList<Double>>  matriceAdjacence = new ArrayList<>();; //Matrice de distances
       

  
    
    public static double GetDistance(PointCoordonnee p1, PointCoordonnee p2){ //Retourne la distance netre 2 points à partir de la matrice d'adjacence
        double distance = matriceAdjacence.get(p1.indice-1).get(p2.indice-1);
        return distance;
    }
               
               
    private static double calculDistance(PointCoordonnee p1, PointCoordonnee p2, String type) { //Calcule la distance entre 2 points de coordonnée (utilisé pour remplir la matrice d'adjacence)
       //Type indique si ce sont des coordonnées euclidiennes ou géométriques
        double distance = -1;
        if(type.equals("EUC_2D")){ //Calcul de la distance euclidienne
            double x1 = p1.longitude;
            double x2 = p2.longitude;
            double y1 = p1.latitude;
            double y2 = p2.latitude;
            distance = Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));  
            return distance;

        }
        
        //Ecrire le calcul des coordonnées géographiques ici (à faire)
        return distance;
    }
    
    public static double CalculDistanceTotale(ArrayList<PointCoordonnee> liste){ //Fait la somme des distances entre chaque point d'un parcours
        double distance = 0;
        PointCoordonnee p1;
        PointCoordonnee p2;
        if(liste.size() <= 1){
            return Double.POSITIVE_INFINITY; //Il n'y a pas de distance
        }
        for(int i = 0; i< (liste.size()-1); i++){
            p1 = liste.get(i);
            p2 = liste.get(i+1);
            
            distance += Distances.calculDistance(p1, p2, "EUC_2D");
        }
        return distance;
    }
    
    public static double CalculDistanceTotaleArete(ArrayList<Arete> liste){ //Fait la somme des distances entre chaque point d'un parcours
        double distance = 0;
        PointCoordonnee p1;
        PointCoordonnee p2;
        if(liste.size() <= 1){
            return Double.POSITIVE_INFINITY; //Il n'y a pas de distance
        }
        for(int i = 0; i< (liste.size()-1); i++){
           Arete arete = liste.get(i);
            p1 = arete.GetP1();
            p2 = arete.GetP2();
            
            distance += Distances.calculDistance(p1, p2, "EUC_2D");
        }
        return distance;
    }
       
    public static void MettreAJourDistance() {
        ArrayList<Double> ligne;
        for(PointCoordonnee p1 : LectureCoordonnees.GetListe()){
            ligne = new ArrayList<>();
            for(PointCoordonnee p2 : MonComposant.GetListeOriginale()){
                if(p1.equals(p2)){  //si p1 = p2 alors il n'y a pas de distance donc +infini
                    ligne.add(Double.POSITIVE_INFINITY);

                }
                else{
                    ligne.add(calculDistance(p1, p2, "EUC_2D"));
                }
            }
            matriceAdjacence.add(ligne);
        } 
    }
} 