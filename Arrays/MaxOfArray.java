package Arrays;

public class MaxOfArray {

    public static void main(String[] args) {

        int[] arr = {2,4,6,8,3,333,7};
        int ans = 0;

        for(int i =0; i<arr.length; i++){
            if(ans<arr[i]){
                ans = arr[i];
             }
        }

        System.out.println(ans);
    }
}
