/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.algo;

import java.util.ArrayList;
import java.util.HashMap;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;

/**
 * Cette classe fournit des méthodes pour gérer les distances entre les points
 * en calculant ces distances et en générant une matrice distance'adjacence.
 *
 * @author jordanamouyal
 * @author emypayet
 * @author leiaquilichini
 */
public class GestionnaireDistances {

    private static ArrayList<ArrayList<Double>> matriceAdjacence = new ArrayList<>();//Matrice de distances
    private static HashMap<Integer, Integer> indiceVersIndex = new HashMap<>(); //Pour faire correspondre les points à la matrice

    public GestionnaireDistances(String type) {
    }

    /**
     * Retourne la distance entre deux points à partir de la matrice
     * distance'adjacence.
     *
     * @param p1 point numéro 1
     * @param p2 point numéro 2
     * @return distance, la distance entre les deux points passés en paramètre
     */
    public static double GetDistance(PointCoordonnee p1, PointCoordonnee p2) {
        int i = indiceVersIndex.get(p1.getIndice());
        int j = indiceVersIndex.get(p2.getIndice());
        return matriceAdjacence.get(i).get(j);
    }

    public static ArrayList<ArrayList<Double>> getMatriceAdjacence() {
        return matriceAdjacence;
    }

    /**
     * Calcule la distance entre 2 points de coordonnée (utilisé pour remplir la
     * matrice distance'adjacence)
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

            return distance;

        }

        if (type.equals("GEO")) {
            // Distance géographique en kilomètres via la formule de Haversine
            // On convertit les latitudes/longitudes en radians
            double lat1 = Math.toRadians(convertirGeoTSPLIB(p1.getLatitude()));
            double lat2 = Math.toRadians(convertirGeoTSPLIB(p2.getLatitude()));
            double lon1 = Math.toRadians(convertirGeoTSPLIB(p1.getLongitude()));
            double lon2 = Math.toRadians(convertirGeoTSPLIB(p2.getLongitude()));

            // On calcul les différences
            double dLat = lat2 - lat1;
            double dLon = lon2 - lon1;

            // Formule de Haversine
            //   a = sin²(dLat/2) + cos(lat1)*cos(lat2)*sin²(dLon/2)
            double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                    + Math.cos(lat1) * Math.cos(lat2)
                    * Math.sin(dLon / 2) * Math.sin(dLon / 2);

            double c = 2 * Math.asin(Math.sqrt(a));

            // Rayon moyen de la Terre en kilomètres (approx.)
            double R = 6378.0;

            // Distance (en km)
            distance = R * c;

            return distance;
        }

        // Si le type n’est ni "EUC_2D" ni "GEO", on retourne -1
        return distance;
    }

    /**
     * Calcule le poids total distance'un parcours en faisant la somme des
     * distances entre chaque point
     *
     * @param liste liste de points modélisant le parcours
     * @return distance, le poids total
     */
    public static double CalculDistanceTotale(ArrayList<PointCoordonnee> liste) {
        double distance = 0;
        PointCoordonnee p1;
        PointCoordonnee p2;
        if (liste == null || liste.size() <= 1) {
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
     * Met à jour la matrice distance'adjacence contenant les distances entre
     * tous les points de la liste.
     */
    public static void MettreAJourDistance() {
        indiceVersIndex.clear(); // pour réinitialiser entre deux appels
        matriceAdjacence.clear();
        ArrayList<Double> ligne;
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        for (int i = 0; i < liste.size(); i++) {
            PointCoordonnee p = liste.get(i);
            indiceVersIndex.put(p.getIndice(), i);
        }
        for (PointCoordonnee p1 : liste) {
            ligne = new ArrayList<>();
            for (PointCoordonnee p2 : liste) {
                if (p1.equals(p2)) {  //si p1 = p2 alors il n'y a pas de distance donc +infini
                    ligne.add(Double.POSITIVE_INFINITY);

                } else {
                    ligne.add(calculDistance(p1, p2, LectureCoordonnees.getTypeCoordonnee()));
                }
            }
            matriceAdjacence.add(ligne);
        }
    }

    /**
     *
     * @param pNouveau, nouveau point à ajouter
     */
    public static void ajouterPointEtMettreAJour(PointCoordonnee pNouveau) {
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        liste.add(pNouveau);

        int nouveauIdx = liste.size() - 1; // indice basé sur 0 dans la liste
        indiceVersIndex.put(pNouveau.getIndice(), nouveauIdx);
        // On construit la nouvelle ligne pour pNouveau
        ArrayList<Double> ligneNew = new ArrayList<>();
        for (PointCoordonnee pAncien : liste) {
            double d = calculDistance(pNouveau, pAncien, LectureCoordonnees.getTypeCoordonnee());
            ligneNew.add(d);
        }
        // On ajoute la ligne du nouveau point
        matriceAdjacence.add(ligneNew);

        // Pour chaque ligne existante 0..(n-1), on ajoute la distance vers pNouveau
        for (int i = 0; i < nouveauIdx; i++) {
            PointCoordonnee pAnc = liste.get(i);
            double distance = calculDistance(pAnc, pNouveau, LectureCoordonnees.getTypeCoordonnee());
            matriceAdjacence.get(i).add(distance);
        }

        // Normalisation de la diagonale pour que distance(p, p) = infini
        matriceAdjacence.get(nouveauIdx).set(nouveauIdx, Double.POSITIVE_INFINITY);
    }

    /**
     * @param coord la coordonnée au format TSPLIB (degrés + minutes exprimées
     * en centièmes)
     * @return la coordonnée convertie en degrés décimaux
     */
    private static double convertirGeoTSPLIB(double coord) {
        int degres = (int) coord;
        double minutes = coord - degres;
        return degres + (minutes * 100.0 / 60.0);
    }

}
