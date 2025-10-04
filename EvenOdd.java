import java.util.Scanner;

public class EvenOdd {


    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number: ");

        int num = scan.nextInt();

        int sum = 0;

//       while(num != -1){
//           sum += num;
//           num = scan.nextInt();
//       }

        do{
            sum += num;
            num = scan.nextInt();
        }while(num != -1);



        System.out.println(sum); 

    }
}
