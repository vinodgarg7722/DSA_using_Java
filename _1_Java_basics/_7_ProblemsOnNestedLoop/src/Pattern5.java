

import java.util.Scanner;

public class Pattern5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
//        int c = sc.nextInt();

        for(int i = 1 ; i <= r ; i++){ //traversing over rows

            //print r-i spaces
            for (int j = 1 ; j <= r-i ; j++){
                System.out.print(" ");
            }
            for (int k = 1 ; k <= 2*i-1 ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
