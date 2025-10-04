package Practice;

import java.lang.reflect.Array;

public class SecondMax {

    public static int findMax(int[] arr, int max){

        for(int i=0; i<arr.length; i++){
             if(arr[i] > max){
                 max = arr[i];
             }
        }
        return max;
    }

    public static void main(String[] args) {
        int[]arr = {1,3,4,5,6,26,3,6,4};
        int max = Integer.MIN_VALUE;
        int ans = findMax(arr,max);


        for(int i=0; i<arr.length; i++){
            if (arr[i]==ans){
                arr[i]= Integer.MIN_VALUE;
            }
        }

        System.out.println(findMax(arr,max));
    }
}
