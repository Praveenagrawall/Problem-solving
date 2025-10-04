package Practice;

public class Max {

    static int findMax(int arr[]){
        int max = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
               max = arr[i];
            }
        }
        return max;
     }
    public static void main(String[] args) {

        int arr[] = {7,3,4,5,6,6,99,0,2};

        System.out.println(findMax(arr));

    }
}
