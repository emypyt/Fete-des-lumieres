/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

/**
 * Cette classe implémente permet de tester l'ensemble des algorithmes développés.
 *
 * @author jordanamouyal
 */

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lecturecoordonees.algo.Algorithmes;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.core.SolutionGlobale;
import lecturecoordonees.model.Fichier;
import lecturecoordonees.model.PointCoordonnee;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestsAlgorithme {
    
      /**
     * Initialise l’environnement de test avant chaque méthode.
     * Charge les points depuis un fichier, initialise les distances
     * et réinitialise les parcours enregistrés dans la SolutionGlobale.
     */
     @Before
    public void setup() {
        Fichier fichier = new Fichier();
        ArrayList<PointCoordonnee> points = LectureCoordonnees.lectureFichier(fichier, "test8.txt");
        LectureCoordonnees.setListe(points);
        LectureCoordonnees.setType(fichier.getEdgeWeightType());
        GestionnaireDistances.MettreAJourDistance();

        // Réinitialise tous les parcours
        SolutionGlobale.setParcoursAleatoire(new ArrayList<>());
        SolutionGlobale.setParcoursGlouton(new ArrayList<>());
        SolutionGlobale.setParcoursInsertion(new ArrayList<>());
        SolutionGlobale.setParcoursChristofides(new ArrayList<>());
        SolutionGlobale.setMeilleurParcours(new ArrayList<>());
    }

    
    
    
     /**
     * Compare deux points en tenant compte de leur indice, latitude et longitude.
     * @param p1 premier point
     * @param p2 second point
     * @return true s'ils sont identiques, false sinon
     */
    public boolean memePoint(PointCoordonnee p1, PointCoordonnee p2) {
        return p1.getIndice() == p2.getIndice()
            && Double.compare(p1.getLatitude(), p2.getLatitude()) == 0
            && Double.compare(p1.getLongitude(), p2.getLongitude()) == 0;
    }
    
    
     /**
     * Teste que la sous-matrice 5×6 des distances calculées correspond
     * à une version attendue, avec une tolérance de ±1.0 unité.
     */
    @Test
    public void testSousMatriceDistances() {
        double inf = Double.POSITIVE_INFINITY;
        double[][] attendu = {
        /*          1     2     3     4     5     6   */
        /* 1 */ {   inf,  508,  500,  311, 1018,  735 },
        /* 2 */ { 508,    inf,  125,  473, 1525, 1225 },
        /* 3 */ { 500,  125,    inf,  540, 1515, 1183 },
        /* 4 */ { 311,  473,  540,    inf, 1156,  979 },
        /* 5 */ {1018, 1525, 1515, 1156,    inf,  477 }
    };

    ArrayList<ArrayList<Double>> mat = GestionnaireDistances.getMatriceAdjacence();

    // Comparaison avec une tolérance de ±1
    for (int i = 0; i < attendu.length; i++) {
        for (int j = 0; j < attendu[i].length; j++) {
            double calculée = mat.get(i).get(j);
            assertEquals(attendu[i][j], calculée, 1.0 );
        }
    }
    }
    
    /**
     * Vérifie qu'un parcours est bien formé : non nul, non vide et fermé
     * (le premier et dernier point doivent être identiques).
     *
     * @param parcours liste de points représentant le circuit
     * @param nomAlgo nom de l’algorithme testé (pour affichage en cas d’erreur)
     */
    public void verifierCircuitFerme(List<PointCoordonnee> parcours, String nomAlgo) {
        assertNotNull("Parcours null pour : " + nomAlgo, parcours);
        assertTrue("Parcours vide pour : " + nomAlgo, parcours.size() >= 2);

        PointCoordonnee depart = parcours.get(0);
        PointCoordonnee arrivee = parcours.get(parcours.size() - 1);

        assertTrue("Circuit non fermé pour " + nomAlgo, memePoint(depart, arrivee));
    }
    
    
     /**
     * Vérifie que l’algorithme par insertion génère un parcours valide.
     */
    @Test
    public void testInsertion() {
        Algorithmes.ExecuterAlgorithme("Insertion");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursInsertion();
        verifierCircuitFerme(parcours, "Insertion");
    }
    
     /**
     * Vérifie que l’algorithme glouton génère un parcours valide.
     */
    @Test
    public void testGlouton() {
        Algorithmes.ExecuterAlgorithme("Glouton");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursGlouton();
        verifierCircuitFerme(parcours, "Glouton");
    }

     /**
     * Vérifie que l’algorithme de Christofides simplifié génère un parcours valide.
     */
    @Test
    public void testChristofides() {
        Algorithmes.ExecuterAlgorithme("Christofides");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursChristofides();
        verifierCircuitFerme(parcours, "Christofides");
    }
    
     /**
     * Vérifie que l’algorithme aléatoire génère un parcours valide.
     */
    @Test
    public void testAleatoire() {
        Algorithmes.ExecuterAlgorithme("Aleatoire");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursAleatoire();
        verifierCircuitFerme(parcours, "Aleatoire");
    }
    
    
    
     /**
     * Vérifie que l’algorithme d’optimisation alterne et améliore les parcours
     * générés par d’autres algorithmes. S’assure également qu’il génère un
     * circuit valide et performant.
     */
    @Test
    public void testOptimisation() {
        ArrayList<PointCoordonnee> parcours = Algorithmes.OptiAlterneEtRechercheLocale();
        assertNotNull("Parcours optimisé null", parcours);
        assertTrue("Parcours optimisé trop court", parcours.size() >= 2);
        verifierCircuitFerme(parcours, "Optimisation");

        // Vérifie si la distance est meilleure ou égale aux autres algorithmes
        double distOpti = GestionnaireDistances.CalculDistanceTotale(parcours);

        double d1 = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursGlouton());
        double d2 = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursInsertion());
        double d3 = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursChristofides());
        double d4 = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursAleatoire());

        double min = Math.min(Math.min(d1, d2), Math.min(d3, d4));

        assertTrue("Optimisation moins bonne que les autres algorithmes", distOpti <= min);
    }
 
}