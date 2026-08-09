

public class H_printf {
    public static void main(String[] args) {
        
        //printf(method use to format output)

        // %[flag][width][.precision][specifier-char]

        String name ="Codejava";
        char firstletter ='C';
        int age =12;
        double h= 44.9;
        boolean isStudent =true;

        System.out.printf("Hello %s\n",name);
        System.out.printf("Your name start with &c\n",firstletter);
        System.out.printf("you are %d years old\n",age);
        System.out.printf("You are %f inches tall\n",h);
        System.out.printf("Student : %b\n",isStudent);

        System.out.printf("%s is %d years old\n",name,age);

        //precision

        double p1=2.27656;
        double p2=889.866;
        double p3= -63.353365643;

        System.out.printf("%.3f\n",p1);
        System.out.printf("%.2f\n",p2);
        System.out.printf("%.1f\n",p3);         
         System.out.println();
        System.out.printf("%+.3f\n",p1);   // += output a plus
        System.out.printf("%,.2f\n",p2);   // , = grouping char
        System.out.printf("%(.1f\n",p3);   // ( = -ve no. in ()
          System.out.println();       
        System.out.printf("% .3f\n",p1);   // space = display - if -ve ,space if +ve 
        System.out.printf("% .2f\n",p2);
        System.out.printf("% .1f\n",p3);


        //width
        //0 = zero padding
        //number = right justified padding
        // -ve no. = left justified padding 

        int id1 =1;
        int id2=22;
        int id3=333;
        int id4=4444;

        System.out.printf("%04d\n",id1);
        System.out.printf("%04d\n",id2);
        System.out.printf("%04d\n",id3);
        System.out.printf("%04d\n",id4);

        System.out.printf("%4d\n",id1);
        System.out.printf("%4d\n",id2);
        System.out.printf("%4d\n",id3);
        System.out.printf("%4d\n",id4);

        System.out.printf("%-4d\n",id1);
        System.out.printf("%-4d\n",id2);
        System.out.printf("%-4d\n",id3);
        System.out.printf("%-4d\n",id4);





    }
}
