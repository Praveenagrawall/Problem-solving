package Practice;

public class LastOccurence {

    public static int lastOccurence(int arr[], int num){
        int ans = 0;

        for(int i = 0; i<arr.length; i++){
             if(arr[i]==num){
                 ans = i;
             }
        }
        return ans;
    }

    public static void main(String[] args) {

        int arr[] = {1,2,3,4,6,7,8,3,2,6,7};
        int num = 2;

        lastOccurence(arr, num);
        System.out.println(lastOccurence(arr, num));
    }
}
