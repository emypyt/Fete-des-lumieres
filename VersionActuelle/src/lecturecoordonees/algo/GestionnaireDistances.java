/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.algo;

import java.util.ArrayList;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;
import lecturecoordonees.model.PointCoordonnee;

/**
 *
 * @author Jordan
 */
public class GestionnaireDistances {
    public static ArrayList<ArrayList<Double>>  matriceAdjacence = new ArrayList<>();; //Matrice de distances
       

  
    
    public static double GetDistance(PointCoordonnee p1, PointCoordonnee p2){ //Retourne la distance netre 2 points à partir de la matrice d'adjacence
        double distance = matriceAdjacence.get(p1.getIndice()-1).get(p2.getIndice()-1);
        return distance;
    }
               
               
    private static double calculDistance(PointCoordonnee p1, PointCoordonnee p2, String type) { //Calcule la distance entre 2 points de coordonnée (utilisé pour remplir la matrice d'adjacence)
       //Type indique si ce sont des coordonnées euclidiennes ou géométriques
        double distance = -1;
        if(type.equals("EUC_2D")){ //Calcul de la distance euclidienne
            double x1 = p1.getLongitude();
            double x2 = p2.getLongitude();
            double y1 = p1.getLatitude();
            double y2 = p2.getLatitude();
            distance = Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));  
            distance = Math.round(distance*10)/10;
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
            
            distance += GetDistance(p1, p2); // 
        }
        return distance;
    }
       
    public static void MettreAJourDistance() {
        matriceAdjacence.clear();
        ArrayList<Double> ligne;
        for(PointCoordonnee p1 : LectureCoordonnees.GetListe()){
            ligne = new ArrayList<>();
            for(PointCoordonnee p2 : LectureCoordonnees.GetListe()){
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