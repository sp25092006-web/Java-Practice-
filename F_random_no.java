
import java.util.Random;    //include Random library or use *


public class F_random_no {
    public static void main(String[] args) {
        
        //random numbers INTs

        Random random =new Random();

        int number = random.nextInt();    // range +- 2 billion 
        System.out.println(number);

        int number1 = random.nextInt(1,10);    // range 1 to 10 
        System.out.println(number1);

        int number2 = random.nextInt(-10,-1);    // range -10 to -1
        System.out.println(number2);


        //random numbers DOUBLES
        double decimal  = random.nextDouble();   
        System.out.println(decimal);


        //randam BOOLEAN
        Boolean isHead = random.nextBoolean();  
        System.out.println(isHead);
        if(isHead){
            System.out.println("HEADS");
        }
        else{
            System.out.println("TAILS");
        }





    }
}
