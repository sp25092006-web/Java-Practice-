
import java.util.Scanner;

public class P_forloop {
    public static void main(String[] args) throws InterruptedException {
        
        //for loops =execute some code for specific times

        for(int i=0; i<10;i+=2){
            System.out.print(i +" HELLO");
        }
//for seprate line use "println"
        for(int i=10; i>0;i-=2){
            System.out.print(i +" HELLO");
        }
        System.out.println("");


        Scanner s= new Scanner(System.in);
        System.out.print("Enter no. times to repeat : ");
        int loop = s.nextInt();

        for ( int j = 1; j<loop+1 ; j++){
            System.out.print(j+",");
        }

        System.out.println("");

        //Countdown

        int start= 10;
        for (int d=start;d>0;d--){
            System.out.println(d);
            Thread.sleep(1000);
        }
        System.out.println("Happy Diwali");
        
        s.close();

    }
}
