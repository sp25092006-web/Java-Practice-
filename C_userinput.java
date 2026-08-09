import java.util.Scanner;

public class C_userinput {
    public static void main(String[] args) {


        //taking user inputs
        Scanner scanner =new Scanner(System.in);

        System.out.println("Enter your name");
        String name= scanner.nextLine();
       
        System.out.print("Enter your age = ");   //to remove space use only "print"
        int age = scanner.nextInt();                  
       
        System.out.println("What is your GPA : ");
        double gpa= scanner.nextDouble();

        System.out.println("Are you student(true/false) ?");
        boolean isStudent =scanner.nextBoolean();


        System.out.println("My name is "+name);
        System.out.println("My age is "+age);
        System.out.println("Your gpa is "+gpa);

        if(isStudent){
            System.out.println("Your are a Student");
        }
        else{
            System.out.println("Not a student");
        }
        

        //COMMON ISSUES  
        //when taken int,double,etc input then string use  scanner.nextLine()

        


        // CALCULATE AREA OF RECTANGLE 
        double width = 0;
        double height =0;
        double area =0;
        
        System.out.print("Enter width : ");
        width =scanner.nextDouble();

        System.out.print("Enter height : ");
        height =scanner.nextDouble();

        area = width*height;
        System.out.println(area +" cm  " + "is the area of Rectangle ");

        scanner.close();

    }
}
