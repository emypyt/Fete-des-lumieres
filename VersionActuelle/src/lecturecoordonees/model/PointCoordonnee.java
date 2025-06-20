/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.model;

/**
 * Cette classe représente un point avec ses coordonnées
 *
 * @author leiaquilichini
 */
public class PointCoordonnee {

    int indice;
    double latitude;
    double longitude;

    public PointCoordonnee() {
        this.indice = -1;
        this.latitude = 0.0;
        this.longitude = 0.0;
    }

    public PointCoordonnee(int indice, double latitude, double longitude) {
        this.indice = indice;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getIndice() {
        return indice;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return ("n°" + indice + " : " + latitude + ", " + longitude);
    }

}
