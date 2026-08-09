
import java.util.*;

public class O_whileloop {
    public static void main(String[] args) {
        
        //While loop = repeat some code while some condition is true

        Scanner s =new Scanner(System.in);

        String name="";

        while(name.isEmpty()){
            System.out.print("ENTER NAME : ");
            name = s.nextLine();
        }

        System.out.println("HELLO "+name);
        s.close();

        while(1==1){
            System.out.println("LOOOP");   //infinite loop
        }
    }
}
