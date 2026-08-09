
import java.util.Scanner;

public class project1 {
    public static void main(String[] args) {
        

         // MAD LIBS GAME 

         Scanner s= new Scanner(System.in);

         String adjective1; 
         String noun;
         String adjective2;
         String verb1;
         String adjective3;

         System.out.print("Enter Adjective (description) : ");
         adjective1 = s.nextLine();
         System.out.print("Enter Noun (animal /person) : ");
         noun = s.nextLine();
         System.out.print("Enter Adjective (description) : ");
         adjective2 = s.nextLine();
         System.out.print("Enter Verb (-ing) : ");
         verb1 = s.nextLine();
         System.out.print("Enter Adjective (description) : ");
         adjective3 = s.nextLine();     

         System.out.println("\nToday I went to a " + adjective1 + " zoo.");
         System.out.println("In an exibit, I saw a "+ noun + ".");
         System.out.println(noun +" was "+ adjective2 +" and " + verb1 +"!");
         System.out.println("I was "+ adjective3 + "!");
         
         s.close();


    }
}
