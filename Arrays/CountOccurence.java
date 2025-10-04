package Arrays;

public class CountOccurence {

    public static int countOccurence(int[] arr, int count) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 5) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,72,5,3,2,2};
        int count = 0;
        System.out.println(countOccurence(arr,count));
    }
}
