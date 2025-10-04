package Arrays;

public class Array2sum {

    static int array2sum(int[]arr,int sum){
        int pair = 0;

        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==sum){
                    pair++;
                    System.out.println(arr[i]+","+arr[j]);
                }
            }
        }
        return pair;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int sum  = 6;
        System.out.println(array2sum(arr,sum));
    }
}
