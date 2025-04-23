/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.util.ArrayList;

/**
 *
 * @author Jordan
 */
public class Algorithmes {
    
    public static void Insertion(){
        ArrayList<PointCoordonnee> liste;
        liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> listeParcoursIntermediaire = new ArrayList<>();
        
        
        for(int indiceDepart = 0; indiceDepart<liste.size(); indiceDepart++){ //On teste un parcours avec tous les points de départs possibles
            listeParcoursIntermediaire = new ArrayList<>();
            PointCoordonnee pointDepart = liste.get(indiceDepart);
            double distanceMin = Distances.GetDistance(pointDepart, liste.get(0)); 
            double distanceIntermediaire;
            int indexDuMin = 0;
            for (int i = 1; i < liste.size(); i++) { //On récupère le lieu le plus proche du point de départ
                distanceIntermediaire = Distances.GetDistance(pointDepart, liste.get(i));
                if (distanceIntermediaire < distanceMin) {
                    distanceMin = Distances.GetDistance(pointDepart, liste.get(i));
                    indexDuMin = i;
                }
            }
            listeParcoursIntermediaire.add(pointDepart);
            listeParcoursIntermediaire.add(liste.get(indexDuMin)); //Ajout du point le plus proche du point de départ
            listeParcoursIntermediaire.add(pointDepart); //On revient toujours au point de départ à la fin
            for(PointCoordonnee p : liste){  
                if(!(listeParcoursIntermediaire.contains(p))){ //Il ne faut pas réinsérer le point de depart
                    indexDuMin = 1;
                    listeParcoursIntermediaire.add(1, p);
                    distanceMin = Distances.CalculDistanceTotale(listeParcoursIntermediaire); //Distance de départ avec p inséré au début
                    listeParcoursIntermediaire.remove(p);
                    for(int i = 1; i < listeParcoursIntermediaire.size(); i++){  //Pour chaque point à insérer, on cherche l'endroit à insérer dans listeParcours pour laquelle la distance totale est minimale
                        listeParcoursIntermediaire.add(i, p); //On teste une insertion du point à un endroit i
                        distanceIntermediaire = Distances.CalculDistanceTotale(listeParcoursIntermediaire);
                        listeParcoursIntermediaire.remove(p);
                        if(distanceMin > distanceIntermediaire){
                            indexDuMin = i;
                            distanceMin = distanceIntermediaire;
                        }
                    }
                    listeParcoursIntermediaire.add(indexDuMin, p); //Ajout du point de coordonnée p à la place qui coûte le moins cher
                }
            }
        }
        if(MonComposant.GetListeParcours().isEmpty()){
            MonComposant.setListeParcours(listeParcoursIntermediaire);
        }
        else if(Distances.CalculDistanceTotale(MonComposant.GetListeParcours()) > Distances.CalculDistanceTotale(listeParcoursIntermediaire)){
            MonComposant.setListeParcours(listeParcoursIntermediaire); //Si la distance totale du parcours actuel est supérieur à la nouvelle distance totale, on remplace le parcours actuel par le nouveau
        }
        
    }
    
    
    public static void glouton(){
        //tester si la liste est pas vide
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> meilleurCircuit = new ArrayList<>();
        double meilleurCout = Double.MAX_VALUE; //on met la valeur maximale comme meilleur cout
        
        for(PointCoordonnee pointDepart : liste){ //pour chaque point de départ
            ArrayList<PointCoordonnee> nonVisites = new ArrayList<>(liste); //copie de liste
            ArrayList<PointCoordonnee> circuit = new ArrayList<>();

            circuit.add(pointDepart); //on ajoute le premier point au circuit
            nonVisites.remove(pointDepart);
            
            PointCoordonnee pointFin = pointDepart; //on garde le point en mémoire pour fermer le circuit

            while(nonVisites.size() > 0){ //tant qu'il reste des points à visiter
                //on cherche le point le plus proche
                PointCoordonnee pointPlusProche = nonVisites.get(0);
                double distanceMin = Distances.GetDistance(pointDepart, pointPlusProche); //par defaut, la distance minimale est avec le 1er point

                for(PointCoordonnee pointCourant : nonVisites){
                    double distancePointCourant = Distances.GetDistance(pointDepart, pointCourant); 
                    if(distancePointCourant < distanceMin){
                        distanceMin = distancePointCourant;
                        pointPlusProche = pointCourant;
                    }
                }

                circuit.add(pointPlusProche);
                nonVisites.remove(pointPlusProche);
                pointDepart = pointPlusProche;
            }

            circuit.add(pointFin); //on ferme le circuit
            double cout = Distances.CalculDistanceTotale(circuit);
            
            if(cout < meilleurCout){ //on regarde si le circuit qu'on vien de créer est meilleur que les autres
                meilleurCircuit = circuit;
                meilleurCout = cout;
            }
        }
        if(MonComposant.GetListeParcours().isEmpty()){
            MonComposant.setListeParcours(meilleurCircuit);
        }
        else if(Distances.CalculDistanceTotale(MonComposant.GetListeParcours()) > meilleurCout){
            MonComposant.setListeParcours(meilleurCircuit);
        }
    }
}