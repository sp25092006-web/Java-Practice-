
import java.util.Scanner;

public class project4 {
    public static void main(String[] args) {
        
        //Weight Converter

        Scanner s= new Scanner(System.in);

        double weight;
        double netweight;
    
        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");

        System.out.print("Choose option : ");
        int choice = s.nextInt();

        if(choice ==1 ){
            System.out.print("Enter weight in lbs : ");
            weight =s.nextDouble();
            netweight= weight*0.453592;
            System.out.println("Weight in kgs is : "+netweight );
        }
        else if(choice ==2){
            System.out.print("Enter weight in kgs : ");
            weight =s.nextDouble();
            netweight= weight*2.204662;
            System.out.printf("Weight in lbs is %.2f : ",netweight );
        }
        else{
            System.out.println("INVALID CHOICE");
        }
        s.close();

    }
}
