package Arrays;

import java.util.Arrays;

public class findLargAndSmallEle {


   static int[] findLargAndSmallEle(int[] arr){

//       Arrays.sort(arr);
//      int[] ans = {arr[0], arr[arr.length-1]};
//
//      return ans;

       int min = arr[0], max = arr[0];
       for(int ans : arr){
           if(ans<min)min=ans;
            if(ans>max)max=ans;
       }
       return new int[]{min, max};
    }

    public static void main(String[] args) {
        int arr[] = {2,4,5,6,7,8};
        System.out.println(Arrays.toString(findLargAndSmallEle(arr)));
    }
}
