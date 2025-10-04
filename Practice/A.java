package Practice;
import Collection.Hashmap;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class A {

    static void findPair(int[]arr, int tar){

//        for(int i=0; i<arr.length; i++){
//            for(int j=i+1; j<arr.length; j++){
//                if(arr[i]+ arr[j]==tar){
////                    System.out.println("indexes are: "+i+","+j);
////                    System.out.println("Elements are: "+arr[i]+","+arr[j]);
////                    return new int[]{i,j};
//                }
//            }
//        }
//        return new int[]{};


//        Set<Integer> set = new HashSet<>();
//        for(Integer res : arr){
//            int complement =  tar - res;
//
//            if(set.contains(complement)){
//                System.out.println(complement + ","+ res);
//            }else {
//                set.add(res);
//            }
//        }


        Set<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++){
            int complement = tar - arr[i];

            if(set.contains(complement)){
                System.out.println();
            }
        }
    }


    public static void main(String[] args) {

        int[] arr = {2,3,4,5,6};
        int tar=5;
//      System.out.println(Arrays.toString(findPair(arr,tar)));
        findPair(arr,tar);
    }
}
