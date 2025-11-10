/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package caicultor;
import java.util.Scanner;
public class Caicultor {

   
    public static void main(String[] args) {
   // calculating the area of circle 
  final double PI=3.1415926535897932;
        double r=80;
        double a = r*r*PI;
         System.out.println("here is Ahmads circle srea acourding his ridus =" +a);
       // in another way 
       Scanner sc = new Scanner(System.in);
        System.out.println("give me your raduis");  
        int ra = sc.nextInt();
        double ar = ra*ra*PI;
        System.out.println("here is your area acording your ridus = "  + ar);
    }
    
}
