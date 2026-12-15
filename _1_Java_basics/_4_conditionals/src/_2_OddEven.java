
import java.util.Scanner;

public class _2_OddEven {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

//        if(num % 2 == 0){
//            System.out.println(num + " is even" );
//        }else{
//            System.out.println(num + " is odd" );
//        }

        String ans;
        ans = (num % 2 == 0) ? "even" : "odd" ;
        System.out.println(ans);




    }
}
