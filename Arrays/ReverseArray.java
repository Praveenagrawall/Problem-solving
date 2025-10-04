package Arrays;

public class ReverseArray {

    static int[] reverseArray(int []arr) {
        int n = arr.length-1;
        int temp[] = new int[arr.length];
        int j = 0;
        for(int i=n; i>=0; i--){
            temp[j++] = arr[i];
        }
        return temp;
    }

    static   int[] reverseArrayWithoutSwap(int []arr) {


    }


    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};
       int ans[] = reverseArray(arr);

        for(int i=0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }

}
