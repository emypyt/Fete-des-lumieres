/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.algo;

import java.util.ArrayList;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;

/**
 * Cette classe fournit des méthodes pour gérer les distances entre les points
 * en calculant ces distances et en générant une matrice d'adjacence.
 *
 * @author Jordan
 */
public class GestionnaireDistances {

    public static ArrayList<ArrayList<Double>> matriceAdjacence = new ArrayList<>();

    ; //Matrice de distances
       
    /**
     * Retourne la distance entre deux points à partir de la matrice d'adjacence.
     * @param p1 point numéro 1
     * @param p2 point numéro 2
     * @return distance, la distance entre les deux points passés en paramètre
     */
    public static double GetDistance(PointCoordonnee p1, PointCoordonnee p2) {
        double distance = matriceAdjacence.get(p1.getIndice() - 1).get(p2.getIndice() - 1);
        return distance;
    }

    /**
     * Calcule la distance entre 2 points de coordonnée (utilisé pour remplir la
     * matrice d'adjacence)
     *
     * @param p1 point numéro 1
     * @param p2 point numéro 2
     * @param type indicateur du type de coordonnées, peut valoir "EUC_2D"
     * (euclidiennes) ou "GEO" (géographiques)
     * @return distance, la distance entre les deux points passés en paramètre
     */
    private static double calculDistance(PointCoordonnee p1, PointCoordonnee p2, String type) {
        //Type indique si ce sont des coordonnées euclidiennes ou géographiques
        double distance = -1;
        if (type.equals("EUC_2D")) { //Calcul de la distance euclidienne
            double x1 = p1.getLongitude();
            double x2 = p2.getLongitude();
            double y1 = p1.getLatitude();
            double y2 = p2.getLatitude();
            distance = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1 - y2), 2));
            distance = Math.round(distance * 10) / 10;
            return distance;

        }

        //Ecrire le calcul des coordonnées géographiques ici (à faire)
        return distance;
    }

    /**
     * Calcule le poids total d'un parcours en faisant la somme des distances
     * entre chaque point
     *
     * @param liste liste de points modélisant le parcours
     * @return distance, le poids total
     */
    public static double CalculDistanceTotale(ArrayList<PointCoordonnee> liste) {
        double distance = 0;
        PointCoordonnee p1;
        PointCoordonnee p2;
        if (liste.size() <= 1) {
            return Double.POSITIVE_INFINITY; //Il n'y a pas de distance
        }
        for (int i = 0; i < (liste.size() - 1); i++) {
            p1 = liste.get(i);
            p2 = liste.get(i + 1);

            distance += GetDistance(p1, p2); // 
        }
        return distance;
    }

    /**
     * Met à jour la matrice d'adjacence contenant les distances entre tous les
     * points de la liste.
     */
    public static void MettreAJourDistance() {
        matriceAdjacence.clear();
        ArrayList<Double> ligne;
        for (PointCoordonnee p1 : LectureCoordonnees.GetListe()) {
            ligne = new ArrayList<>();
            for (PointCoordonnee p2 : LectureCoordonnees.GetListe()) {
                if (p1.equals(p2)) {  //si p1 = p2 alors il n'y a pas de distance donc +infini
                    ligne.add(Double.POSITIVE_INFINITY);

                } else {
                    ligne.add(calculDistance(p1, p2, "EUC_2D"));
                }
            }
            matriceAdjacence.add(ligne);
        }
    }
}
