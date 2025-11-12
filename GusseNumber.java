
package gusse.number;

import java.util.Scanner;

public class GusseNumber {

    public static void main(String[] args) {
      //  Q2 gusse that wath is that number ( from loop)
Scanner input = new Scanner ( System.in);
int num =(int)(Math.random()*100);
int gusse =-2,k=0;
while( gusse != num){
    System.out.println(" gusse a number between 0 and 100   ? ");
    gusse = input.nextInt();
    if ( num > gusse )
        System.out.println("‍‍‍‍‍‍ ‍پایین است ‍حدث شما خیلی ");
    else if ( num !=gusse)
          System.out.println("حدث شما خیلی بزرگ است ");  k++;
}
    System.out.println("yes you sre correct " + num + " in " + k + " دفعه");
    }
    
}
