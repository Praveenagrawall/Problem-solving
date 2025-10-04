public class ReversedTriangle {
         public static void main(String[] args) {
int r = 16;
            for(int i=1; i<=r; i++){
                for(int j=1; j<=(r+1-i); j++){
                    System.out.print("*");
                }
                System.out.println( );
            }
        }
    }

