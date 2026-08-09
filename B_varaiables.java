public class B_varaiables {
    public static void main(String[] args) {

//VARAIABLES (a resuable container for a value) ,two types:
        //PRIMITIVES[simple values stored directly in memory(stack)] int,double,char,boolean

        int age =19;
        int year =2026 ;
        System.out.println(age+" AND "+year);

        double price = 20.20;
        double gpa =9.18;
        double temp=-12.5;
        System.out.println(price+"  "+gpa+"  "+temp);

        char grade = 'A';
        char grade2 = 'B';          //sigle quote ''
        System.out.println(grade+grade2);

        boolean isStudent =true;
        boolean isOnline =false;

        if(isStudent){
            System.out.println("HE IS A STUDENT");
            if(isOnline){
                System.out.println("STUDENT ONLINE");
            }
            else{
                System.out.println("STUDENT OFFLINE");
            }
        }
        else{
            System.out.println("NOT A STUDENT");
        }



        //REFERENCE[memory address(stack) that points to the (heap)] string,array,objects
        String name ="Code";
        String email="java@gmail.com";
        System.out.println("Hello "+name+"   "+email);


    } 
}
