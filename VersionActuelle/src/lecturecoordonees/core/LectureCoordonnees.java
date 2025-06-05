/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lecturecoordonees.core;

import lecturecoordonees.model.Fichier;
import lecturecoordonees.model.PointCoordonnee;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.algo.Algorithmes;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import lecturecoordonees.vue.FenetreAccueil;
import lecturecoordonees.vue.MaFenetre;

/**
 * Cette classe permet de lire les coordonnées des points contenus dans un
 * fichier et de générer des points aléatoires.
 *
 * @author Jordan
 * @author Emy
 * @author Leia
 */
public class LectureCoordonnees {

    private static ArrayList<PointCoordonnee> liste;
    private static String typeCoordonnee;

   
    public static void main(String[] args) {
        
        //fenetre IHM
        FenetreAccueil fen1 = new FenetreAccueil();
        
        
        Fichier fic = new Fichier();

        liste = lectureFichier(fic, "test2.txt");
      
        typeCoordonnee = fic.getEdgeWeightType();
   

        //liste = genererLieuxAleatoires();
        //affichage des points 
        int nb_points = liste.size();
        /*
        System.out.println(nb_points);
        for (int i=0; i<liste.size(); i++){
            System.out.println(liste.get(i));
        }
         */

        GestionnaireDistances.MettreAJourDistance();
        Algorithmes.ExecuterAlgorithme(1);
       // Algorithmes.twoOpt();
      //  Algorithmes.threeOpt();
        System.out.println("TTT: "+GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getMeilleurParcours()));
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getMeilleurParcours();
        System.out.println(GestionnaireDistances.CalculDistanceTotale(parcours));
        MaFenetre mf = new MaFenetre(liste, parcours);
        /* Affiche la matrice d'adjacence
       for(int i=0; i<liste.size(); i++){
           System.out.println("P"+(i+1)+":");
           for(Double p : Distances.matriceAdjacence.get(i)){
               System.out.print(p);
               System.out.print("/");
           }
           System.out.println("");
       }
         */

 /*
        //génère et affiche une liste de points aléatoires
        ArrayList<PointCoordonnee> pointsAleatoires = genererLieuxAleatoires();
        for (PointCoordonnee point : pointsAleatoires) {
            System.out.println(point);
        }
         */
      
           ArrayList<ArrayList<Double>> matrice = GestionnaireDistances.matriceAdjacence;
        
        // 4) Afficher la matrice dans la console : chaque ligne sur une ligne Java
        System.out.println("Matrice d’adjacence (" + matrice.size() + "×" + matrice.size() + ") :");
        for (int i = 0; i < matrice.size(); i++) {
            ArrayList<Double> ligne = matrice.get(i);
            for (int j = 0; j < ligne.size(); j++) {
                // Affiche la distance arrondie (facultatif) ou brute
                System.out.print(ligne.get(j));
                if (j < ligne.size() - 1) {
                    System.out.print("  "); // deux espaces comme séparateur
                }
            }
            System.out.println();
        }
    }

    public static ArrayList<PointCoordonnee> GetListe() {
        return liste;
    }
    
    public static void setListe(ArrayList<PointCoordonnee> listCoord) {
        liste = listCoord;
    }
      public static void setType(String typeCoord) {
        typeCoordonnee = typeCoord;
    }

    /**
     * Extrait les points d'un fichier passé en paramètre.
     *
     * @param fic le fichier dont on veut extraire les données
     * @param cheminFichier chemin pour accéder au fichier
     * @return listePoints, une liste contenant les points du fichier
     */
    public static ArrayList<PointCoordonnee> lectureFichier(Fichier fic, String cheminFichier) {
        ArrayList<PointCoordonnee> listePoints = new ArrayList<PointCoordonnee>();

        try {
            FileInputStream file = new FileInputStream(cheminFichier);
            Scanner scanner = new Scanner(file);
            boolean coord = false;

            // Lecture de l'en-tête
            while (scanner.hasNext() && coord == false) {
                String ligne = scanner.nextLine();
                String[] words = ligne.split(": ");

                if (words[0].equals("NAME")) {
                    fic.setName(words[1]);
                } else if (words[0].equals("TYPE")) {
                    fic.setType(words[1]);
                } else if (words[0].equals("COMMENT")) {
                    fic.setComment(words[1]);
                } else if (words[0].equals("DIMENSION")) {
                    fic.setDimension(Integer.parseInt(words[1]));
                } else if (words[0].equals("EDGE_WEIGHT_TYPE")) {
                    fic.setEdgeWeightType(words[1]);
                } else if (words[0].equals("NODE_COORD_SECTION")) {
                    coord = true;
                }
            }

            // Lecture des coordonnées des points
            while (scanner.hasNext()) {
                String ligne = scanner.nextLine();

                if (!ligne.equals("EOF")) {
                    try {
                        String[] words = ligne.split("\\s+");
                        PointCoordonnee p = new PointCoordonnee();

                        if (words[0].equals("")) { // certains fichiers peuvent contenir des espaces au début de la ligne
                            p.setIndice(Integer.parseInt(words[1]));
                            p.setLatitude(Double.parseDouble(words[2]));
                            p.setLongitude(Double.parseDouble(words[3]));
                        } else {
                            p.setIndice(Integer.parseInt(words[0]));
                            p.setLatitude(Double.parseDouble(words[1]));
                            p.setLongitude(Double.parseDouble(words[2]));
                        }
                        listePoints.add(p);

                    } catch (NumberFormatException e) {
                        //System.out.println("erreur dans le fichier, ligne ignorée");
                        continue;
                    }
                }
            }
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listePoints;
    }
    
    /**
     * Génère des lieux aléatoires
     * @param nbPoints nombre de points à générer
     * @return pointsAleatoires, une liste de points
     */
    public static ArrayList<PointCoordonnee> genererLieuxAleatoires(int nbPoints){
        
        //intervalle
        int min = 0, max = 1000;
        int range = max - min + 1;
        
        ArrayList<PointCoordonnee> pointsAleatoires = new ArrayList<>();
        for(int i = 1; i <= nbPoints; i++){
            PointCoordonnee point = new PointCoordonnee();
            point.setIndice(i);
            point.setLatitude(Math.round((Math.random() * range + min) * 100) / 100); //on arrondi au centième
            point.setLongitude(Math.round((Math.random() * range + min) * 100) / 100);
            pointsAleatoires.add(point);
        }
        
        return pointsAleatoires;
    }
    
     public static String getTypeCoordonnee() {
        return typeCoordonnee;
    }

    
    
    /**
     * Génère des lieux aléatoires
     *
     * @return pointsAleatoires, une liste de points
     */
    /*
    public static ArrayList<PointCoordonnee> genererLieuxAleatoires() {
        Scanner ent = new Scanner(System.in);
        System.out.println("Combien de points voulez-vous générer ? ");
        int nbPoints = ent.nextInt();

        //intervalle
        int min = 0, max = 100;
        int range = max - min + 1;

        ArrayList<PointCoordonnee> pointsAleatoires = new ArrayList<>();
        for (int i = 1; i <= nbPoints; i++) {
            PointCoordonnee point = new PointCoordonnee();
            point.setIndice(i);
            point.setLatitude(Math.round((Math.random() * range + min) * 100) / 100);  //on arrondi au centième
            point.setLongitude(Math.round((Math.random() * range + min) * 100) / 100);
            pointsAleatoires.add(point);
        }

        return pointsAleatoires;
    }
    */

}
