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
 * @author jordanamouyal
 */
public class SolutionGlobale {

    private static ArrayList<PointCoordonnee> meilleurParcours = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursAleatoire = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursGlouton = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursInsertion = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursChristofides = new ArrayList<>();
    private static ArrayList<PointCoordonnee> parcoursOptiAlterneEtRechercheLocale = new ArrayList<>();

    public static ArrayList<PointCoordonnee> getParcoursAleatoire() {
        return parcoursAleatoire;
    }

    public static void setParcoursAleatoire(ArrayList<PointCoordonnee> parcoursAleatoire) {
        SolutionGlobale.parcoursAleatoire = parcoursAleatoire;
    }

    public static ArrayList<PointCoordonnee> getParcoursGlouton() {
        return parcoursGlouton;
    }

    public static void setParcoursGlouton(ArrayList<PointCoordonnee> parcoursGlouton) {
        SolutionGlobale.parcoursGlouton = parcoursGlouton;
    }

    public static ArrayList<PointCoordonnee> getParcoursInsertion() {
        return parcoursInsertion;
    }

    public static void setParcoursInsertion(ArrayList<PointCoordonnee> parcoursInsertion) {
        SolutionGlobale.parcoursInsertion = parcoursInsertion;
    }

    public static ArrayList<PointCoordonnee> getParcoursChristofides() {
        return parcoursChristofides;
    }

    public static void setParcoursChristofides(ArrayList<PointCoordonnee> parcoursChristofides) {
        SolutionGlobale.parcoursChristofides = parcoursChristofides;
    }

    public static void setParcoursOptiAlterneEtRechercheLocale(ArrayList<PointCoordonnee> parcoursOptiAlterneEtRechercheLocale) {
        SolutionGlobale.parcoursOptiAlterneEtRechercheLocale = parcoursOptiAlterneEtRechercheLocale;
    }

    public static ArrayList<PointCoordonnee> getParcoursOptiAlterneEtRechercheLocale() {
        return parcoursOptiAlterneEtRechercheLocale;
    }

    public static ArrayList<PointCoordonnee> getMeilleurParcours() {
        return meilleurParcours;
    }

    public static void setMeilleurParcours(ArrayList<PointCoordonnee> meilleurParcours) {
        SolutionGlobale.meilleurParcours = meilleurParcours;
    }

    public static void resetParcours() {
        parcoursAleatoire.clear();
        parcoursGlouton.clear();
        parcoursInsertion.clear();
        parcoursChristofides.clear();
        meilleurParcours.clear();
    }

}
