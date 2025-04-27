/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees;

/**
 *
 * @author Jordan
 */
public class Arete {
    private PointCoordonnee p1;
    private PointCoordonnee p2;
    
    public Arete(PointCoordonnee p1, PointCoordonnee p2){
        this.p1 = p1;
        this.p2 = p2;
    }
    
   public PointCoordonnee GetP1(){
       return this.p1;
   }
   public PointCoordonnee GetP2(){
       return this.p2;
   }
   public void SetP1(PointCoordonnee p1){
      this.p1 = p1;
   }
   
    public void SetP2(PointCoordonnee p2){
      this.p2 = p2;
   }
}
