
import java.util.Scanner;

public class project6 {
    public static void main(String[] args) {
        
        //Calculator program

        Scanner s = new Scanner(System.in);

        System.out.print("Enter NUM1 : ");
        double num1 =s.nextDouble();

        System.out.print("Enter NUM2 : ");
        double num2 =s.nextDouble();

        System.out.print("Enter the Operator(+,-,/,*,^) : ");
        String operator =s.next();

        double result =0;
        switch(operator){
            case "+" -> result = num1 + num2;
            case "-" -> result = num1 - num2;
            case "*" -> result = num1 * num2;
            case "/" -> {
                if(num2==0){
                    System.out.println("Cannot divide by 0");
                }
                else{
                    result = num1 / num2;
                }
            }
            case "^" -> result = Math.pow(num1, num2);
            default -> System.out.println("Invalid op");
        }
        
        System.out.println("RESULT IS : "+ result);
        s.close();
        //set flag if donts want to display result

    }
    
}
