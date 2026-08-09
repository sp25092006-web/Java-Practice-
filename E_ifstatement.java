
import java.util.Scanner;

public class E_ifstatement {
    public static void main(String[] args) {
        

        // if statement (performs a block of code if condition true)


        Scanner s = new Scanner(System.in);

        String name;
        int age;
        boolean student;

        System.out.print("Enter your name : ");
        name =s.nextLine();

        System.out.print("Enter your age : ");
        age =s.nextInt();

        System.out.print("Enter Student true/false : ");
        student =s.nextBoolean();
        s.nextLine();



        // emoggies->>> win+;
        //GRP 1 for name 
        if(name.isEmpty()){
            System.out.println("You didn't enter the name 🙋‍♂️ ");
        }
        else{
            System.out.println("HELLO " +name);
        }



        //GRP 2 for age
        if (age >=18 && age<65){
            System.out.println("ADULT 🧑");
        }

        else if(age <18){
            System.out.println("TEEN  😁");
        }

        else if (age >=65){
            System.out.println("SENIOR  🧓");
        }


        else{
            System.out.println("INVALID  ❌");
        }


        //GRP 3 for student
        if(student){
            System.out.println("You are student  🧑‍🎓");
        }
        else{
            System.out.println("Not a student");
        }

        s.close();
    }
}
