
package javaapplication32;

import java.util.Scanner;

public class JavaApplication32 {
 
    public static void main(String[] args) {
        
//double P =35 ,  p =3.25 , A = 8 , a = 12.8 , G = 6 , g =33 ;



String sum1 = 
       "1 3 5 7\n"+
        " 9 11 13 15 \n"+
        " 17 19 21 23 \n"+
        " 25 27 29 31";


String sum2 = 
       "2 3 6 7\n"+
        " 10 11 14 15 \n"+
        " 18 19 22 23 \n"+
        " 26 27 30 31";

String sum3 = 
       "4 5  6 7 \n"+
        " 12 13 14 15 \n"+
        " 20 21 22 23\n "+
        " 28 29 30 31";

String sum4 = 
       " 8 9 10 11 \n"+
        " 12 13 14  15 \n"+
        " 24 25 26 2\n "+
        " 28 29 30 31";

String sum5 = 
       "16 17 18 19\n"+
        " 20 21 22 23 \n"+
        "24 25 26 27\n "+
        " 28 29 30 31";
      Scanner input = new Scanner(System.in);
       int day =0 ;
      
        System.out.println("is your birthday in set1 ?\n " + sum1 + "\n enter 0 for no and 1 for yes " );
        System.out.println("  ");
        int answer = input.nextInt();
        if (answer ==1)
            day +=1;
           System.out.println("is your birthday in set1 ?\n " + sum2 + "\n enter 0 for no and 1 for yes " );
         answer = input.nextInt();
        if (answer ==1)
            day +=2;
           System.out.println("is your birthday in set1 ?\n " + sum3 + "\n enter 0 for no and 1 for yes " );
         answer = input.nextInt();
        if (answer ==1)
            day +=4;
           System.out.println("is your birthday in set1 ?\n " + sum4 + "\n enter 0 for no and 1 for yes " );
         answer = input.nextInt();
        if (answer ==1)
            day +=8;
           System.out.println("is your birthday in set1 ?\n " + sum5 + "\n  enter 0 for no and 1 for yes " );
         answer = input.nextInt();
        if (answer ==1)
            day +=16;
        System.out.println(" your birth day is :  " + day + "!");
      
        
    }
    
}
