package Arrays;

public class FindElement {

    public static void main(String[] args) {

        int[] arr = {2,4,5,6,7,8,9};
        int e = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==e){
                System.out.println(i);
            }
         }
        System.out.println(-1);
    }
}
