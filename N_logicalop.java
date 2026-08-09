
import java.util.Scanner;

public class N_logicalop {
    public static void main(String[] args) {
        
        //Logical Operator
        // && = AND  
        // || = OR
        //  ! =NOT

       /* double temp =90;
        boolean isSunny =false;

        if (temp <=30 && temp>=0 && isSunny){
            System.out.println("GOOOD WEATHER");
            System.out.println("SUNNY");
        }
        else if (temp <=30 && temp>=0 && !isSunny){
            System.out.println("NOT SUNNY");
        }
        else if (temp>30 || temp<0){
            System.out.println("BAD WEATHER");
        }     
        */


        Scanner s = new Scanner(System.in);
        System.out.print("ENTER USERNAME : ");
        String username= s.nextLine();

        if (username.length()<4 || username.length() >12){
            System.out.println("Username should be 4-12 chars");
        }
        else if(username.contains(" ") || username.contains("_")){
            System.out.println("Username should not contain spaces,underscores");
        }
        else{
            System.out.println("WELCOME : "+username);
        }

        s.close();
        
    
    }
}
