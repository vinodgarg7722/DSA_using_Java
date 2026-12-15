import java.util.Scanner;

public class DecimalToBinary {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a  deciaml number : ");
        int decimal_num = sc.nextInt();

        int ans = 0 ; //converted binary number
        int pw = 1;// 10^0 = 1  and it represent power of 10

        while(decimal_num>0){

            int parity = decimal_num % 2;
            ans += (parity * pw);
            pw *= 10;
            decimal_num /=2;

        }

        System.out.println(ans);
    }
}
