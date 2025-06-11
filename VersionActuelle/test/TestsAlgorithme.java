/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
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
    
     @Before
    public void setup() {
        Fichier fichier = new Fichier();
        ArrayList<PointCoordonnee> points = LectureCoordonnees.lectureFichier(fichier, "test2.txt");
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

    private boolean memePoint(PointCoordonnee p1, PointCoordonnee p2) {
        return p1.getIndice() == p2.getIndice()
            && Double.compare(p1.getLatitude(), p2.getLatitude()) == 0
            && Double.compare(p1.getLongitude(), p2.getLongitude()) == 0;
    }

    private void verifierCircuitFerme(List<PointCoordonnee> parcours, String nomAlgo) {
        assertNotNull("Parcours null pour : " + nomAlgo, parcours);
        assertTrue("Parcours vide pour : " + nomAlgo, parcours.size() >= 2);

        PointCoordonnee depart = parcours.get(0);
        PointCoordonnee arrivee = parcours.get(parcours.size() - 1);

        assertTrue("Circuit non fermé pour " + nomAlgo, memePoint(depart, arrivee));
    }

    @Test
    public void testInsertion() {
        Algorithmes.ExecuterAlgorithme("Insertion");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursInsertion();
        verifierCircuitFerme(parcours, "Insertion");
    }

    @Test
    public void testGlouton() {
        Algorithmes.ExecuterAlgorithme("Glouton");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursGlouton();
        verifierCircuitFerme(parcours, "Glouton");
    }

    @Test
    public void testChristofides() {
        Algorithmes.ExecuterAlgorithme("Christofides");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursChristofides();
        verifierCircuitFerme(parcours, "Christofides");
    }

    @Test
    public void testAleatoire() {
        Algorithmes.ExecuterAlgorithme("Aleatoire");
        ArrayList<PointCoordonnee> parcours = SolutionGlobale.getParcoursAleatoire();
        verifierCircuitFerme(parcours, "Aleatoire");
    }

    @Test
    public void testOptimisation() {
        ArrayList<PointCoordonnee> parcours = Algorithmes.AppliquerOptimisationAlterneEtRechercheLocale();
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