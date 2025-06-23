LectureCoordonnees – Optimisation de Parcours
=============================================

Ce projet Java propose une application graphique permettant de :

- Importer ou générer des points (géographiques ou euclidiens),
- Visualiser et comparer des parcours optimisés,
- Exécuter différents algorithmes TSP (Voyageur de commerce),
- Ajouter dynamiquement des points à la souris (via un clique droit),
- Appliquer des optimisations locales (2-opt, 3-opt..),
- Afficher dynamiquement les coordonnées (x/y ou lat/long) selon le type de carte.

-------------------------------------------------------------
AVANT DE D'EXECUTER LE PROGRAMME
-------------------------------------------------------------

-Assurez-vous que vous utilisez JDK 11 au minimum.
-Faites une reconstruction au propre du projet (recompilation)
-Réimportez les fichiers JUNIT dans le dossier "Test Packages" 
si vous souhaitez exécuter les tests et qu'ils ne sont plus présents.

-------------------------------------------------------------
STRUCTURE DU PROJET
-------------------------------------------------------------

LectureCoordonnees/
│
├── src/                            → Code source Java
│   └── lecturecoordonees/
│       ├── model/                 → Données et entités (PointCoordonnee, Arete…)
│       ├── algo/                  → Algorithmes et optimisation (Insertion, Christofides, TSP, 2-opt, 3-opt, ILS…)
│       ├── core/                  → Lecture, génération, distance, solution globale
│       └── vue/                   → Interfaces utilisateur Swing
│           ├── composants/             → Composants graphiques (RoundedButton, CarteGeo…)
│           └── FenêtresPrincipales/     → Fenêtres (FenetreCarte, FenetreAccueil, etc.)
│
├── src/resources/                 → Images, icônes et fichiers statiques
│
├── test/                          → Tests JUnit (validité des parcours, algorithmes…)
│
└── README.md                      → Présentation et instructions du projet

-------------------------------------------------------------
CONFIGURATION
-------------------------------------------------------------

- JDK requis       : Java 11
- Encodage projet  : UTF-8
- IDE conseillé    : NetBeans
- Librairies       : JXMapViewer2 (affichage de carte)

-------------------------------------------------------------
UTILISATION
-------------------------------------------------------------

1. Lancer le fichier LectureCoordonnees.java
2. Sur la page d'accueil, cliquer sur "Créer un parcours".
3. Sur la nouvelle interface, chosir entre :
   - Importer un fichier .tsp (format TSPLIB EUC_2D ou GEO)
   - Générer des points aléatoirement
4. Choisir un algorithme :
   - Insertion, Glouton, Christofides, Aléatoire, MeilleurParcours..
   - Optimisations possibles : 2-opt, 3-opt
5. Cliquer sur "Partir maintenant"
6. Affichage :
   - Affichage en 2D pour les coordonnées euclidiennes
   - Affichage sur carte pour les coordonnées géographiques
7. Clic droit sur la carte pour ajouter dynamiquement un point

-------------------------------------------------------------
ALGORITHMES SUPPORTÉS
-------------------------------------------------------------

- Algorithmes de construction :
  - Insertion
  - Glouton
  - Christofides
  - Aléatoire

- Optimisations :
  - 2-opt
  - 3-opt
  - Recherche locale itérée (double bridge + opt)

-------------------------------------------------------------
FONCTIONNALITÉS PRINCIPALES
-------------------------------------------------------------

- Importation de fichiers de points (euclidiens ou géographiques)
- Génération aléatoire de points
- Affichage d’une carte : mode 2D ou JxMapViewer
- Choix d’un algorithme (Insertion, Glouton, Christofides, etc.)
- Optimisation (2-opt, 3-opt, Recherche Locale, ILS)
- Ajout interactif de points via clic droit
- Affichage dynamique des coordonnées x,y ou lat,long

-------------------------------------------------------------
FONCTIONNALITÉS GRAPHIQUES
-------------------------------------------------------------

- Interface utilisateur Swing personnalisée (boutons arrondis, sidebar)
- Affichage interactif des coordonnées de la souris
- Affichage des performances comparées dans la zone de résultats
- Zoom, déplacement et centrage automatique de la carte
- Tracé graphique du parcours et des points ajoutés
- Page de visualisation des distances (dans le JMenu)
- Page d'accueil / de présentation
- Page de visualisation des lieux pour la fête des lumière

-------------------------------------------------------------
AUTEURS
-------------------------------------------------------------

- Leia Quilichini
- Emy Payet
- Jordan Amouyal

