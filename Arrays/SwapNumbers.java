package Arrays;

public class SwapNumbers {

    static void swap(int a, int b){

        int temp =0;

        temp = a;
        a = b;
        b = temp;

        System.out.println("a: " +a);
        System.out.println("b: " +b);


    }

    public static void main(String[] args) {

        int a = 3;
        int b = 9;

        swap(a,b);
    }
}
