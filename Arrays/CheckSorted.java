package Arrays;

public class CheckSorted {

    static boolean checkSorted(int[] arr){
        boolean check = true;

        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                check = false;
                break;
            }
        }
        return check;
    }

    public static void main(String[] args) {
        int [] arr = {2,4,6,7,8,10};

        System.out.println("is sorted: "+checkSorted(arr));

    }
}
