/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication21;
import java.util.Scanner;
/**
 *
 * @author City Computer Store
 */
public class JavaApplication21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
             Scanner scanner = new Scanner(System.in);
        System.out.println("here is for typing");
        int N= scanner.nextInt();
        if (N ==0)System.out.println("it is zero not even nor odd ");
        else if (N%2 == 0)System.out.println("it is even ");
        
        else 
        System.out.println("   it is odd");
        scanner.close();
    }
    
}
