

import java.util.*;

public class M_enhancedSwitches {
    public static void main(String[] args) {
        
        //enhanced Switches  = replacement to many else if statements
        Scanner s =new Scanner(System.in);
        System.out.print("Enter the DAY : ");
        String day = s.nextLine();

        // switch(day){
        //     case "Monday" -> System.out.println("Is is a Weekday");
        //     case "Tuesday" -> System.out.println("Is is a Weekday");
        //     case "Wednesday" -> System.out.println("Is is a Weekday");
        //     case "Thursday" -> System.out.println("Is is a Weekday");
        //     case "Friday" -> System.out.println("Is is a Weekday");
        //     case "Saturday" -> System.out.println("Is is a WeekEnd");
        //     case "Sunday" -> System.out.println("Is is a Holiday");
        //     default -> System.out.println(day +" is invalid ");
        // }

        //Another easy way to do above thing
        
        switch(day){
            case "Monday","Tuesday","Wednesday","Friday" -> System.out.println("WEEKDAY");
            case "Saturday","Sunday" -> System.out.println("WEEKEND");
            default -> System.out.println("Invalid");
        }
        
        s.close();

    }
}
