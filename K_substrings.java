
import java.util.*;

public class K_substrings {
    public static void main(String[] args) {
        
        //  .substring() = a method used to extract a protion of a string 
        //  .substring(start,end)



        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter Email : ");
        String email = s.nextLine();

        if(email.contains("@")){
            String username = email.substring(0,email.indexOf("@"));
            String domain = email.substring(email.indexOf("@")+1);
            System.out.println("USERNAME IS : "+username);
            System.out.println("DOMAIN IS : "+domain);
        }
        else{
            System.out.println("Email should contain @");
        }



    }
}
