
package clock;
import  java.util.Scanner;

public class Clock {

    public static void main(String[] args) {
      //I want to make a clack which changes second to hour .minate .remainder seconds
      Scanner sc =new Scanner (System.in);
        System.out.println("welcome to java clock we will change your second to hour . minute.remiander  secndo ");
        System.out.println("type your first seconds ");
        int t = sc.nextInt();
        int h = t / 3600 ;
        System.out.println( h+ "hours");
        int s = t%3600 ;
        int m = s / 60 ;
        System.out.println( m+ "mintes");
        int se = s%60 ;
        System.out.println( se +"seconds ");
        sc.close();
    }
    
}
