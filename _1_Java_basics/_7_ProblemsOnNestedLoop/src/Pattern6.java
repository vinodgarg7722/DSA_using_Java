

import java.util.Scanner;

public class Pattern6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
//        int c = sc.nextInt();

        for(int i = 1 ; i <= r ; i++){ //traversing over rows

            //print r-i spaces
            for (int j = i ; j <= r ; j++){
                System.out.print(j);
            }
            for (int k = 1 ; k <= i-1 ; k++){
                System.out.print(k);
            }
            System.out.println();
        }
    }
}
