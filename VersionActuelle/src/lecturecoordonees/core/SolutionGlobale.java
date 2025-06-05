/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.core;

import java.util.ArrayList;
import lecturecoordonees.model.PointCoordonnee;

/**
 * Cette classe indique le meilleur parcours à utiliser.
 *
 * @author Jordan
 */
public class SolutionGlobale {

      private static ArrayList<PointCoordonnee> meilleurParcours = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursAleatoire = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursGlouton = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursInsertion = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursChristofides = new ArrayList<>();

    public static ArrayList<PointCoordonnee> getMeilleurParcours() {
        return meilleurParcours;
    }

    public static void setMeilleurParcours(ArrayList<PointCoordonnee> meilleurParcours) {
        SolutionGlobale.meilleurParcours = meilleurParcours;
    }

    

}
