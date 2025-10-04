package Arrays;

public class FirstRepeatingValue {

    public static int FirstRepeatingValue(int arr[]){

        for(int i = 0; i< arr.length; i++){
            for(int j = arr.length-1; j>i; j--){
                if (arr[i]==arr[j]){
                   return arr[i];
                }
            }

        }
        return -1;
    }

     public static void main(String[] args) {

        int arr[] = {1,5,3,6,5,4,7,9,7,8};


         System.out.println(FirstRepeatingValue(arr));
    }
}
