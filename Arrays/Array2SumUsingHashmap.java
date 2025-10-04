package Arrays;

import java.util.HashSet;
import java.util.Set;

public class Array2SumUsingHashmap {

    static void fun(int[]arr, int tar){

    boolean found = true;
        Set<Integer> set = new HashSet<>();
        for(int num : arr){
            int complement = tar - num;

            if(set.contains(complement)){
                System.out.println("Pair found:" + num + "," + complement);
             }
            set.add(num);
        }
        if(!found){
            System.out.println("Pairs doesn't exist");
        }
     }

    public static void main(String[] args) {

        int[]arr = {1,2,3,4,5,6,7,8,9,10};
        int tar = 6;
          fun(arr,tar);
    }
}
