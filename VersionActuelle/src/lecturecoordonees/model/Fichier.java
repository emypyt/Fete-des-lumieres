/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.model;

/**
 * Cette classe représente les données associées à un fichier de coordonnées
 *
 * @author leiaquilichini
 * @author jordanamouyal

 */
public class Fichier {

    String name;
    String type;
    String comment;
    int dimension;
    String edgeWeightType; //GEO ou EUC_2D

    public Fichier() {
        this.name = null;
        this.type = null;
        this.comment = null;
        this.dimension = 0;
        this.edgeWeightType = null;
    }

    public Fichier(String name, String type, String comment, int dimension, String edgeWeightType) {
        this.name = name;
        this.type = type;
        this.comment = comment;
        this.dimension = dimension;
        this.edgeWeightType = edgeWeightType;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getComment() {
        return comment;
    }

    public int getDimension() {
        return dimension;
    }

    public String getEdgeWeightType() {
        return edgeWeightType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public void setEdgeWeightType(String edgeWeightType) {
        this.edgeWeightType = edgeWeightType;
    }

    @Override
    public String toString() {
        return (name + " " + type + " " + comment + " " + dimension + " " + edgeWeightType);
    }
}
