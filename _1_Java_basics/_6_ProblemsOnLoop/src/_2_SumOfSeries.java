import java.util.Scanner;

public class SumOfSeries {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0;

        for (int i = 1 ; i <= n ; i++){
            if (i % 2 == 0){
                ans -= i;
            }else {
                ans += i;
            }
        }

        System.out.println(ans);
    }
}
