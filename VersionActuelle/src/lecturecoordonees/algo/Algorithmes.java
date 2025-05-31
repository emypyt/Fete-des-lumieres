/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.algo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import lecturecoordonees.model.Arete;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;
import lecturecoordonees.core.SolutionGlobale;

/**
 * Cette classe contient plusieurs algorithmes (et des méthodes intermédiaires)
 * de construction de parcours optimisés sur un ensemble de points pour
 * rechercher le meilleur voyage.
 *
 * @author Jordan
 * @author Emy
 * @author Leia
 */
public class Algorithmes {

    /**
     * Exécute l'un des algorithmes en fonction des algorithmes de construction
     * de parcours selon le numéro fourni et met à jour la solution globale si
     * une meilleure solution est trouvée.
     *
     * @param choix le numero correspondant a l'algorithme souhaité
     */
    public static void ExecuterAlgorithme(int choix) {
        ArrayList<PointCoordonnee> parcours = null;
        switch (choix) {
            case 1:
                parcours = Insertion();
                break;
            case 2:
                parcours = glouton();
                break;
            case 3:
                parcours = ChristofidesSimplifie();
                break;
            case 4:
                parcours = aleatoire2();
                break;
            default:
                break;
        }

        if (SolutionGlobale.GetListeParcours().isEmpty()) {
            SolutionGlobale.setListeParcours(parcours);
        } else if (GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.GetListeParcours()) > GestionnaireDistances.CalculDistanceTotale(parcours)) {
            SolutionGlobale.setListeParcours(parcours); //Si la distance totale du parcours actuel est supérieur à la nouvelle distance totale, on remplace le parcours actuel par le nouveau
        }
    }

    /**
     * Génère un circuit en appliquant une méthode par insertion.
     *
     * @return listeParcoursIntermediaire, une liste de points formant le
     * circuit le plus optimal
     */
    public static ArrayList<PointCoordonnee> Insertion() {
        ArrayList<PointCoordonnee> liste;
        liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> listeParcoursIntermediaire = new ArrayList<>();
        double distancePrecedentNouv; //Stocke la distance A - Nouv
        double distanceNouvSuivant;  //Stocke la distance Nouv - B
        double distanceActuelSuivant; //Stoke la distance originale A - B

        for (int indiceDepart = 0; indiceDepart < liste.size(); indiceDepart++) { //On teste un parcours avec tous les points de départs possibles
            listeParcoursIntermediaire = new ArrayList<>();
            PointCoordonnee pointDepart = liste.get(indiceDepart);
            double distanceMin = GestionnaireDistances.GetDistance(pointDepart, liste.get(0));
            double distanceIntermediaire;
            int indexDuMin = 0;
            for (int i = 1; i < liste.size(); i++) { //On récupère le lieu le plus proche du point de départ
                distanceIntermediaire = GestionnaireDistances.GetDistance(pointDepart, liste.get(i));
                if (distanceIntermediaire < distanceMin) {
                    distanceMin = GestionnaireDistances.GetDistance(pointDepart, liste.get(i));
                    indexDuMin = i;
                }
            }
            listeParcoursIntermediaire.add(pointDepart);
            listeParcoursIntermediaire.add(liste.get(indexDuMin)); //Ajout du point le plus proche du point de départ
            listeParcoursIntermediaire.add(pointDepart); //On revient toujours au point de départ à la fin
            for (PointCoordonnee p : liste) {
                if (!(listeParcoursIntermediaire.contains(p))) { //Il ne faut pas réinsérer le point de depart
                    indexDuMin = 1;
                    listeParcoursIntermediaire.add(1, p);
                    distanceMin = GestionnaireDistances.CalculDistanceTotale(listeParcoursIntermediaire); //Distance de départ avec p inséré au début
                    listeParcoursIntermediaire.remove(p);
                    for (int i = 1; i < listeParcoursIntermediaire.size(); i++) {  //Pour chaque point à insérer, on cherche l'endroit à insérer dans listeParcours pour laquelle la distance totale est minimale
                        distancePrecedentNouv = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i - 1), p); //la distance A - Nouv
                        distanceNouvSuivant = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i), p);  //la distance Nouv - B
                        distanceActuelSuivant = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i - 1), listeParcoursIntermediaire.get(i)); //Stoke la distance originale A - B
                        distanceIntermediaire = (distancePrecedentNouv + distanceNouvSuivant) - distanceActuelSuivant; //Somme des 2 nouvelles distances - l'ancienne
                        if (distanceMin > distanceIntermediaire) {
                            indexDuMin = i;
                            distanceMin = distanceIntermediaire;
                        }
                    }
                    listeParcoursIntermediaire.add(indexDuMin, p); //Ajout du point de coordonnée p à la place qui coûte le moins cher
                }
            }
        }
        return listeParcoursIntermediaire;
    }

    /**
     * Génère un circuit en appliquant une méthode gloutonne.
     *
     * @return meilleurCircuit, une liste de points formant le circuit le plus
     * optimal
     */
    public static ArrayList<PointCoordonnee> glouton() {
        //tester si la liste est pas vide
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> meilleurCircuit = new ArrayList<>();
        double meilleurCout = Double.MAX_VALUE; //on met la valeur maximale comme meilleur cout

        for (PointCoordonnee pointDepart : liste) { //pour chaque point de départ
            ArrayList<PointCoordonnee> nonVisites = new ArrayList<>(liste); //copie de liste
            ArrayList<PointCoordonnee> circuit = new ArrayList<>();

            circuit.add(pointDepart); //on ajoute le premier point au circuit
            nonVisites.remove(pointDepart);

            PointCoordonnee pointFin = pointDepart; //on garde le point en mémoire pour fermer le circuit

            while (nonVisites.size() > 0) { //tant qu'il reste des points à visiter
                //on cherche le point le plus proche
                PointCoordonnee pointPlusProche = nonVisites.get(0);
                double distanceMin = GestionnaireDistances.GetDistance(pointDepart, pointPlusProche); //par defaut, la distance minimale est avec le 1er point

                for (PointCoordonnee pointCourant : nonVisites) {
                    double distancePointCourant = GestionnaireDistances.GetDistance(pointDepart, pointCourant);
                    if (distancePointCourant < distanceMin) {
                        distanceMin = distancePointCourant;
                        pointPlusProche = pointCourant;
                    }
                }

                circuit.add(pointPlusProche);
                nonVisites.remove(pointPlusProche);
                pointDepart = pointPlusProche;
            }

            circuit.add(pointFin); //on ferme le circuit
            double cout = GestionnaireDistances.CalculDistanceTotale(circuit);

            if (cout < meilleurCout) { //on regarde si le circuit qu'on vien de créer est meilleur que les autres
                meilleurCircuit = circuit;
                meilleurCout = cout;
            }
        }

        return meilleurCircuit;
    }

    public static ArrayList<PointCoordonnee> ChristofidesSimplifie() {
        ArrayList<Arete> arbreCouvrantMin = new ArrayList<>();
        ArrayList<Arete> multigraphe = new ArrayList<>();
        ArrayList<PointCoordonnee> sommetsImpairs = new ArrayList<>();
        ArrayList<Arete> sommetsImpairsAppariés = new ArrayList<>();
        ArrayList<Arete> cycleEulerien;
        ArrayList<PointCoordonnee> circuitHamiltonien = new ArrayList<>();
        arbreCouvrantMin = Prim();
        sommetsImpairs = trouverSommetsImpairs(arbreCouvrantMin);

        //System.out.println("Taille:" + sommetsImpairs.size());
        sommetsImpairsAppariés = appairerSommetsImpairs(sommetsImpairs);
        multigraphe.addAll(arbreCouvrantMin);
        multigraphe.addAll(sommetsImpairsAppariés); //Nous obtenons un graphe eulérien à 0 sommets impairs
        //System.out.println("Taille:" + sommetsImpairs.size()); 
        cycleEulerien = Hierholzer(multigraphe);
        PointCoordonnee actuel = cycleEulerien.get(0).GetP1(); // Le point de départ
        circuitHamiltonien.add(actuel);

        for (Arete arete : cycleEulerien) {
            PointCoordonnee suivant;
            if (arete.GetP1().equals(actuel)) {
                suivant = arete.GetP2();
            } else {
                suivant = arete.GetP1();
            }

            if (!circuitHamiltonien.contains(suivant)) {
                circuitHamiltonien.add(suivant);
            }
            actuel = suivant; // Avancer au prochain sommet
        }
        circuitHamiltonien.add(circuitHamiltonien.get(0)); //On ajoute le sommet de départ à la fin pour faire un circuit hamiltonien

        return circuitHamiltonien;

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

    /**
     * Recherche la première arête dans une liste donnée qui est connectée à un
     * point spécifié.
     *
     * @param aretes liste d'aretes
     * @param actuel point dont on cherche l'arete qui le contient
     * @return
     */
    private static Arete trouverProchaineArete(ArrayList<Arete> aretes, PointCoordonnee actuel) {
        for (Arete arete : aretes) {
            if (arete.GetP1().equals(actuel) || arete.GetP2().equals(actuel)) {
                return arete; // Retourne la première arête qui contient actuel
            }
        }
        return null; // Si aucune arête ne contient actuel
    }

    /**
     * Appaire les sommets de degrés impair en créant des arêtes entre les 
     * sommets les plus proches.
     * @param sommetsImpairs liste de sommets de degré impair
     * @return aretes, une liste d'arêtes
     */
    private static ArrayList<Arete> appairerSommetsImpairs(ArrayList<PointCoordonnee> sommetsImpairs) { //ArrayList de sommets impairs
        ArrayList<Arete> aretes = new ArrayList<>();

        while (sommetsImpairs.size() > 1) {
            PointCoordonnee p1 = sommetsImpairs.get(0);
            PointCoordonnee pPlusProche = null;
            double distanceMin = Double.MAX_VALUE;

            // Trouver le plus proche
            for (int i = 1; i < sommetsImpairs.size(); i++) {
                PointCoordonnee p2 = sommetsImpairs.get(i);
                double dist = GestionnaireDistances.GetDistance(p1, p2);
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

    /**
     * Retourne les sommets de degré impair.
     *
     * @param arbre une liste d'arêtes
     * @return sommetsImpairs, une liste contenant tous les sommets de degré
     * impair de l'arbre
     */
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
                for (PointCoordonnee p : LectureCoordonnees.GetListe()) {
                    if (p.getIndice() == id) {
                        sommetsImpairs.add(p);
                    }
                }
            }
        }

        return sommetsImpairs;
    }

    /**
     * Crée un parcours d'une liste de sommets en appliquandt l'algorithme de
     * Prim.
     *
     * @return arbreCouvrant, une liste d'arêtes modélisant le parcours optimal
     * selon l'algorithme
     */
    public static ArrayList<Arete> Prim() {
        //Initialisation
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe(); //Liste contenant tous les sommets
        ArrayList<Double> poidsMinSommet = new ArrayList<Double>(); //Liste contenant le poids de chaque sommet
        ArrayList<PointCoordonnee> predecesseurSommet = new ArrayList<PointCoordonnee>(); //Liste contenant le prédecesseur de chaque sommet
        ArrayList<PointCoordonnee> sommetsATraiter = new ArrayList<PointCoordonnee>(LectureCoordonnees.GetListe()); //Liste contenant les sommets non traités
        ArrayList<Arete> arbreCouvrant = new ArrayList<>();
        for (PointCoordonnee p : liste) {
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
        while (!(sommetsATraiter.isEmpty())) { //On fait n-1 étapes
            poidsMin = Double.POSITIVE_INFINITY;
            for (PointCoordonnee sommet : sommetsATraiter) {  //Pour chaque sommet non traité, on met à jour les distances si nécessaire  
                indiceSommet = sommet.getIndice() - 1;
                poidsActuel = poidsMinSommet.get(indiceSommet);
                poidsNouv = GestionnaireDistances.GetDistance(sommetTraite, sommet);
                if (poidsNouv < poidsActuel) { //Si le poids entre le sommet traité et le sommet parcouru est meilleur que l'ancien
                    predecesseurSommet.set(indiceSommet, sommetTraite);  //Le prédecesseur devient le sommet traité
                    poidsMinSommet.set(indiceSommet, poidsNouv);  //La distance devient le poids de l'arrête entre le sommet traité et le sommet parcouru
                }
                if (poidsMin > poidsMinSommet.get(indiceSommet)) {  //On recherche en même temps l'indice du sommet avec le poids le plus petit
                    poidsMin = poidsMinSommet.get(indiceSommet);
                    indiceSommetMin = sommet.getIndice() - 1;
                }
            }
            predecesseur = predecesseurSommet.get(indiceSommetMin);
            sommetTraite = liste.get(indiceSommetMin);
            sommetsATraiter.remove(sommetTraite);
            arbreCouvrant.add(new Arete(predecesseur, sommetTraite));

        }

        return arbreCouvrant;
    }

    /**
     * Applique un 3-opt en place sur le circuit de SolutionGlobale jusqu'à
     * stabilisation (plus aucune amélioration).
     */
    public static void threeOpt() {
        // Récupère la liste de points (le circuit) et sa taille
        ArrayList<PointCoordonnee> circuit = SolutionGlobale.GetListeParcours();
        int n = circuit.size();
        boolean amelioration;
        int iterations = 0;
        do {
            iterations++;
            amelioration = false;
            double meilleurDelta = Double.POSITIVE_INFINITY;       // Variation la plus négative trouvée
            int meilleurI = -1, meilleurJ = -1, meilleurK = -1;
            int meilleurCas = 0;            // Numéro du cas 1..6

            // Parcours exhaustif des triplets i<j<k
            for (int i = 0; i < n - 3; i++) {
                PointCoordonnee A = circuit.get(i);
                PointCoordonnee B = circuit.get(i + 1);

                for (int j = i + 2; j < n - 2; j++) {
                    PointCoordonnee C = circuit.get(j);
                    PointCoordonnee D = circuit.get(j + 1);

                    for (int k = j + 2; k < n - 1; k++) {
                        PointCoordonnee E = circuit.get(k);
                        PointCoordonnee F = circuit.get((k + 1));

                        // Coût des 3 arêtes originales
                        double ancien = GestionnaireDistances.GetDistance(A, B)
                                + GestionnaireDistances.GetDistance(C, D)
                                + GestionnaireDistances.GetDistance(E, F);

                        // Calcul des 6 cas de reconnection
                        double[] couts = new double[6];
                        // Cas 1 : inverser B
                        couts[0] = GestionnaireDistances.GetDistance(A, C)
                                + GestionnaireDistances.GetDistance(B, D)
                                + GestionnaireDistances.GetDistance(E, F);
                        // Cas 2 : inverser C
                        couts[1] = GestionnaireDistances.GetDistance(A, B)
                                + GestionnaireDistances.GetDistance(C, E)
                                + GestionnaireDistances.GetDistance(D, F);
                        // Cas 3 : inverser D
                        couts[2] = GestionnaireDistances.GetDistance(F, B)
                                + GestionnaireDistances.GetDistance(C, D)
                                + GestionnaireDistances.GetDistance(E, A);
                        // Cas 4 : inverser B et C
                        couts[3] = GestionnaireDistances.GetDistance(A, C)
                                + GestionnaireDistances.GetDistance(B, E)
                                + GestionnaireDistances.GetDistance(D, F);
                        // Cas 5 : inverser B et D
                        couts[4] = GestionnaireDistances.GetDistance(F, C)
                                + GestionnaireDistances.GetDistance(B, D)
                                + GestionnaireDistances.GetDistance(E, A);
                        // Cas 6 : inverser C et D
                        couts[5] = GestionnaireDistances.GetDistance(F, B)
                                + GestionnaireDistances.GetDistance(C, E)
                                + GestionnaireDistances.GetDistance(D, A);
                        // Recherche du meilleur Δ (coût - ancien)
                        for (int casNum = 1; casNum <= 6; casNum++) {
                            double delta = couts[casNum - 1] - ancien;
                            if (delta < meilleurDelta) {
                                meilleurDelta = delta;
                                meilleurI = i;
                                meilleurJ = j;
                                meilleurK = k;
                                meilleurCas = casNum;

                            }
                        }
                    }
                }
            }

            // Si on a trouvé une amélioration (delta négatif), on l'applique
            if (meilleurI >= 0) {
                //  System.out.println(iterations);
                appliquerThreeOpt(circuit, meilleurI, meilleurJ, meilleurK, meilleurCas);

                System.out.println("ApresApres:" + GestionnaireDistances.CalculDistanceTotale(circuit));
                amelioration = true;
            }

        } while (amelioration);

        // Met à jour le composant avec le circuit optimisé
        SolutionGlobale.setListeParcours(circuit);
    }

    /**
     * Applique in-place le move 3-opt spécifié par (i,j,k) et le numéro de cas
     * 1..6.
     */
    private static void appliquerThreeOpt(ArrayList<PointCoordonnee> circuit, int i, int j, int k, int numCas) {
        System.out.println("Avant:" + GestionnaireDistances.CalculDistanceTotale(circuit));

        // Bornes des sous-listes (avec l'index du debut inclus et l'index de fin exclus)
        int b1 = i + 1, e1 = j + 1;  //i, j, k représente l'indice de la coupure
        int b2 = j + 1, e2 = k + 1;
        int b3 = k + 1, e3 = i+1;
        int deb = b3;
        int iDebutTab = 1;
        int ii = 1;
           List<PointCoordonnee> sousListeVue = circuit.subList(deb, circuit.size());
                ArrayList<PointCoordonnee> temp = new ArrayList<>(sousListeVue);
        switch (numCas) {
            case 1:
                // inverser B
                Collections.reverse(circuit.subList(b1, e1));
                break;
            case 2:
                // inverser C
                Collections.reverse(circuit.subList(b2, e2));
                break;
            case 3:
                // inverser D
               
                sousListeVue.clear();
                sousListeVue = circuit.subList(iDebutTab, e3);
                temp.addAll(sousListeVue);
                sousListeVue.clear();   
               
                sousListeVue.clear();
                sousListeVue = circuit.subList(1, b1);
                temp.addAll(sousListeVue);
                sousListeVue.clear();
                
                Collections.reverse(temp);
                for(PointCoordonnee p : temp){
                    if(!(p != circuit.get(circuit.size()-1))){
                        circuit.add(p);
                    }
                    else{
                        
                        circuit.add(1, p);
                        i++;
                    }
                }
                
           

                break;
            case 4:
                // inverser B et C
                Collections.reverse(circuit.subList(b1, e1));
                Collections.reverse(circuit.subList(b2, e2));
                break;
            case 5:
                // inverser B et D
                Collections.reverse(circuit.subList(b1, e1));
                
                
               
               
             
                sousListeVue.clear();
                sousListeVue = circuit.subList(iDebutTab, e3);
                temp.addAll(sousListeVue);
                sousListeVue.clear();   
               
                sousListeVue.clear();
                sousListeVue = circuit.subList(1, b1);
                temp.addAll(sousListeVue);
                sousListeVue.clear();
                
                Collections.reverse(temp);
                
                for(PointCoordonnee p : temp){
                    if(!(p != circuit.get(circuit.size()-1))){
                        circuit.add(p);
                    }
                    else{
                        
                        circuit.add(1, p);
                        i++;
                    }
                }
                break;
            case 6:
                // inverser C et D
                Collections.reverse(circuit.subList(b2, e2));

                   sousListeVue.clear();
                sousListeVue = circuit.subList(iDebutTab, e3);
                temp.addAll(sousListeVue);
                sousListeVue.clear();   
               
                sousListeVue.clear();
                sousListeVue = circuit.subList(1, b1);
                temp.addAll(sousListeVue);
                sousListeVue.clear();
                
                Collections.reverse(temp);
                
                for(PointCoordonnee p : temp){
                    if(!(p != circuit.get(circuit.size()-1))){
                        circuit.add(p);
                    }
                    else{
                        
                        circuit.add(1, p);
                        i++;
                    }
                }
                break;
            default:
                // ne rien faire si casNum invalide
                break;
        }

        System.out.println("Après:" + GestionnaireDistances.CalculDistanceTotale(circuit));

    }

    /**
     * Algorithme améliorant un circuit déjà construit pour le rendre plus
     * optimal
     */
    public static void twoOpt() {
        ArrayList<PointCoordonnee> listeOptimale = new ArrayList<>(SolutionGlobale.GetListeParcours());
        boolean continuerAmeliorations = true;
        while (continuerAmeliorations) { //tant que des améliorations sont encore possibles
            continuerAmeliorations = false;
            int taille = listeOptimale.size();
            int i = 0;

            while (i < taille - 2) {
                int j = i + 2;
                PointCoordonnee A = listeOptimale.get(i);
                PointCoordonnee B = listeOptimale.get(i + 1);
                //i correspond à la 1e arete (avec i+1)
                while (j < taille - 1) {//j+2 car on commence après la 1e arete formee par les points de i (donc (i, i+1))
                    PointCoordonnee C = listeOptimale.get(j);
                    PointCoordonnee D = listeOptimale.get(j + 1);
                    double poidsAncienParcours = GestionnaireDistances.GetDistance(A, B) + GestionnaireDistances.GetDistance(C, D);
                    double poidsNouvParcours = GestionnaireDistances.GetDistance(A, C) + GestionnaireDistances.GetDistance(B, D);
                    int debut = i + 1, fin = j;
                    if (poidsNouvParcours < poidsAncienParcours) { //si c'est intéressant = si le coût est plus faible
                        //on inverse la sous-liste entre i+1 et j
                        listeOptimale = renverserSegment(debut, fin, listeOptimale); //On crée un parcours inversé entre les segments A et B
                        continuerAmeliorations = true;

                    }
                    j++;
                }
                i++;
            }
        }
        if (SolutionGlobale.GetListeParcours().isEmpty()) {
            SolutionGlobale.setListeParcours(listeOptimale);
        } else if (GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.GetListeParcours()) > GestionnaireDistances.CalculDistanceTotale(listeOptimale)) {
            SolutionGlobale.setListeParcours(listeOptimale);
        }
    }

    /**
     * Renvoie la liste de points passée en paramètre en ayant inversé les
     * segments compris entre debut et fin
     *
     * @param debut indice du début du segment à inverser
     * @param fin indice du fin du segment à inverser
     * @param liste liste avant l'échange des segments
     * @return copie, la liste de points avec les segments inversés
     */
    private static ArrayList<PointCoordonnee> renverserSegment(int debut, int fin, ArrayList<PointCoordonnee> liste) {
        ArrayList<PointCoordonnee> copie = new ArrayList<>(liste);
        // Inversion in-place sur la copie
        while (debut < fin) {
            PointCoordonnee temp = copie.get(debut);
            copie.set(debut, copie.get(fin));
            copie.set(fin, temp);
            debut++;
            fin--;
        }
        return copie;
    }

    /*
    ArrayList<PointCoordonnee> circuitGlouton = Algorithmes.glouton();
        System.out.println("glouton : " + circuitGlouton);
        ArrayList<PointCoordonnee> circuitOptimal = Algorithmes.twoOpt(circuitGlouton);
       
        System.out.println("twoopt : " + circuitOptimal);
        
        
        
        if(SolutionGlobale.GetListeParcours().isEmpty()){
        SolutionGlobale.setListeParcours(circuitOptimal);
        } else if(Distances.CalculDistanceTotale(SolutionGlobale.GetListeParcours()) > Distances.CalculDistanceTotale(circuitOptimal)){
            SolutionGlobale.setListeParcours(circuitOptimal);
        }
     */
    
    /**
     * Crée un parcours d'une liste de sommets en appliquandt l'algorithme de
     * Kruskal.
     *
     * @return ACM, une liste d'arêtes modélisant le parcours optimal selon
     * l'algorithme
     */
    public static ArrayList<Arete> kruskal() {
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe(); //Liste contenant tous les sommets
        ArrayList<Arete> toutesLesAretes = new ArrayList<>();
        ArrayList<Arete> ACM = new ArrayList<>(); //resultat final

        //on extrait toutes les arêtes
        for (int i = 0; i < liste.size(); i++) {
            for (int j = i + 1; j < liste.size(); j++) {
                Arete arete = new Arete(liste.get(i), liste.get(j));
                toutesLesAretes.add(arete);
            }
        }

        //on trie les arêtes dans l'ordre croissant, ce tri est très lent 
        for (int i = 0; i < toutesLesAretes.size() - 1; i++) {
            double poidsMini = toutesLesAretes.get(i).GetPoids();
            int indice = i;
            for (int j = i + 1; j < toutesLesAretes.size(); j++) {
                if (toutesLesAretes.get(j).GetPoids() < poidsMini) {
                    poidsMini = toutesLesAretes.get(j).GetPoids();
                    indice = j;
                }
            }
            Arete temp = toutesLesAretes.get(indice);
            toutesLesAretes.set(indice, toutesLesAretes.get(i));
            toutesLesAretes.set(i, temp);
        }

        //on crée les groupes de représentants
        int groupe[] = new int[liste.size()]; //on mettra dedans tous les représentants des sommets, le sommet correspond à l'indice
        for (int i = 0; i < liste.size(); i++) {
            groupe[i] = i;
        }

        int i = 0; //indice de l'arête courante
        while (ACM.size() < liste.size() - 1 && i < toutesLesAretes.size()) { //tant que l'arbre n'est pas complet et qu'on a pas traité toutes les arêtes
            //on fait liste.size()-1 car c'est la liste des sommets et ACM la liste des arêtes et un graphe a n sommets a n-1 arêtes
            Arete areteCourante = toutesLesAretes.get(i);
            int indiceP1 = areteCourante.GetP1().getIndice() - 1; //-1 car dans le fichier les indices commencent à 1 et on est dans un tableau donc les indices commencent à 0
            int indiceP2 = areteCourante.GetP2().getIndice() - 1;

            if (groupe[indiceP1] != groupe[indiceP2]) { //si les deux sommets n'appartiennent pas au même groupe
                ACM.add(areteCourante);
                int groupeASupprimer = groupe[indiceP2];
                int groupeRemplacant = groupe[indiceP1];

                for (int j = 0; j < groupe.length; j++) {
                    if (groupe[j] == groupeASupprimer) {
                        groupe[j] = groupeRemplacant;
                    }
                }
            }
            i++;
        }
        return ACM;
    }

    /**
     * Génère un circuit aléatoire à partir d'une liste de points en les
     * mélangeant.
     *
     * @return circuitAleatoire, une liste de points formant le circuit
     */
    public static ArrayList<PointCoordonnee> aleatoire() {
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> circuitAleatoire = new ArrayList<>(liste);

        Collections.shuffle(circuitAleatoire);

        if (!circuitAleatoire.isEmpty()) {
            circuitAleatoire.add(circuitAleatoire.get(0)); // fermeture du circuit
        }

        return circuitAleatoire;
    }

    /**
     * Génère un circuit aléatoire à partir d'une liste de points en les
     * mélangeant.
     *
     * @return circuit, une liste de points formant le circuit
     */
    public static ArrayList<PointCoordonnee> aleatoire2() { //si le shuffle n'est pas autorisé
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        PointCoordonnee pointDepart = liste.get((int) (Math.random() * liste.size()));

        ArrayList<PointCoordonnee> circuit = new ArrayList<>();
        circuit.add(pointDepart);

        ArrayList<PointCoordonnee> nonVisites = new ArrayList<>(liste);
        nonVisites.remove(pointDepart);

        while (!nonVisites.isEmpty()) {
            PointCoordonnee prochainLieu = nonVisites.get((int) (Math.random() * nonVisites.size()));

            circuit.add(prochainLieu);
            nonVisites.remove(prochainLieu);
        }
        circuit.add(pointDepart); //refermer le circuit
        return circuit;

    }

}
