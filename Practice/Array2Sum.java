//package Practice;
//
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.Map;
//
//public class Array2Sum {
//
//    static void findPair(int arr[], int target){
//
////         for(int i=0; i<arr.length;i++){
////            for(int j=i+1; j<arr.length; j++){
////                if(arr[i]+arr[j]==target){
////                    return new int[]{i,j};
////                 }
////            }
////        }
////        return new int[]{};
//
//        Map<Integer, Integer>map = new HashMap<>();
//
//        for(int ans : arr){
//            int complement = target-ans;
//            if(map.containsKey(complement)){
//                System.out.println(complement+","+ans);
//            }
//
//        }
//
//    }
//    public static void main(String[] args) {
//
//        int[] arr = {1,2,3,4,5};
//        int target = 6;
//
//        int result[] = findPair(arr,target);
//        System.out.println(Arrays.toString(result));
//    }
//}
