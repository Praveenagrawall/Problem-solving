package Practice;

public class MaxMinFinder {

    public static int[] MaxMinFinder(int[] arr, int min, int max){


        for(int i=0; i<arr.length; i++){

            for(int j=0; j<arr.length; j++){
                if(arr[i]<min){
                    min = arr[i];
                }
                if(arr[i]>max){
                    max = arr[i];
                }
            }
        }
        return new int[]{min, max};
    }

    public static void main(String[] args) {

        int arr[] = {1,3,4,5,7,3,44,7,2};
        int min = arr[0];
        int max = arr[0];
        int[] result =   MaxMinFinder(arr, min, max);


        System.out.println(result[0]+" "+result[1]);
    }
}
