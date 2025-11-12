
package my.hoemework;


public class MyHoemework {

     
    public static void main(String[] args) {
        
       long totalT;
        totalT = System.currentTimeMillis();
     long totalS = (totalT)/1000 ;
     long currentS =(totalS)%60;
    long totalM =totalS/60; 
     long currentM = totalM%60;
     long totalH= totalM / 60;
     byte currentH = (byte) (totalH %24);
     
     System.out.print("current time is here" + currentH + ":" + currentM  + ":" + currentS);
     
      
    }
    
}
