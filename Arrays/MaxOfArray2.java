package Arrays;

public class MaxOfArray2 {

    static int findMax(int[]arr, int max){

        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,7,0,2};
        int max = Integer.MIN_VALUE;
        int maxi = findMax(arr,max);
//        System.out.println(maxi);

        for(int i=0; i<arr.length;i++){
            if(arr[i]==maxi){
                arr[i]=Integer.MIN_VALUE;
            }
        }


        int secondMax =  findMax(arr,max);
        System.out.println(secondMax);


    }
}
