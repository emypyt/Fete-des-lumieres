/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.model;

import lecturecoordonees.algo.GestionnaireDistances;

/**
 * Cette classe modélise une arête avec les deux points qui la compose et leur
 * poids.
 *
 * @author jordanamouyal
 * @author emypayet
 */
public class Arete {

    private PointCoordonnee p1;
    private PointCoordonnee p2;
    private double poids;

    public Arete(PointCoordonnee p1, PointCoordonnee p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.poids = GestionnaireDistances.GetDistance(p1, p2);
    }

    public PointCoordonnee GetP1() {
        return this.p1;
    }

    public PointCoordonnee GetP2() {
        return this.p2;
    }

    public double GetPoids() {
        return this.poids;
    }

    public void SetP1(PointCoordonnee modP1) {
        this.p1 = modP1;
    }

    public void SetP2(PointCoordonnee modP2) {
        this.p2 = modP2;
    }

    @Override
    public String toString() {
        return ("point 1 : " + GetP1() + ", point 2 : " + GetP2() + ", poids : " + GetPoids());
    }

}
