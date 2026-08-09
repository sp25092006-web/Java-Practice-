public class Q_break_Continue {
    public static void main(String[] args) {
        
        //break =  break out of loop(stop)
        //continue = skip current iterration of a loop(skip)

        for ( int i =1 ; i<10 ; i++){

            if( i==8){   // stops at n=8
                System.out.println("Stop");
                break;
            }
            
            else if (i==4){   //skips the no. 4
                System.out.println("SKIPPED");
                continue;
            }
            System.out.println(i);
        }
    }
}
