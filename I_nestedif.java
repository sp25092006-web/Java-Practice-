



public class I_nestedif {
    public static void main(String[] args) {

        //Nested if statement

        boolean isStudent=false;
        boolean isSenior= true;
        double price=9.98;

        if(isStudent){
            if(isSenior){
                System.out.println("Senior discount 20%");
                System.out.println("YOU GET 10% discount ");
                price *=0.7;
            }
            else{
                System.out.println("YOU GET 10% discount ");
                price *=0.9;
            }
            
        }
        else{
            if(isSenior){
                System.out.println("Senior discount 20%");
                price*=0.80;
            }
            else{
                price*=1;
            }
        }

        System.out.printf("Your price is %f\n",price);

    }
}
