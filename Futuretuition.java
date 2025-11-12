
package futuretuition;

import java.util.Scanner;

public class Futuretuition {
    public static void main(String[] args) {
        //  Q5  if tuition be now 10000 and increase 7% every year in how many years it'll be doubled ( from loop)  
        Scanner input = new Scanner ( System.in);
      System.out.println(" enter tuition number  become : ");
      int will =input.nextInt();
        double tuition =10000;
        int year=0;
        while( tuition < will){
            tuition *=1.07;
            year++;
    }
        System.out.println("tuition will be doubled in " + year + " years ");
            System.out.printf("tuition will be $%.2f in %1d year " , tuition , year );
    }
}
