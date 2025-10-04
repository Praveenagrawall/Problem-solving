package Arrays;

public class SecondMaxx {

    static int secondMax(int arr[]){

        int firstmax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > firstmax){
                secondMax = firstmax;
                firstmax = num;
            }

            else if(num<firstmax && num>secondMax){
                secondMax = num;
            }
        }
        return secondMax;
    }

    public static void main(String[] args) {

        int arr[] = {1,4,5,6,8,34,7};

         System.out.println( secondMax(arr));
    }
}
