
package advanced.math.lesrning;

import java.util.Scanner;

public class AdvancedMathLesrning {


    public static void main(String[] args) {
        // Q3 a  subtraction quiz loop give five question and then check how mach it is true and false ( from loop
        Scanner input = new Scanner ( System.in);
        System.out.println(" how mach qiustion do you have ???");
        int numofQ =input.nextInt();
        int count=0,correctcount=0;
        String output= "";
        while(count<numofQ){
        int num1 =(int) (Math.random()*10);
        int num2 =(int) (Math.random()*10);
        if(num1> num2){ int temp= num1;
        num1 = num2;
                num2 = temp;
                } 
        
        System.out.println(" wath is " + num2 + " - " + num1 + " =   ? ");
        int ansawer =input.nextInt();
        if (ansawer == num2-num1  ){ 
            System.out.println( " it is correct ");   correctcount++;
        }
        else {
            System.out.println(  " you are wrong !!!   it should be  " + (num2-num1) );
        } 
        count++;
        output += "\n" +num2+ "-" + num1+ "="+ ansawer+( (num2-num1==ansawer)? " correct" : " wrong" );
        
    }
         System.out.println( " the correct ansawer is " + correctcount + output);  
    } 
}
