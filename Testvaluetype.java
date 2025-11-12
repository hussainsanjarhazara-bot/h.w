
package testvaluetype;

import java.util.Scanner;

public class Testvaluetype {
  
    public static double printgrade(double score){
        char k;
      if (score >= 90.0) 
          k = 'A';
      else if (score>=80.0)
          k = 'B';
      else if ( score >= 70.0)
          k ='C';
                  else if ( score>=60.0)
                   k = 'D';  
                  else 
                      k = 'E';
      return k;
      
                  }
      public static void main(String[] args) {
     Scanner input = new Scanner ( System .in);
        System.out.println("type your number  ");  
        double h =input.nextDouble();
        System.out.println(" your grade is " +(char) printgrade(h ));  
        
    }
 }
