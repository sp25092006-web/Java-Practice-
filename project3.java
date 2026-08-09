
import java.util.*;

public class project3 {
    public static void main(String[] args) {
        
        //COMPOUND INTEREST CALC

        Scanner s =new Scanner(System.in);

        double principle;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print(("Enter the Principle amount : "));
        principle=s.nextDouble();

        System.out.print("Enter interest rate : ");
        rate =s.nextDouble() /100;

        System.out.print("Enter no. of times Compounded per yr : " );
        timesCompounded =s.nextInt();

        System.out.print("Enter no. of Years : ");
        years = s.nextInt();

        amount = principle+ Math.pow(1+rate/timesCompounded,timesCompounded*years);

        System.out.printf("The amount after %d is %.2f",years ,amount);

        s.close();
    }
}
