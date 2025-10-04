package Collection;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {

    public static void main(String[] args) {

        Map<String, Integer>map = new HashMap<>();

        map.put("one",1);
        map.put("two", 2);
        map.put("three",3);
        map.put("four",4);

//        for(String ans : map.keySet()){
//            System.out.println(ans);
//        }
//
//        for(Integer  ans : map.values()){
//            System.out.println(ans);
//        }

        for(Map.Entry<String,Integer> entry : map.entrySet()){
            System.out.print(entry.getKey()+":"+entry.getValue()+",");
        }

    }
}
