public class J_stringmethods {
    public static void main(String[] args) {

        //String methods

        String name = "Alphabets and vowels" ;

        int length =name.length();                    //len of string
        char letter =name.charAt(0);            //char present at specific index
        int index =name.indexOf(" ") ;          //gives index of first occurenec of char
        int lastIndex = name.lastIndexOf("l") ;    //gives index of last occurenec of char

        String upper=name.toUpperCase();
        String lower =name.toLowerCase();
        String trim =name.trim();    //rmoves unwanted space 
        String replace = name.replace("a","o");
                

        System.out.println(length);   System.out.println(letter);
        System.out.println(index);    System.out.println(lastIndex);     
        
        System.out.println(upper);   System.out.println(lower);
        System.out.println(trim);    System.out.println(replace);

        
        
        System.out.println(name.isEmpty());
        System.out.println(name.contains("z"));   //false as z not present in name

        if(name.equals("Alphabets and vowels")){      //case sensitive
            System.out.println("String Match Found");
        }
        else{
            System.out.println("Diff Strings");
        }

        // to ignore case sensitivity use "name.equalIgnoreCase()"

        
    }
}
