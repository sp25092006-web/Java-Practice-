
import java.util.Scanner;

public class project5 {
    public static void main(String[] args) {
        
        //temp converter
        Scanner s = new Scanner(System.in);
        
        double temp;
        double newtemp;
        String unit;

        System.out.print("Enter temp : ");
        temp = s.nextDouble();

        System.out.print("Convert to celcius or fahrenheit? (C or F) : ");
        unit = s.next().toUpperCase();    //use only next()

        newtemp=(unit.equals("C")) ?  (temp -32) * 5/9  : (temp* 5/9)+32;
       
        System.out.printf("%.1f%s",newtemp,unit);
        s.close();
    }    
}
