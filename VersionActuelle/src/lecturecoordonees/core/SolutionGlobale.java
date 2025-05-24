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

    public static ArrayList<PointCoordonnee> GetListeParcours() {
        return meilleurParcours;
    }

    public static void setListeParcours(ArrayList<PointCoordonnee> parcours) {
        meilleurParcours = parcours;
    }
}
