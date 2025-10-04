import java.util.Scanner;

public class Check {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = scan.nextInt();

//        if(num%2==0 && num%3==0){
//            System.out.println("even");
//        }
//        else {
//            System.out.println("odd");
//        }
        String ans;

        ans = (num%2==0 && num%3==0) ? "Even" : "Odd";

        System.out.println(ans);
    }
}
