
package decemail.to.hexadecemail;

import java.util.Scanner;

public class DecemailToHexadecemail {
    public static void main(String[] args) {
        //Q6 converting Decemial to Hexadecemail (from loop)
      
        Scanner input = new Scanner( System.in);
        System.out.println("write your Decemail number ");
         int d = input.nextInt();     int k = d ;
         String hexfinal = "";
         while ( d != 0){
         int hexvalue = d%16 ; 
         char hexdigit= (hexvalue>=0 && hexvalue <=9 )?( char)(hexvalue + '0'): (char)( hexvalue - 10 + 'A');
            d/=16; 
            hexfinal += hexdigit; 
    }
          System.out.println(" your number below " + k + " in hexa decimal is  " + hexfinal);  
    }
}
