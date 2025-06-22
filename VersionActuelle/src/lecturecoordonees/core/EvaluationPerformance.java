/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.core;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import lecturecoordonees.algo.Algorithmes;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.model.Fichier;
import lecturecoordonees.model.PointCoordonnee;

/**
 * Cette classe évalue les performances des différents algorithmes.
 *
 * @author Jordan
 */
public class EvaluationPerformance {

    private static String nomFichier;
    private static double longueurGlouton;
    private static double longueurAleatoire;
    private static double longueurChistofides;
    private static double longueurInsertion;
    private static double longueurOptimisation;
    private static double meilleureLongueur = Double.POSITIVE_INFINITY;
    private static ArrayList<PointCoordonnee> meilleurCircuit;
    private static String meilleurAlgorithme;
    private static ArrayList<PointCoordonnee> parcoursGlouton;
    private static ArrayList<PointCoordonnee> parcoursInsertion;
    private static ArrayList<PointCoordonnee> parcoursChristofides;
    private static ArrayList<PointCoordonnee> parcoursAleatoire;
    private static ArrayList<PointCoordonnee> parcoursOptimise;

    public static void main(String[] args) {
        try {

            File dossierVoyages = new File("Fichiers");
            if (!dossierVoyages.exists()) {
                dossierVoyages.mkdir();
            }
            List<File> fichiersPhysiques = listerFichiersEvaluation("data/");

            
            FileWriter writer = new FileWriter("Fichiers/resultats_X_Y.csv", false);
            writer.write("nomFichier.txt;longueurCircuitAlgoGlouton;longueurCircuitAlgoInsertion;longueurCircuitAlgoChristofides;longueurCircuitAlgoAleatoire;longueurCircuitAlgoOptimisation;meilleureLongueur\n");
            int compteur = 1; // Pour numéroter voyageX.txt
            for (File fichier : fichiersPhysiques) {
       
  
                Fichier metaFichier = new Fichier();

                traiterUnFichier(metaFichier, fichier.getAbsolutePath());
                writer.write(fichier.getName() + ";"
                        + longueurGlouton + ";"
                        + longueurInsertion + ";"
                        + longueurChistofides + ";"
                        + longueurAleatoire + ";"
                        + longueurOptimisation + ";"
                        + meilleureLongueur + "\n");

                exporterParcours(fichier.getName(), meilleurCircuit);

            }
            writer.close(); // n'oublie pas de fermer

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Liste tous les fichiers d'évaluation dans le dossier donné.
     *
     * @param dossier dossier ou se trouvent les fichiers
     * @return fichiersEval, la liste des fichiers à traiter
     */
    public static List<File> listerFichiersEvaluation(String dossier) {
        File repertoire = new File(dossier);
        File[] fichiers = repertoire.listFiles();

        List<File> fichiersEval = new ArrayList<>();

        if (fichiers != null) {
            for (File fichier : fichiers) {
                if (fichier.isFile() && fichier.getName().startsWith("eval") && fichier.getName().endsWith(".txt")) {
                    fichiersEval.add(fichier);
                }
            }
        }

        return fichiersEval;
    }

    /**
     * Applique les algorithmes de la classe Algorithmes sur un fichier et
     * détermine le plus efficace.
     *
     * @param fichier le fichier dont on veut traiter les données
     * @param chemin chemin pour accéder au fichier
     */
    private static void traiterUnFichier(Fichier fichier, String chemin) {
        ArrayList<PointCoordonnee> points = LectureCoordonnees.lectureFichier(fichier, chemin);
        LectureCoordonnees.setListe(points); //  initialise la variable statique "liste"
        LectureCoordonnees.setType(fichier.getEdgeWeightType());
   
     
        SolutionGlobale.setMeilleurParcours(new ArrayList<>()); // Réinitialise l'etat global si besoin
        
        
        GestionnaireDistances.MettreAJourDistance();

        // Application algorithme glouton
        Algorithmes.ExecuterAlgorithme("Glouton");
        parcoursGlouton = new ArrayList<>(SolutionGlobale.getParcoursGlouton());
        double distGlouton = GestionnaireDistances.CalculDistanceTotale(parcoursGlouton);

        // Application algorithme insertion
        Algorithmes.ExecuterAlgorithme("Insertion");
        parcoursInsertion = new ArrayList<>(SolutionGlobale.getParcoursInsertion());
        double distInsertion = GestionnaireDistances.CalculDistanceTotale(parcoursInsertion);


        // Application algorithme de Christofides
        Algorithmes.ExecuterAlgorithme("Christofides");
        parcoursChristofides = new ArrayList<>(SolutionGlobale.getParcoursChristofides());
        double distChristofides = GestionnaireDistances.CalculDistanceTotale(parcoursChristofides);

        // Application algorithme aléatoire
        Algorithmes.ExecuterAlgorithme("Aleatoire");
        parcoursAleatoire = new ArrayList<>(SolutionGlobale.getParcoursAleatoire());
        double distAleatoire = GestionnaireDistances.CalculDistanceTotale(parcoursAleatoire);
        
        // Application algorithme optimisation
        parcoursOptimise = Algorithmes.OptiAlterneEtRechercheLocale();
        double distanceOptimise = GestionnaireDistances.CalculDistanceTotale(parcoursOptimise);
        
        // Déterminer le meilleur
        ArrayList<PointCoordonnee> meilleur = parcoursGlouton;
        double meilleurDist = distGlouton;
        String meilleurAlgo = "glouton";

        if (distInsertion < meilleurDist) {
            meilleur = parcoursInsertion;
            meilleurDist = distInsertion;
            meilleurAlgo = "insertion";
        }
        if (distChristofides < meilleurDist) {
            meilleur = parcoursChristofides;
            meilleurDist = distChristofides;
            meilleurAlgo = "christofides";
        }
        if (distAleatoire < meilleurDist) {
            meilleur = parcoursAleatoire;
            meilleurDist = distAleatoire;
            meilleurAlgo = "aleatoire";
        }
        
        if (distanceOptimise < meilleurDist) {
            meilleur = parcoursOptimise;
            meilleurDist = distanceOptimise;
            meilleurAlgo = "Optimisation";
            
        }
        
        
        // Mettre à jour les champs statiques
        nomFichier = fichier.getName();
        longueurGlouton = distGlouton;
        longueurInsertion = distInsertion;
        longueurChistofides = distChristofides;
        longueurAleatoire = distAleatoire;
        longueurOptimisation = distanceOptimise;
        meilleureLongueur = meilleurDist;
        meilleurAlgorithme = meilleurAlgo;
        meilleurCircuit = meilleur;
        
    }

    /**
     * Exporte un parcours dans un fichier texte. Chaque ligne contiendra
     * l'indice d'un point dans l'ordre du parcours
     *
     * @param nomFichier nom du fichier d'entrée
     * @param parcours parcours à insérer dans le fichier
     */
    public static void exporterParcours(String nomFichier, ArrayList<PointCoordonnee> parcours) {
        try {
            String nom = nomFichier.replace("eval", "voyage"); // voyage1.txt
            FileWriter fw = new FileWriter("Fichiers/" + nom);
            for (PointCoordonnee p : parcours) {
                fw.write(p.getIndice() + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
 
}
