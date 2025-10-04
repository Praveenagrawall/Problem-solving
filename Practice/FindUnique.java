package Practice;

public class FindUnique {

    static void findUnique(int[] arr){

        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]==arr[j]) {
                    arr[i] = arr[j] = -1;
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {1,3,4,5,6,1,3,5,6};

        findUnique(arr);

       for(int i=0; i<arr.length; i++){
           if(arr[i]>-1)
           System.out.println(arr[i]);
        }
    }
}
