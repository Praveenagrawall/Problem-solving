package Arrays;

public class firstNonRepeatingElement {

    static int find(int[] arr){
        int ans = 0;

         for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]== arr[j]){
//                 return arr[i];
                    ans = arr[i];
                    break;
                }
            }
            if(ans!=0){
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {2,10,3,4,5,67,3,4};
        System.out.println(find(arr));
    }
}
