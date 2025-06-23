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
import java.util.Comparator;

/**
 * Cette classe contient plusieurs algorithmes (et des méthodes intermédiaires)
 * de construction de parcours optimisés sur un ensemble de points pour
 * rechercher le meilleur voyage.
 *
 * @author jordanamouyal
 * @author emypayet
 * @author leiaquilichini
 */
public class Algorithmes {

    /**
     * Exécute l'un des algorithmes en fonction des algorithmes de construction
     * de parcours selon le numéro fourni et met à jour la solution globale si
     * une meilleure solution est trouvée.
     *
     * @param choix le numero correspondant a l'algorithme souhaité
     */
    public static void ExecuterAlgorithme(String choix) {
        ArrayList<PointCoordonnee> parcours = null;
        switch (choix) {
            case "Insertion":
                parcours = Insertion();
                SolutionGlobale.setParcoursInsertion(new ArrayList<>(parcours));
                break;
            case "Glouton":
                parcours = glouton();
                SolutionGlobale.setParcoursGlouton(new ArrayList<>(parcours));
                break;
            case "Christofides":
                parcours = ChristofidesSimplifie();
                SolutionGlobale.setParcoursChristofides(new ArrayList<>(parcours));
                break;
            case "Aleatoire":
                parcours = aleatoire2();
                SolutionGlobale.setParcoursAleatoire(new ArrayList<>(parcours));
                break;
            case "OptiAlterneEtRechercheLocale":
                parcours = OptiAlterneEtRechercheLocale();
                SolutionGlobale.setParcoursOptiAlterneEtRechercheLocale(parcours);
                break;

            case "ObtenirMeilleurParcours":
                parcours = MettreAJourMeilleurParcours();
                SolutionGlobale.setMeilleurParcours(parcours);
                break;
            default:
                break;
        }
    }

    /**
     * Exécute successivement les algorithmes de construction et d'optimisation
     * du parcours, uniquement si le parcours associé est encore vide dans
     * SolutionGlobale.
     *
     * Pour chaque algorithme (Insertion, Glouton, Christofides, Aléatoire, et
     * Optimisation Alternée + Recherche Locale), cette méthode : - vérifie si
     * le parcours correspondant est manquant dans SolutionGlobale - exécute
     * l’algorithme via ExecuterAlgorithme s’il n’a pas encore été calculé
     *
     * Une fois tous les parcours disponibles, la méthode identifie celui dont
     * la distance totale est la plus courte et le retourne.
     *
     * @return le parcours ayant la plus courte distance totale parmi ceux
     * calculés
     */
    public static ArrayList<PointCoordonnee> MettreAJourMeilleurParcours() {

        //On réexecute tous les algos, même s'ils ont déjà été utilisés
        //car l'ajout de nouveaux points nécessite de recréer les parcours
        Algorithmes.ExecuterAlgorithme("Aleatoire");
        Algorithmes.ExecuterAlgorithme("Christofides");
        Algorithmes.ExecuterAlgorithme("Glouton");
        Algorithmes.ExecuterAlgorithme("Insertion");
        Algorithmes.ExecuterAlgorithme("OptiAlterneEtRechercheLocale");

        // Recherche du meilleur parcours parmi ceux déjà enregistrés
        ArrayList<PointCoordonnee> meilleur = null;
        double meilleureDistance = Double.MAX_VALUE;

        ArrayList<ArrayList<PointCoordonnee>> tousLesParcours = new ArrayList<>();
        tousLesParcours.add(SolutionGlobale.getParcoursInsertion());
        tousLesParcours.add(SolutionGlobale.getParcoursGlouton());
        tousLesParcours.add(SolutionGlobale.getParcoursChristofides());
        tousLesParcours.add(SolutionGlobale.getParcoursAleatoire());
        tousLesParcours.add(SolutionGlobale.getParcoursOptiAlterneEtRechercheLocale());

        for (ArrayList<PointCoordonnee> parcours : tousLesParcours) {
            if (parcours != null && !parcours.isEmpty()) {
                double distance = GestionnaireDistances.CalculDistanceTotale(parcours);
                if (distance < meilleureDistance) {
                    meilleureDistance = distance;
                    meilleur = parcours;
                }
            }
        }

        return meilleur;
    }

    /**
     * Génère un circuit en appliquant une méthode par insertion.
     *
     * @return listeParcoursIntermediaire, une liste de points formant le
     * circuit le plus optimal
     */
    public static ArrayList<PointCoordonnee> Insertion() {
        ArrayList<PointCoordonnee> liste = LectureCoordonnees.GetListe();
        liste.sort(Comparator.comparingInt(PointCoordonnee::getIndice)); //On trie par ordre croissant d'ID
        ArrayList<PointCoordonnee> listeParcoursIntermediaire = new ArrayList<>();
        ArrayList<PointCoordonnee> meilleurParcours = new ArrayList<>();
        double meilleureDistance = Double.POSITIVE_INFINITY;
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

            for (PointCoordonnee pointAInserer : liste) {
                if (!(listeParcoursIntermediaire.contains(pointAInserer))) { //Il ne faut pas réinsérer le point de depart
                    indexDuMin = 1;
                    listeParcoursIntermediaire.add(1, pointAInserer);
                    distanceMin = GestionnaireDistances.CalculDistanceTotale(listeParcoursIntermediaire); //Distance de départ avec pointAInserer inséré au début
                    listeParcoursIntermediaire.remove(pointAInserer);
                    for (int i = 1; i < listeParcoursIntermediaire.size(); i++) {  //Pour chaque point à insérer, on cherche l'endroit à insérer dans listeParcours pour laquelle la distance totale est minimale
                        distancePrecedentNouv = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i - 1), pointAInserer); //la distance A - Nouv
                        distanceNouvSuivant = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i), pointAInserer);  //la distance Nouv - B
                        distanceActuelSuivant = GestionnaireDistances.GetDistance(listeParcoursIntermediaire.get(i - 1), listeParcoursIntermediaire.get(i)); //Stoke la distance originale A - B
                        distanceIntermediaire = (distancePrecedentNouv + distanceNouvSuivant) - distanceActuelSuivant; //Somme des 2 nouvelles distances - l'ancienne
                        if (distanceMin > distanceIntermediaire) {
                            indexDuMin = i;
                            distanceMin = distanceIntermediaire;
                        }
                    }
                    listeParcoursIntermediaire.add(indexDuMin, pointAInserer); //Ajout du point de coordonnée pointAInserer à la place qui coûte le moins cher
                }
            }
            double distanceTotale = GestionnaireDistances.CalculDistanceTotale(listeParcoursIntermediaire); // Distance du circuit construit depuis ce point de départ
            if (distanceTotale < meilleureDistance) {  // On garde ce circuit s’il est meilleur que les précédents
                meilleureDistance = distanceTotale;
                meilleurParcours = new ArrayList<>(listeParcoursIntermediaire); // Sauvegarde du meilleur circuit global
            }
        }
        return meilleurParcours;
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

    /**
     * Applique une double phase d'optimisation pour obtenir un parcours de
     * meilleure qualité
     *
     * Étapes : 1. Vérifie que les parcours de base (aléatoire, glouton,
     * insertion, Christofides) sont bien générés. Si ce n’est pas le cas, les
     * exécute.
     *
     * 2. Compare les distances totales des quatre parcours et sélectionne le
     * meilleur.
     *
     * 3. Applique ensuite : - Une optimisation alternée combinant 2-opt et
     * 3-opt de manière répétée. - Une recherche locale itérative avec
     * perturbations (double-bridge + 2-opt).
     *
     * Le résultat est une version optimisée du meilleur parcours initial
     * détecté.
     *
     * @return Une liste de points représentant le parcours optimisé final.
     */
    public static ArrayList<PointCoordonnee> OptiAlterneEtRechercheLocale() {

        //Application algorithme optimisation
        if (SolutionGlobale.getParcoursAleatoire().isEmpty()) {
            Algorithmes.ExecuterAlgorithme("Aleatoire");
        }
        if (SolutionGlobale.getParcoursChristofides().isEmpty()) {
            Algorithmes.ExecuterAlgorithme("Christofides");
        }
        if (SolutionGlobale.getParcoursGlouton().isEmpty()) {
            Algorithmes.ExecuterAlgorithme("Glouton");
        }
        if (SolutionGlobale.getParcoursInsertion().isEmpty()) {
            Algorithmes.ExecuterAlgorithme("Insertion");
        }
        ArrayList<PointCoordonnee> parcoursAleatoire = new ArrayList<>(SolutionGlobale.getParcoursAleatoire());
        ArrayList<PointCoordonnee> parcoursGlouton = new ArrayList<>(SolutionGlobale.getParcoursGlouton());
        ArrayList<PointCoordonnee> parcoursInsertion = new ArrayList<>(SolutionGlobale.getParcoursInsertion());
        ArrayList<PointCoordonnee> parcoursChristofides = new ArrayList<>(SolutionGlobale.getParcoursChristofides());

        // Évalue le meilleur parcours de départ
        ArrayList<PointCoordonnee> meilleur = parcoursAleatoire;
        double meilleurScore = GestionnaireDistances.CalculDistanceTotale(meilleur);

        double scoreGlouton = GestionnaireDistances.CalculDistanceTotale(parcoursGlouton);
        if (scoreGlouton < meilleurScore) {
            meilleur = parcoursGlouton;
            meilleurScore = scoreGlouton;
        }

        double scoreInsertion = GestionnaireDistances.CalculDistanceTotale(parcoursInsertion);
        if (scoreInsertion < meilleurScore) {
            meilleur = parcoursInsertion;
            meilleurScore = scoreInsertion;
        }

        double scoreChristofides = GestionnaireDistances.CalculDistanceTotale(parcoursChristofides);
        if (scoreChristofides < meilleurScore) {
            meilleur = parcoursChristofides;
            meilleurScore = scoreChristofides;
        }
        // Applique l’optimisation combinée uniquement sur le meilleur
        ArrayList<PointCoordonnee> solutionOptimisee = Algorithmes.optimisationAlternee(new ArrayList<>(meilleur));

        RechercheLocaleIterative(solutionOptimisee);
        return solutionOptimisee;

    }

    /**
     * Applique une optimisation alternée sur un parcours donné à l’aide des
     * algorithmes 2-opt et 3-opt.
     *
     * L’amélioration est réalisée de manière itérative tant qu’une optimisation
     * est détectée ou que la limite de temps (60 secondes) n’est pas atteinte.
     *
     * À chaque itération : - Applique d’abord un 2-opt sur le parcours. - Si
     * aucune amélioration n’est détectée, tente un 3-opt. - Si aucune
     * amélioration avec 3-opt non plus, l’optimisation s’arrête.
     *
     * @param parcours Le parcours initial à optimiser.
     * @return Le parcours après tentative d’optimisation alternée.
     */
    public static ArrayList<PointCoordonnee> optimisationAlternee(ArrayList<PointCoordonnee> parcours) {

        boolean amelioration = true;
        double ancienCout = Double.POSITIVE_INFINITY;
        double nouveauCout = Double.POSITIVE_INFINITY;
        final long LIMITE_TEMPS = 60_000; // 60 secondes
        long tempsDepart = System.currentTimeMillis(); // Chrono début

        while (amelioration == true && (System.currentTimeMillis() - tempsDepart < LIMITE_TEMPS)) {
            ancienCout = GestionnaireDistances.CalculDistanceTotale(parcours);
            Algorithmes.twoOpt(parcours);

            nouveauCout = GestionnaireDistances.CalculDistanceTotale(parcours);

            if (ancienCout <= nouveauCout) {
                Algorithmes.threeOpt(parcours);
                nouveauCout = GestionnaireDistances.CalculDistanceTotale(parcours);
                if (ancienCout <= nouveauCout) {
                    amelioration = false;
                }

            }

        }

        return parcours;
    }

    /**
     * Applique une version simplifiée de l'algorithme de Christofides pour
     * approcher une solution au problème du voyageur de commerce.
     *
     * Étapes de l’algorithme : 1. Génère un arbre couvrant minimal à partir de
     * tous les points à l'aide de l'algorithme de Prim. 2. Identifie les
     * sommets de degré impair dans cet arbre. 3. Apparient ces sommets impairs
     * de manière gloutonne 4. Construit un multigraphe en combinant l’arbre
     * couvrant et les arêtes d’appariement. 5. Calcule un cycle eulérien à
     * partir de ce graphe (tous les sommets ont un degré pair). 6. Construit un
     * circuit hamiltonien en parcourant le cycle eulérien tout en supprimant
     * les répétitions. 7. Ferme le cycle en revenant au point de départ.
     *
     * Contrairement à la vraie version, l'algorithme fait un apparariement des
     * sommets impairs de manière gloutonne ce qui donne un algorithme moins
     * efficace que l'algorithme mais tout de même pertinent.
     *
     * @return Un circuit hamiltonien approximatif passant par tous les points
     * une seule fois.
     */
    public static ArrayList<PointCoordonnee> ChristofidesSimplifie() {
        ArrayList<Arete> arbreCouvrantMin = new ArrayList<>();
        ArrayList<Arete> multigraphe = new ArrayList<>();
        ArrayList<PointCoordonnee> sommetsImpairs = new ArrayList<>();
        ArrayList<Arete> sommetsImpairsAppariés = new ArrayList<>();
        ArrayList<Arete> cycleEulerien;
        ArrayList<PointCoordonnee> circuitHamiltonien = new ArrayList<>();
        arbreCouvrantMin = Prim();
        sommetsImpairs = trouverSommetsImpairs(arbreCouvrantMin);

        sommetsImpairsAppariés = appairerSommetsImpairs(sommetsImpairs);
        multigraphe.addAll(arbreCouvrantMin);
        multigraphe.addAll(sommetsImpairsAppariés); //Nous obtenons un graphe eulérien à 0 sommets impairs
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

    /**
     * Construit un cycle eulérien à partir d’un graphe donné contenant
     * uniquement des sommets de degré pair. Le cycle est généré à l’aide de
     * l’algorithme de Hierholzer et renvoyé sous forme de liste d’arêtes. Ce
     * cycle est utilisé dans le cadre de l’algorithme de Christofides pour
     * construire un circuit hamiltonien.
     *
     * @param aretes Liste d’arêtes du graphe eulérien
     * @return Liste d’arêtes représentant le cycle eulérien
     */
    private static ArrayList<Arete> Hierholzer(ArrayList<Arete> aretes) {
        Stack<PointCoordonnee> pile = new Stack<>();
        ArrayList<PointCoordonnee> parcours = new ArrayList<>();
        ArrayList<Arete> copieAretes = new ArrayList<>(aretes); // Pour éviter de modifier l'original

        // On choisit un point de depart (par exemple, premier sommet d'une arête)
        PointCoordonnee depart = copieAretes.get(0).GetP1();
        pile.push(depart);

        while (!pile.isEmpty()) {
            PointCoordonnee sommetActuel = pile.peek();
            Arete prochaineArete = trouverProchaineArete(copieAretes, sommetActuel);

            if (prochaineArete != null) {
                copieAretes.remove(prochaineArete);

                // On cherche l'autre extrémité
                PointCoordonnee suivant = prochaineArete.GetP1().equals(sommetActuel)
                        ? prochaineArete.GetP2()
                        : prochaineArete.GetP1();
                pile.push(suivant);
            } else {
                // Aucun chemin à partir de sommetActuel
                parcours.add(pile.pop());
            }
        }

        // on construit la liste des arêtes à partir du parcours de sommets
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
     * @return arete, la première arête qui contient actuel. null si aucune
     * arête ne contient actuel
     */
    private static Arete trouverProchaineArete(ArrayList<Arete> aretes, PointCoordonnee actuel) {
        for (Arete arete : aretes) {
            if (arete.GetP1().equals(actuel) || arete.GetP2().equals(actuel)) {
                return arete;
            }
        }
        return null;
    }

    /**
     * Appaire les sommets de degrés impair en créant des arêtes entre les
     * sommets les plus proches.
     *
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
     * Applique une recherche locale itérative pour améliorer un parcours.
     *
     * Cette méthode combine : - Un premier passage de l’algorithme 2-opt pour
     * une amélioration locale initiale. - Une boucle d’itérations combinant : -
     * Une perturbation du parcours via un double-bridge. - Une nouvelle
     * optimisation 2-opt. - L’acceptation d’une solution uniquement si elle est
     * meilleure.
     *
     * Le processus s’arrête lorsqu’aucune amélioration n’est trouvée après un
     * certain nombre de tentatives consécutives, nombre ajusté dynamiquement en
     * fonction de la taille du parcours initial.
     *
     * @param initTour Le parcours initial à optimiser. Cette liste est modifiée
     * directement pour contenir le meilleur parcours trouvé.
     */
    public static void RechercheLocaleIterative(ArrayList<PointCoordonnee> initTour) {
        // Crée une copie pour travailler proprement
        ArrayList<PointCoordonnee> meilleur = new ArrayList<>(initTour);
        twoOpt(meilleur);

        double coutMeilleur = GestionnaireDistances.CalculDistanceTotale(meilleur);

        int nbTentatives = 0;
        int maxTentatives = Math.max(30, initTour.size()); //ajusté selon la taille du problème

        while (nbTentatives < maxTentatives) {
            // Perturbation + recherche locale
            ArrayList<PointCoordonnee> candidat = new ArrayList<>(meilleur);
            doubleBridge(candidat);
            twoOpt(candidat);

            double coutCandidat = GestionnaireDistances.CalculDistanceTotale(candidat);

            if (coutCandidat < coutMeilleur) {
                meilleur = candidat;
                coutMeilleur = coutCandidat;
                nbTentatives = 0; // réinitialise si amélioration trouvée
            } else {
                nbTentatives++;
            }
        }

        // Remplit initTour avec les meilleurs résultat
        initTour.clear();
        initTour.addAll(meilleur);
    }

    /**
     * Perturbe un parcours par un double croisement de points (double bridge),
     * en modifiant la liste par effet de bord.
     *
     * @param parcours parcours, liste de points représentant un parcour déjà
     * généré
     */
    public static void doubleBridge(ArrayList<PointCoordonnee> parcours) {
        int taille = parcours.size();
        if (taille < 8) {
            // On a besoin d'au moins 8 points pour un vrai double-bridge
            return;
        }

        // 1) Choix aléatoire des 4 coupures, bien espacées
        int quart = taille / 4;
        int coupure1 = 1 + (int) (Math.random() * quart);
        int coupure2 = coupure1 + 1 + (int) (Math.random() * quart);
        int coupure3 = coupure2 + 1 + (int) (Math.random() * quart);
        int coupure4 = coupure3 + 1 + (int) (Math.random() * quart);

        // 2) On copie chaque segment dans une liste temporaire
        List<PointCoordonnee> segment1 = new ArrayList<>(parcours.subList(0, coupure1));
        List<PointCoordonnee> segment2 = new ArrayList<>(parcours.subList(coupure1, coupure2));
        List<PointCoordonnee> segment3 = new ArrayList<>(parcours.subList(coupure2, coupure3));
        List<PointCoordonnee> segment4 = new ArrayList<>(parcours.subList(coupure3, coupure4));
        List<PointCoordonnee> segment5 = new ArrayList<>(parcours.subList(coupure4, taille));

        // 3) On vide la liste d'origine et on y recolle dans l'ordre 1 → 4 → 3 → 2 → 5
        parcours.clear();
        parcours.addAll(segment1);
        parcours.addAll(segment4);
        parcours.addAll(segment3);
        parcours.addAll(segment2);
        parcours.addAll(segment5);
    }

    /**
     * Applique un 3-opt par effet de bord sur le circuit jusqu'à stabilisation
     * (plus aucune amélioration).
     *
     * @param parcours parcours, liste de points représentant un parcour déjà
     * généré. Le programme optimise le parcours en réduisant la distance totale
     * par effet de bord.
     */
    public static void threeOpt(ArrayList<PointCoordonnee> parcours) {
        // Récupère la liste de points (le circuit) et sa taille
        ArrayList<PointCoordonnee> circuit = parcours;
        int n = circuit.size();
        boolean amelioration;
        int iterations = 0;
        final long TEMPS_LIMITE_MS = 20_000; // Limite de temps fixée à 20 secondes
        long debut = System.currentTimeMillis();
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
                            if ((delta < meilleurDelta) && (delta < 0)) {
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
                appliquerThreeOpt(circuit, meilleurI, meilleurJ, meilleurK, meilleurCas);

                if ((System.currentTimeMillis() - debut >= TEMPS_LIMITE_MS)) {
                    amelioration = false; //Si on a dépassé le temps limite, on arrête la fonction
                } else {
                    amelioration = true;
                }

            }

        } while (amelioration);

    }

    /**
     * Applique une opération Three-Opt sur le circuit courant, en découpant le
     * circuit en trois sous-listes puis en les reconnectant (avec possibilité
     * d’inversion) selon le cas spécifié.
     *
     * @param circuit Liste des PointCoordonnee qui décrivent l’ordre actuel du
     * circuit. La position 0 (premier élément) est considérée comme « début »
     * contient le sommet de départ.
     * @param i Indice du premier point de coupure (0 ≤ i < circuit.size()-3).
     * @param j Indice du deuxième point de coupure (i < j < circuit.size()-2). 
     * @param k Indice du troisième point de coupure (j < k < circuit.size()-1). 
     * @param numCas Numéro de cas (1 à 6) qui détermine quelle(s) sous-liste(s)
     * seront inversées :
     */
    private static void appliquerThreeOpt(ArrayList<PointCoordonnee> circuit, int i, int j, int k, int numCas) {

        // Bornes des sous-listes (avec l'index du debut inclus et l'index de fin exclus)
        int b1 = i + 1, e1 = j + 1;  //i, j, k représente l'indice de la coupure
        int b2 = j + 1, e2 = k + 1;
        int b3 = k + 1, e3 = i + 1;

        PointCoordonnee debut = circuit.get(0);

        ArrayList<PointCoordonnee> partieB = new ArrayList<>(circuit.subList(b1, e1));
        ArrayList<PointCoordonnee> partieC = new ArrayList<>(circuit.subList(b2, e2));
        ArrayList<PointCoordonnee> partieD = new ArrayList<>(circuit.subList(b3, circuit.size()));
        partieD.addAll(circuit.subList(1, b1));
        circuit.clear();

        switch (numCas) {
            case 1:
                // inverser B
                Collections.reverse(partieB);
                break;
            case 2:
                // inverser C
                Collections.reverse(partieC);
                break;
            case 3:
                // inverser D

                Collections.reverse(partieD);
                break;
            case 4:
                // inverser B et C
                Collections.reverse(partieB);
                Collections.reverse(partieC);
                break;
            case 5:
                // inverser B et D
                Collections.reverse(partieB);
                Collections.reverse(partieD);

                break;
            case 6:
                // inverser C et D
                Collections.reverse(partieC);
                Collections.reverse(partieD);
                break;
            default:
                // ne rien faire si casNum invalide
                break;
        }
        // On a déjà extrait partieB, partieC, partieD, et vidé 'circuit'
        // On ajoute d’abord le sommet fixe « debut » :
        circuit.add(debut);

        // On cherche la position de « debut » dans partieD :
        int debutIndex = partieD.indexOf(debut);

        // On ajoute tous les points de D situés après « debut » dans partieD
        for (int idx = debutIndex + 1; idx < partieD.size(); idx++) {
            circuit.add(partieD.get(idx));
        }

        // On colle ensuite toute la sous-liste B (dans l’ordre éventuel inversé)
        for (PointCoordonnee p : partieB) {
            circuit.add(p);
        }

        // Puis on colle toute la sous-liste C
        for (PointCoordonnee p : partieC) {
            circuit.add(p);
        }

        // Enfin, on boucle sur D depuis le début jusqu’à « debut » (inclus) pour refermer le circuit
        for (int idx = 0; idx <= debutIndex; idx++) {
            circuit.add(partieD.get(idx));
        }
    }

    /**
     * Algorithme améliorant un circuit déjà construit pour le rendre plus
     * optimal
     *
     * @param parcours parcours, liste de points représentant un parcour déjà
     * généré. Le programme optimise le parcours en réduisant la distance totale
     * par effet de bord.
     */
    public static void twoOpt(ArrayList<PointCoordonnee> parcours) {
        ArrayList<PointCoordonnee> listeOptimale = new ArrayList<>(parcours);
        boolean continuerAmeliorations = true;
        int nbIterations = 0;
        while (continuerAmeliorations && (nbIterations < 100000)) { //tant que des améliorations sont encore possibles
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
                    nbIterations++;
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
        parcours.clear();
        parcours.addAll(listeOptimale);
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
