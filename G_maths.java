
import java.util.Scanner;

public class G_maths {
    public static void main(String[] args) {
        
        //MATHS FUNc

        System.out.println(Math.PI);
        System.out.println(Math.E);

        double result;
        // result = Math.pow(2,4);    //pow
        // result = Math.abs(-9);          //abs   absolute value
        // result = Math.sqrt(7);
        // result = Math.round(9.333);  
        // result = Math.ceil(9.12);   // round up
        // result = Math.floor(9.99);  // round down
        // result = Math.max(10,56);
        result = Math.min(19,77);
        


        System.out.println(result);


        //Hypo of R-triangle  c=Math.sqrt(a^2+b^2)

        Scanner s =new Scanner(System.in);

        System.out.print("Enter a : ");
        double a = s.nextDouble();
        System.out.print("Enter b :");
        double b = s.nextDouble();
       
        double c = Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
        System.out.println(c);


        //circumference = 2* 3.24*r
        //area = 3.14 *math.pow(r,2)
        //vol =(4/3)* 3.14 *math.pow(r,3)

       
        System.out.print("ENTER RADIUS ");
        double r = s.nextDouble();

        double cir = 2 * Math.PI *r ;
        double area = Math.PI * Math.pow(r, 2);
        double vol= (4.0/3.0) * Math.PI * Math.pow(r, 3);

        System.out.printf("Circumference is : %fcm\n" ,cir);
        System.out.printf("Area is : %.1f\n" ,area);    //.1f let only 1 decimal pt
        System.out.printf("Volume is : %.1fcm3\n" ,vol);


        s.close();



    }
}
