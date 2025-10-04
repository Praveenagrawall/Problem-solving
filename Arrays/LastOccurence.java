package Arrays;

import java.util.HashSet;
import java.util.Set;

public class LastOccurence {

    static int lastOccurence(int[] arr, int target){

 Set<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++){
            if(arr[i]>2){
              set.add(arr[i]);
            }
        }
        return set.size();
    }

    public static void main(String[] args) {

        int[] arr = {2,5,7,8,4,2,4,2,6,2,6,8,5};
        int target = 2;


        System.out.println(lastOccurence(arr,target));
    }
}
