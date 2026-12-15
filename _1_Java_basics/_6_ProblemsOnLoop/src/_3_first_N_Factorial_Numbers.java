import java.util.Scanner;

public class first_N_Factorial_Numbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int fact = 1;

        for(int i = 1 ; i<= num ; i++){
            fact = fact*i;
            System.out.println("factorial of " + i + " is " + fact);
        }
    }
}
