import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");

        int num = sc.nextInt();
        int digitSum = 0;
        int digit;

        while(num>0){
            digit = num%10;
            digitSum += digit;
            num = num/10;
        }

        System.out.println("total sum = "+digitSum);
    }
}
