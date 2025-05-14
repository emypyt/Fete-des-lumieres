/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

/**
 *
 * @author Jordan
 */
public class Algorithmes {
    
    public static void Insertion(){
        ArrayList<PointCoordonnee> liste;
        liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> listeParcoursIntermediaire = new ArrayList<>();
        double  distancePrecedentNouv; //Stocke la distance A - Nouv
        double distanceNouvSuivant;  //Stocke la distance Nouv - B
        double distanceActuelSuivant; //Stoke la distance originale A - B
        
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
                        distancePrecedentNouv = Distances.GetDistance(listeParcoursIntermediaire.get(i-1), p); //la distance A - Nouv
                        distanceNouvSuivant = Distances.GetDistance(listeParcoursIntermediaire.get(i), p);  //la distance Nouv - B
                        distanceActuelSuivant = Distances.GetDistance(listeParcoursIntermediaire.get(i-1), listeParcoursIntermediaire.get(i)); //Stoke la distance originale A - B
                        distanceIntermediaire = (distancePrecedentNouv + distanceNouvSuivant) - distanceActuelSuivant; //Somme des 2 nouvelles distances - l'ancienne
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
            System.out.println("Algorithme Insertion");
            MonComposant.setListeParcours(listeParcoursIntermediaire); //Si la distance totale du parcours actuel est supérieur à la nouvelle distance totale, on remplace le parcours actuel par le nouveau
        }
        
    }
    
    
    public static ArrayList<PointCoordonnee> glouton(){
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
            System.out.println("Algorithme glouton");
            MonComposant.setListeParcours(meilleurCircuit);
        }
        
        return meilleurCircuit;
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
        multigraphe.addAll(sommetsImpairsAppariés); //Nous obtenons un graphe eulérien à 0 sommets impairs
      //System.out.println("Taille:" + sommetsImpairs.size()); 
        cycleEulerien = Hierholzer(multigraphe);
        PointCoordonnee actuel = cycleEulerien.get(0).GetP1(); // Le point de départ
        circuitHamiltonien.add(actuel);

        for (Arete arete : cycleEulerien) {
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
     
        if(MonComposant.GetListeParcours().isEmpty()){
            MonComposant.setListeParcours(circuitHamiltonien);
        }
        else if(Distances.CalculDistanceTotale(MonComposant.GetListeParcours()) > Distances.CalculDistanceTotale(circuitHamiltonien)){
            System.out.println("Algorithme christophides");
            MonComposant.setListeParcours(circuitHamiltonien); //Si la distance totale du parcours actuel est supérieur à la nouvelle distance totale, on remplace le parcours actuel par le nouveau
        }
        
        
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
            poidsMin = Double.POSITIVE_INFINITY;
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
             
            
        }
       
        return arbreCouvrant;
    }
       
    
    //ne marche pas :(
    public static ArrayList<PointCoordonnee> twoOpt(ArrayList<PointCoordonnee> circuitInitial){
        ArrayList<PointCoordonnee> listeOptimale = new ArrayList<>(circuitInitial);     
        boolean continuerAmeliorations = true;
        int iterations = 0;
        
        while(continuerAmeliorations && iterations < 100){ //tant que des améliorations sont encore possibles
            continuerAmeliorations = false;
            int taille = listeOptimale.size();
            iterations++;
            
            for(int i = 0; i < taille - 1; i++){
            //i correspond à la 1e arete (avec i+1)
                for(int j = i + 2; j < taille; j++){//j+2 car on commence après la 1e arete formee par les points de i (donc (i, i+1))
                    //j correspond à la 2e arete (avec j+1)

                    //on crée les arêtes originales pour pouvoir les comparer aux aretes modifiées
                    Arete arete1 = new Arete(listeOptimale.get(i), listeOptimale.get((i+1) % taille)); 
                    Arete arete2 = new Arete(listeOptimale.get(j), listeOptimale.get((j+1) % taille));
                    System.out.println("arete originale : " + arete1 + arete2);
                    /*
                    on fait modulo taille car au bout d'un moment, on va dépasser les indices possibles 
                    (on sera a l'indice 5 alors que la liste est de taille 5 par exemple)
                    du coup, on fait modulo la taille pour obtenir 0 et revenir au début de la liste comme c'est un cycle
                    */
                    
                    double poidsAnciennesAretes = arete1.GetPoids() + arete2.GetPoids();
                    
                    
                    //on crée les arêtes modifiées pour les comparer aux originales
                    Arete nouvelleArete1 = new Arete(listeOptimale.get(i), listeOptimale.get((j+1) % taille));
                    Arete nouvelleArete2 = new Arete(listeOptimale.get(j), listeOptimale.get((i+1) %taille));
                    System.out.println("arete nouvelle : " + nouvelleArete1 + nouvelleArete2);

                    double poidsNouvellesAretes = nouvelleArete1.GetPoids() + nouvelleArete2.GetPoids();


                    if(poidsNouvellesAretes < poidsAnciennesAretes){ //si c'est intéressant = si le coût est plus faible
                        //on inverse la sous-liste entre i+1 et j
                        int debut = i+1, fin = j;
                        while(debut < fin){ //tant qu'on a pas fait tout l'intervalle
                            PointCoordonnee temp = listeOptimale.get(debut);
                            listeOptimale.set(debut, listeOptimale.get(fin)); //on met le point de fin au début
                            listeOptimale.set(fin, temp); //on met le point de début à la fin
                            debut++; //on resserre l'intervalle
                            fin--;
                        }
                        continuerAmeliorations = true;
                    }
                }
            }
        }
        /*
        if(MonComposant.GetListeParcours().isEmpty()){
            MonComposant.setListeParcours(listeOptimale);
        }
        else if(Distances.CalculDistanceTotale(MonComposant.GetListeParcours()) > Distances.CalculDistanceTotale(listeOptimale)){
            MonComposant.setListeParcours(listeOptimale);
        }
        */
        return listeOptimale;
    }
    
    /*
    ArrayList<PointCoordonnee> circuitGlouton = Algorithmes.glouton();
        System.out.println("glouton : " + circuitGlouton);
        ArrayList<PointCoordonnee> circuitOptimal = Algorithmes.twoOpt(circuitGlouton);
       
        System.out.println("twoopt : " + circuitOptimal);
        
        
        
        if(MonComposant.GetListeParcours().isEmpty()){
        MonComposant.setListeParcours(circuitOptimal);
        } else if(Distances.CalculDistanceTotale(MonComposant.GetListeParcours()) > Distances.CalculDistanceTotale(circuitOptimal)){
            MonComposant.setListeParcours(circuitOptimal);
        }
    */
    
    public static ArrayList<Arete> kruskal(){
        ArrayList<PointCoordonnee> liste = MonComposant.GetListeOriginale(); //Liste contenant tous les sommets
        ArrayList<Arete> toutesLesAretes = new ArrayList<>();
        ArrayList<Arete> ACM = new ArrayList<>(); //resultat final
        
        //on extrait toutes les arêtes
        for(int i = 0; i < liste.size(); i++){
            for(int j = i + 1; j < liste.size(); j++){
                Arete arete = new Arete(liste.get(i), liste.get(j));
                toutesLesAretes.add(arete);
            }
        }
        
        //on trie les arêtes dans l'ordre croissant, ce tri est très lent 
        for(int i = 0; i < toutesLesAretes.size() - 1; i++){
            double poidsMini = toutesLesAretes.get(i).GetPoids();
            int indice = i;
            for(int j = i + 1; j < toutesLesAretes.size(); j++){
                if(toutesLesAretes.get(j).GetPoids() < poidsMini){
                    poidsMini =  toutesLesAretes.get(j).GetPoids();
                    indice = j;
                }
            }
            Arete temp = toutesLesAretes.get(indice);
            toutesLesAretes.set(indice, toutesLesAretes.get(i));
            toutesLesAretes.set(i, temp);
        }
        
        //on crée les groupes de représentants
        int groupe[] = new int[liste.size()]; //on mettra dedans tous les représentants des sommets, le sommet correspond à l'indice
        for(int i = 0; i < liste.size(); i++){
            groupe[i] = i;
        }
        
        int i = 0; //indice de l'arête courante
        while(ACM.size() < liste.size() - 1 && i < toutesLesAretes.size()){ //tant que l'arbre n'est pas complet et qu'on a pas traité toutes les arêtes
            //on fait liste.size()-1 car c'est la liste des sommets et ACM la liste des arêtes et un graphe a n sommets a n-1 arêtes
            Arete areteCourante = toutesLesAretes.get(i);
            int indiceP1 = areteCourante.GetP1().indice - 1; //-1 car dans le fichier les indices commencent à 1 et on est dans un tableau donc les indices commencent à 0
            int indiceP2 = areteCourante.GetP2().indice - 1;
            
            if(groupe[indiceP1] != groupe[indiceP2]){ //si les deux sommets n'appartiennent pas au même groupe
                ACM.add(areteCourante);
                int groupeASupprimer = groupe[indiceP2];
                int groupeRemplacant = groupe[indiceP1];
                
                for(int j = 0; j < groupe.length; j++){
                    if(groupe[j] == groupeASupprimer){
                        groupe[j] = groupeRemplacant;
                    }
                }
            }
            i++;
        }
        return ACM;
    }

    public static ArrayList<PointCoordonnee> aleatoire() {
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        ArrayList<PointCoordonnee> circuitAleatoire = new ArrayList<>(liste);

        Collections.shuffle(circuitAleatoire);

        if (!circuitAleatoire.isEmpty()) {
            circuitAleatoire.add(circuitAleatoire.get(0)); // fermeture du circuit
        }

        return circuitAleatoire;
    }
    
    public static void aleatoire2() { //si le shuffle n'est pas autorisé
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
        MonComposant.setListeParcours(circuit);
       
    }


}
