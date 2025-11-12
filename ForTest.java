
package pkgfor.test;

import java.util.Scanner;
import java.util.Random;
public class ForTest {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        
        System.out.println("write a number for i   ");
        int i  = input.nextInt();
           System.out.println("write a number for j    ");
        int j  = input.nextInt();
           System.out.println("write a number for  k  ");
        int k  = input.nextInt();
        
       System.out.println("write a number for x  ");
        int x  = input.nextInt();
       
     if ( x > 2 ){ 
         System.out.println("write a number for y  ");
        int y  = input.nextInt();
         
         if ( y > 2 ){ 
   
              int z;
             z = x+ y ; 
                          System.out.println(" z  is eqoul : " +z );

         }
     }   else 
            System.out.println(" x is eqoul to :" + x);
        if ( i > j ){
         if( i > k ) 
             System.out.println(" A ");
        }
         else 
              System.out.println(" B ");
       
        System.out.println(x) ; 
        System.out.println("        print a number here");
   int count = input.nextInt();
    boolean newLine;
    if (count % 10 == 0)
        newLine = true ; 
    else 
        newLine = false ;
        System.out.println(" here is: " + count);
    
    Random aoi = new Random();
   int round = aoi.nextInt();
   int first ;
   if ( round > 0)
   first = (int)(round % 10);
     
   else{
       first = (int)((round % 10)* (-1));
   }
   int firstt = first +10 ;
        System.out.println(" here you are "  + firstt);
        System.out.println(" how mach your weight is :");
    int weight = input.nextInt();
          System.out.println(" how mach your height is :");
    int height = input.nextInt();
    boolean a =( 50 < weight ^ height > 60  );
        System.out.println(" here you are " + a);
    }
    
}
