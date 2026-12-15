import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int originalNum = n; // Save the original value for printing later
        int numOfDigits = 0;

        // Handle 0 and negative numbers
        if (n == 0) {
            numOfDigits = 1;
        } else {
            n = Math.abs(n); // Convert negative numbers to positive
            while (n > 0) {
                n = n / 10;
                numOfDigits++;
            }
        }

        System.out.println("Number of digits in " + originalNum + " is " + numOfDigits);
        sc.close();
    }
}
