package Generics;

import Strings.B;

import java.util.ArrayList;
import java.util.List;

public class A {

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("Praveen");


//        Object o = list.get(0); //alt + enter
//        System.out.println(list);

        Box b1 = new Box();

        b1.setKey(10);
        b1.setvalue("one");



        System.out.println(b1.getkey());
        System.out.println(b1.getvalue());


    }
}
