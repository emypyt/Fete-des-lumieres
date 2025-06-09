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
    public void setup(){
        Fichier fichier = new Fichier();
        ArrayList<PointCoordonnee> points = LectureCoordonnees.lectureFichier(fichier, "test2.txt");
        LectureCoordonnees.setListe(points); //  initialise la variable statique "liste"
        LectureCoordonnees.setType(fichier.getEdgeWeightType());
        GestionnaireDistances.MettreAJourDistance();
    }
    
     //Compare les coordonnées pour éviter l'erreur de référence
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

 
}