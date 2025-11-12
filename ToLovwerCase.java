

package to.lovwer.pkgcase;

import java.util.Scanner;

public class ToLovwerCase {
    public static int tolowercase(int uppercase){
       
       int uppercas;
       if (65 <= uppercase && uppercase >= 90){
         uppercas = uppercase + 32;
      return uppercas;
    }
       else {
           uppercas = uppercase -32;
           return uppercas;
       }
      
           
    }
    public static void main(String[] args) {

//        Scanner l =new Scanner(System.in);
//                System.out.println("print your lather ");
//        char la =l.
//        int i =(int)la;
int la = (int)'b';
//      char i=(char)98;        System.out.println(i);
      
        if(la>=65 && la <=90){
                System.out.println(" it is in lower case is " + (char)tolowercase(la));   
        }
        else if (la>=97 && la <=122){
        System.out.println("in uppper case is " +(char) tolowercase(la));
    }
        else 
                    System.out.println(" it is not in volid");
    }
}
