
import java.util.Scanner;

public class project2{
    public static void main(String[] args) {
        
        //SHOPPING CART PROGRAM

        Scanner s = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency='$';
        double total;

        System.out.print("What item would you like to buy? :");
        item =s.nextLine();

        System.out.print("What is price for each? :" );
        price = s.nextInt();

        System.out.print("How many would you like? :");
        quantity=s.nextInt();

        total= price*quantity;
        System.out.println("You have bought "+item+ " for "+ total+ currency);
    }
}