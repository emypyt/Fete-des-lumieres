/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.model;

/**
 * Cette classe représente un point avec ses coordonnées
 *
 * @author leiaquilichini
 * @author jordanamouyal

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

    /**
     * Convertit une coordonnée TSPLIB (format DDD.MM) en degres décimaux.
     * Exemple : 37.44 devient 37 + (44 / 60) = 37.7333
     *
     * @param coord Coordonnée au format DDD.MM (degrés + minutes)
     * @return Coordonnée en degrés décimaux
     */
    public static double GeoVersDecimal(double coord) {
        int deg = (int) coord;
        double min = coord - deg;
        return deg + (min * 100) / 60.0;
    }
}
