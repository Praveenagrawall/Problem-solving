package Strings;

import java.util.Arrays;

public class B {
    public static void main(String[] args) {
        String s = "     Hello my name             is praveen              ";

        String s1 = "hello";
        String s2 = "world";

//        String s3 = "abc123xyz456";

        String s4 = "Welcome,to,java,world";

        String arr[] = s4.split(",");

        for(String p : arr){
            System.out.print(p);
         }

        System.out.println(Arrays.toString(arr));
//        System.out.println(s4);

//        System.out.println(s4)






//        System.out.println(s1.concat(" ").concat(s2));
//        System.out.print(s1.concat(" "));
//        System.out.print(0);

//        System.out.println(s1.replace('h','0'));
//        System.out.println(s.replace("Hello","ji"));

//        System.out.println(s.trim());
//        System.out.println(s.toLowerCase());
//        System.out.println(s.toUpperCase());

//        System.out.println(s3.replaceAll("\\d","0"));
//        System.out.println(s3.replaceFirst("\\d","0"));



//        System.out.println(s.length());
//        System.out.println(s.charAt(1));
//        System.out.println(s.contains("is"));
//        System.out.println(s.indexOf("e"));

//        System.out.println(s.startsWith("Hello"));
//         System.out.println(s.endsWith("praveen"));

//        System.out.println(s.substring(0,5));
//        System.out.println(s.substring(8));


    }
}

