/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lecturecoordonees;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author p2400407
 */
public class LectureCoordonnees {
    
    private static ArrayList<PointCoordonnee> liste;

    public static void main(String[] args) {
        Fichier fic = new Fichier();

        liste = lectureFichier(fic);
        //liste = genererLieuxAleatoires();
              
        
        //affichage des points 
        int nb_points = liste.size();
        /*
        System.out.println(nb_points);
        for (int i=0; i<liste.size(); i++){
            System.out.println(liste.get(i));
        }
        */
           
        MaFenetre mf = new MaFenetre(liste);
        
     
        /* Affiche la matrice d'adjacence
       for(int i=0; i<liste.size(); i++){
           System.out.println("P"+(i+1)+":");
           for(Double p : Distances.matriceAdjacence.get(i)){
               System.out.print(p);
               System.out.print("/");
           }
           System.out.println("");
       }
       */
        
        /*
        //génère et affiche une liste de points aléatoires
        ArrayList<PointCoordonnee> pointsAleatoires = genererLieuxAleatoires();
        for (PointCoordonnee point : pointsAleatoires) {
            System.out.println(point);
        }
        */
        /*
        PointCoordonnee p26 = null;
        PointCoordonnee p202 = null;
        PointCoordonnee p35 = null;
        for(PointCoordonnee p : MonComposant.GetListeEchelle()){
            if(p.indice == 26){
                p26= p;
            }
            else if(p.indice == 202){
                p202 = p;
            }
            else if(p.indice == 35){
               p35 = p;
            }
        }
        System.out.println("L'index : "+ p26.indice);
        System.out.println("L'index : "+ p202.indice);
        System.out.println("L'index : "+ p35.indice);
        System.out.println(Distances.GetDistance(p26, p202));
        */
        ArrayList<Arete> liste = MonComposant.GetListeParcours();
        int i = 0;
        for(Arete p : liste){
            System.out.println("Arete "+ i);
            System.out.println(p.GetP1() + " / "+ p.GetP2());
            i++;
        }
    }
    
    public static ArrayList<PointCoordonnee> GetListe(){
        return liste;
    }
 
    public static ArrayList<PointCoordonnee> lectureFichier(Fichier fic) {
    ArrayList<PointCoordonnee> listePoints = new ArrayList<PointCoordonnee>();
    
    try {
        FileInputStream file = new FileInputStream("test2bisbis.txt");
        Scanner scanner = new Scanner(file);
        boolean coord = false;
        
        // Lecture de l'en-tête
        while (scanner.hasNext() && coord == false) {
            String ligne = scanner.nextLine();
            String[] words = ligne.split(": ");
            
            if (words[0].equals("NAME")) {
                fic.name = words[1];
            } else if (words[0].equals("TYPE")) {
                fic.type = words[1];
            } else if (words[0].equals("COMMENT")) {
                fic.comment = words[1];
            } else if (words[0].equals("DIMENSION")) {
                fic.dimension = Integer.parseInt(words[1]);
            } else if (words[0].equals("EDGE_WEIGHT_TYPE")) {
                fic.edgeWeightType = words[1];
            } else if (words[0].equals("NODE_COORD_SECTION")) {
                coord = true;
            }
        }
        
        // Lecture des coordonnées des points
        while (scanner.hasNext()) {
            String ligne = scanner.nextLine();
            
            if (!ligne.equals("EOF")) {
                try {
                    String[] words = ligne.split("\\s+");
                    PointCoordonnee p = new PointCoordonnee();

                    if (words[0].equals("")) { // certains fichiers peuvent contenir des espaces au début de la ligne
                        p.indice = Integer.parseInt(words[1]);
                        p.latitude = Double.parseDouble(words[2]);
                        p.longitude = Double.parseDouble(words[3]);
                    } else {
                        p.indice = Integer.parseInt(words[0]);
                        p.latitude = Double.parseDouble(words[1]);
                        p.longitude = Double.parseDouble(words[2]);
                    }
                    listePoints.add(p);
                    
                } catch (NumberFormatException e) {
                    //System.out.println("erreur dans le fichier, ligne ignorée");
                    continue;
                }
            }
        }
        scanner.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    
    return listePoints;
    }
    
    public static ArrayList<PointCoordonnee> genererLieuxAleatoires(){
        Scanner ent = new Scanner(System.in);
        System.out.println("Combien de points voulez-vous générer ? ");
        int nbPoints = ent.nextInt();
        
        //intervalle
        int min = 0, max = 100;
        int range = max - min + 1;
        
        ArrayList<PointCoordonnee> pointsAleatoires = new ArrayList<>();
        for(int i = 1; i <= nbPoints; i++){
            PointCoordonnee point = new PointCoordonnee();
            point.indice = i;
            point.latitude = Math.round((Math.random() * range + min) * 100) / 100; //on arrondi au centième
            point.longitude = Math.round((Math.random() * range + min) * 100) / 100;
            pointsAleatoires.add(point);
        }
        
        return pointsAleatoires;
    }
}