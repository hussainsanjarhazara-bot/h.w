
package even.or.odd;
import java.util.Scanner;


public class EvenOrOdd {

       public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc =new Scanner (System.in);
           System.out.println("type your number here =");
           int x = sc.nextInt();
           if (x%2 ==0&& x != 0 )
               System.out.println("even number");
           else if (x%2 ==1 )
               System.out.println("odd number");
           else 
               System.out.println("not even nor odd but it is zero");
                     
           // another way to recognize it 
           Scanner input =new Scanner (System.in);
           System.out.println("type here for sure");
           int z =input.nextInt();
           if (z%2 ==0 ) {
               System.out.println("the given number is even");
           if (z ==0 )
   System.out.println(" the given number is not even nor add bud it is zeero");
           } else {
               System.out.println("the  given number is odd for sure ");
           }
           
        
    }
    
}
