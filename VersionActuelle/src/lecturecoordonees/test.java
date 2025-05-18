/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author jorda
 */
public class test {
   
  

    
    public static void main(String[] argv){
        ArrayList<Integer> liste = new ArrayList<>();
        liste.add(1);
        liste.add(2);
        liste.add(3);
        liste.add(4);
        liste.add(5);
        liste.add(6);
        liste.add(1);
        int k = 4;
        Collections.reverse(liste.subList(5, liste.size()));
        System.out.println(liste);
        ArrayList<Integer> temp2 = new ArrayList<>(liste.subList(k+2, liste.size()));
        
        liste.subList(k+2, liste.size()).clear();
        liste.addAll(1, temp2);
        System.out.println(liste);
    }
}
