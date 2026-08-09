
import java.util.*;

public class R_nestedloop {
    public static void main(String[] args) {
        
        // nested loop=  loop inside another loop

        for(int i=1; i<=3;i++){
            for(int o=1; o<=8;o++){
                 System.out.print(o+" ");   //print o not i accor         
            }  
            System.out.println(" ");
       }
       System.out.println();
       System.out.println();

       
       Scanner s = new Scanner(System.in);
       
       System.out.print("Enter rows : ");
       int rows = s.nextInt();
       System.out.print("Enter cols : ");
       int col = s.nextInt();
       System.out.print("Enter Symbol : ");
       char symbol = s.next().charAt(0);

       for (int o = 0; o <rows; o++) {
        for (int l = 0; l < col; l++) {
            System.out.print(symbol+" ");            
        }
        System.out.println();           
       }
       

       s.close();

       
    }
}
