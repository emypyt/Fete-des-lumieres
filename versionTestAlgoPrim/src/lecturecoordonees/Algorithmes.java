/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

/**
 *
 * @author Jordan
 */
public class Algorithmes {
    
    public static void Insertion(){
        ArrayList<PointCoordonnee> liste;
        liste = MonComposant.GetListeEchelle();
        ArrayList<PointCoordonnee> listeParcoursIntermediaire = new ArrayList<>();
        ArrayList<Arete> listeParcoursArete = new ArrayList<>();
        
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
        PointCoordonnee pointDepart = listeParcoursIntermediaire.get(0);
        for(int i = 1 ; i<listeParcoursIntermediaire.size(); i++){
            PointCoordonnee pointArrive = listeParcoursIntermediaire.get(i);
            listeParcoursArete.add(new Arete(pointDepart, pointArrive));
            pointDepart = pointArrive;
        }
        if(MonComposant.GetListeParcours().isEmpty()){
          
            MonComposant.setListeParcours(listeParcoursArete);
        }
        else if(Distances.CalculDistanceTotaleArete(MonComposant.GetListeParcours()) > Distances.CalculDistanceTotale(listeParcoursIntermediaire)){
            MonComposant.setListeParcours(listeParcoursArete); //Si la distance totale du parcours actuel est supérieur à la nouvelle distance totale, on remplace le parcours actuel par le nouveau
        }
        
    }
    
    
    public static void glouton(){
        //tester si la liste est pas vide
        ArrayList<PointCoordonnee> liste = MonComposant.GetListeEchelle();
        ArrayList<PointCoordonnee> meilleurCircuit = new ArrayList<>();
        ArrayList<Arete> listeParcoursArete = new ArrayList<>();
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
        
        PointCoordonnee pointDepart = meilleurCircuit.get(0);
        for(int i = 1 ; i<meilleurCircuit.size(); i++){
            
            PointCoordonnee pointArrive = meilleurCircuit.get(i);
            listeParcoursArete.add(new Arete(pointDepart, pointArrive));
            pointDepart = pointArrive;
        }
        
        
        
        
        if(MonComposant.GetListeParcours().isEmpty()){
            MonComposant.setListeParcours(listeParcoursArete);
        }
        else if(Distances.CalculDistanceTotaleArete(MonComposant.GetListeParcours()) > meilleurCout){
            System.out.println("True");
            MonComposant.setListeParcours(listeParcoursArete);
        }
    }
    
    public static void ChristofidesSimplifie(){
        ArrayList<Arete> arbreCouvrantMin = new ArrayList<>();
        ArrayList<Arete> multigraphe = new ArrayList<>();
        ArrayList<PointCoordonnee> sommetsImpairs = new ArrayList<>();
        ArrayList<Arete> sommetsImpairsAppariés = new ArrayList<>();
        ArrayList<Arete> cycleEulerien;
        ArrayList<PointCoordonnee> circuitHamiltonien = new ArrayList<>();
        arbreCouvrantMin = Prim();
        sommetsImpairs = trouverSommetsImpairs(arbreCouvrantMin); 
     //System.out.println("Taille:" + sommetsImpairs.size());
        sommetsImpairsAppariés = apparierSommetsImpairs(sommetsImpairs);  
        multigraphe.addAll(arbreCouvrantMin);
        multigraphe.addAll(sommetsImpairsAppariés);  //Nous obtenons un graphe eulérien à 0 sommets impairs
        MonComposant.setListeParcours(multigraphe);
    
      //System.out.println("Taille:" + sommetsImpairs.size()); 
        cycleEulerien = Hierholzer(multigraphe);
        int i = 1;
        for(Arete a : cycleEulerien){
            System.out.println(i+": " +"("+ a.GetP1().indice+"/"+a.GetP2().indice+")");
            i++;
        }
        PointCoordonnee actuel = cycleEulerien.get(0).GetP1(); // Le point de départ
        circuitHamiltonien.add(actuel);

        for (Arete arete : cycleEulerien) { //On récupère les sommets parcourus un à un par le cycle eulerien (en évitant les doublons)
            PointCoordonnee suivant;
            if (arete.GetP1().equals(actuel)) {
                suivant = arete.GetP2();
            } 
            else {
                suivant = arete.GetP1();
            }

            if (!circuitHamiltonien.contains(suivant)) {
                circuitHamiltonien.add(suivant);
            }
            actuel = suivant; // Avancer au prochain sommet
        }
        circuitHamiltonien.add(circuitHamiltonien.get(0)); //On ajoute le sommet de départ à la fin pour faire un circuit
     
        
    }
    
    private static ArrayList<Arete> Hierholzer(ArrayList<Arete> aretes) {
        Stack<PointCoordonnee> pile = new Stack<>();
        ArrayList<PointCoordonnee> parcours = new ArrayList<>();
        ArrayList<Arete> copieAretes = new ArrayList<>(aretes); // Pour éviter de modifier l'original

        // Choisir un point de départ (par exemple, premier sommet d'une arête)
        PointCoordonnee depart = copieAretes.get(0).GetP1();
        pile.push(depart);

        while (!pile.isEmpty()) {
            PointCoordonnee sommetActuel = pile.peek();
            Arete prochaineArete = trouverProchaineArete(copieAretes, sommetActuel);

            if (prochaineArete != null) {
                copieAretes.remove(prochaineArete);

                // Trouver l'autre extrémité
                PointCoordonnee suivant = prochaineArete.GetP1().equals(sommetActuel) 
                                          ? prochaineArete.GetP2() 
                                          : prochaineArete.GetP1();
                pile.push(suivant);
            } else {
                // Aucun chemin à partir de sommetActuel
                parcours.add(pile.pop());
            }
        }

        // Maintenant, construire la liste des arêtes à partir du parcours de sommets
        ArrayList<Arete> cycleEulerien = new ArrayList<>();
        for (int i = 0; i < parcours.size() - 1; i++) {
            cycleEulerien.add(new Arete(parcours.get(i), parcours.get(i + 1)));
        }

        return cycleEulerien;
    }
    
    
     private static Arete trouverProchaineArete(ArrayList<Arete> aretes, PointCoordonnee actuel) {
    for (Arete arete : aretes) {
        if (arete.GetP1().equals(actuel) || arete.GetP2().equals(actuel)) {
            return arete; // Retourne la première arête qui contient actuel
        }
    }
    return null; // Si aucune arête ne contient actuel
}
    
    
    private static boolean aDesAretesRestantes(PointCoordonnee point, ArrayList<Arete> aretes) {
    // Vérifier s'il existe encore des arêtes reliées au point 
        for (Arete arete : aretes) {
            if (arete.GetP1().equals(point) || arete.GetP2().equals(point)) {
                return true;
            }
        }
        return false;
    }
    
    
    private static ArrayList<Arete> apparierSommetsImpairs(ArrayList<PointCoordonnee> sommetsImpairs){ //ArrayListe de sommets impairs
        ArrayList<Arete> aretes = new ArrayList<>();
    
        while (sommetsImpairs.size() > 1) {
            PointCoordonnee p1 = sommetsImpairs.get(0);
            PointCoordonnee pPlusProche = null;
            double distanceMin = Double.MAX_VALUE;

            // Trouver le plus proche
            for (int i = 1; i < sommetsImpairs.size(); i++) {
                PointCoordonnee p2 = sommetsImpairs.get(i);
                double dist = Distances.GetDistance(p1, p2);
                if (dist < distanceMin) {
                    distanceMin = dist;
                    pPlusProche = p2;
                }
            }

            // Ajouter l'arête
            aretes.add(new Arete(p1, pPlusProche));

            // Enlever les deux sommets du tableau
            sommetsImpairs.remove(pPlusProche);
            sommetsImpairs.remove(p1);
        }

        return aretes;
    }
    
    
    public static ArrayList<PointCoordonnee> trouverSommetsImpairs(ArrayList<Arete> arbre) {
        HashMap<Integer, Integer> compteur = new HashMap<>();

        // Compter le degré de chaque sommet
        for (Arete arete : arbre) {
            int id1 = arete.GetP1().getIndice();
            int id2 = arete.GetP2().getIndice();

            compteur.put(id1, compteur.getOrDefault(id1, 0) + 1);
            compteur.put(id2, compteur.getOrDefault(id2, 0) + 1);
        }

        // Chercher les sommets impairs
        ArrayList<PointCoordonnee> sommetsImpairs = new ArrayList<>();
        for (int id : compteur.keySet()) {
            if (compteur.get(id) % 2 != 0) {
                // Trouver le PointCoordonnee correspondant
                for (PointCoordonnee p : MonComposant.GetListeOriginale()) {
                    if (p.getIndice() == id) {
                        sommetsImpairs.add(p);
                    }
                }
            }
        }

        return sommetsImpairs;
    }
    
    public static ArrayList<Arete> Prim(){
        //Initialisation
        ArrayList<PointCoordonnee> liste = MonComposant.GetListeOriginale(); //Liste contenant tous les sommets
        ArrayList<Double> poidsMinSommet = new ArrayList<Double>(); //Liste contenant le poids de chaque sommet
        ArrayList<PointCoordonnee> predecesseurSommet = new ArrayList<PointCoordonnee>(); //Liste contenant le prédecesseur de chaque sommet
        ArrayList<PointCoordonnee> sommetsATraiter = new ArrayList<PointCoordonnee>(MonComposant.GetListeOriginale()); //Liste contenant les sommets non traités
        ArrayList<Arete> arbreCouvrant = new ArrayList<>(); 
        for(PointCoordonnee p : liste){
            poidsMinSommet.add(Double.POSITIVE_INFINITY);
            predecesseurSommet.add(null);
        }
        //Fin de l'initialisation
       
        PointCoordonnee sommetTraite = liste.get(0); //Par défaut, on traite le premier sommet
        PointCoordonnee predecesseur;
        sommetsATraiter.remove(sommetTraite); 
      
        double poidsActuel;
        double poidsNouv;
        int indiceSommet; //L'indice du sommet parcouru dans la boucle
        int indiceSommetMin = 1; //L'indice du sommet avec le poids le plus petit
        double poidsMin = Double.POSITIVE_INFINITY; //Le poids le plus petit associé au sommet
        while(!(sommetsATraiter.isEmpty())){ //On fait n-1 étapes
            for(PointCoordonnee sommet : sommetsATraiter){  //Pour chaque sommet non traité, on met à jour les distances si nécessaire  
                indiceSommet = sommet.indice-1;
                poidsActuel = poidsMinSommet.get(indiceSommet);
                poidsNouv = Distances.GetDistance(sommetTraite, sommet);
                if(poidsNouv < poidsActuel){ //Si le poids entre le sommet traité et le sommet parcouru est meilleur que l'ancien
                    predecesseurSommet.set(indiceSommet, sommetTraite);  //Le prédecesseur devient le sommet traité
                    poidsMinSommet.set(indiceSommet, poidsNouv);  //La distance devient le poids de l'arrête entre le sommet traité et le sommet parcouru
                }
                if(poidsMin > poidsMinSommet.get(indiceSommet)){  //On recherche en même temps l'indice du sommet avec le poids le plus petit
                        poidsMin = poidsMinSommet.get(indiceSommet);
                        indiceSommetMin = sommet.indice-1;
                }
            }
            predecesseur = predecesseurSommet.get(indiceSommetMin);
            sommetTraite = liste.get(indiceSommetMin);
            sommetsATraiter.remove(sommetTraite);
            arbreCouvrant.add(new Arete(predecesseur, sommetTraite));
            poidsMin = Double.POSITIVE_INFINITY; 
            
        }
        MonComposant.setListeParcours(arbreCouvrant);
        return arbreCouvrant;
    }
}