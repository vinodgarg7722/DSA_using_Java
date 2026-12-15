import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int originalNum = n; // Save the original value for printing later
        int sumOfDigits = 0;

        // Handle 0 and negative numbers
        if (n == 0) {
            sumOfDigits = 0;
        } else {
            n = Math.abs(n); // Convert negative numbers to positive
            while (n > 0) {
                sumOfDigits += n % 10;
                n = n / 10;

            }
        }

        System.out.println("Sum of digits of " + originalNum + " is " + sumOfDigits);
        sc.close();
    }
}
