package Arrays;

public class Array3Sum {
    static int array2sum(int[]arr,int sum){
        int pair = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
               for(int k= j+1; k<arr.length; k++){
                   if(arr[i]+arr[j]+arr[k]==sum){
                       pair++;
                   }
               }
            }
        }
        return pair;
    }


    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int sum  = 8;
        System.out.println(array2sum(arr,sum));
    }
}
