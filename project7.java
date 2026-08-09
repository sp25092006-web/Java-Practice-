
import java.util.*;

public class project7 {
    public static void main(String[] args) {
        
        //Number gussing game

        Random r = new Random();
        Scanner s= new Scanner(System.in);
        
        int guess;
        int attempts=0;
        int num = r.nextInt(1,11);
        System.out.println("NuM GuSsInG GaMe");
        System.out.println("Enter the Number from 1 -10");

        do { 
            System.out.print("Enter Guess : ");
            guess = s.nextInt();
            attempts++;

            if(guess<num){
                System.out.println("Too low try again");
            }
            else if(guess>num){
                System.out.println("Too High try again");
            }
            else{
                System.out.println("CORRECT the no. is "+ num);
                System.out.println(" ## ATTEMPTS YOU TOOK : "+attempts);
            }

        } while (guess != num);
        
        s.close();

    }
}
