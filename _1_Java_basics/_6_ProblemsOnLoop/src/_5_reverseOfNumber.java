import java.util.Scanner;

public class reverseOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int originalNum = n; // Save the original value for printing later
        int reversedNum= 0;

        // Handle 0 and negative numbers
        if (n == 0) {
            reversedNum = 0;
        } else {
            n = Math.abs(n); // Convert negative numbers to positive
            while (n > 0) {
                reversedNum = (reversedNum*10) + (n%10);
                n = n / 10;

            }
        }

        System.out.println("reversed of  " + originalNum + " is " + reversedNum);
        sc.close();
    }
}
