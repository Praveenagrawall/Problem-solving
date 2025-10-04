package Collection;

import java.util.HashSet;

public class Hashset {

    public static void main(String[] args) {

        HashSet<String>set = new HashSet<>();

        set.add("one");
        set.add("two");
        set.add("three");
        set.add("four");
        set.add("five");
        set.add("six");

        set.remove("three");

        System.out.println(set.contains("two"));

        if(set.contains("six")){
            System.out.println("six is present");
        }

        for(String ans : set){
            System.out.println(ans+" ");
        }
    }
}
