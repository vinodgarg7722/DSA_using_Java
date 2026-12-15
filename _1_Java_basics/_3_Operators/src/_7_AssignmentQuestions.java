/*
Q1 - Write a program to add 8 to the number x and then divide it by 3. Now, the modulus of the quotient
is taken with 5 and then multiply the resultant value by 5. Display the final result.
Input: 2345
Output: 20

Q2 - Swap two numbers without the use of third variable.
Input: 5 10
Output: 10 5

Q3 - Write a program to calculate the sum of the digits of a 3-digit number.
Input: 132
Output: 6

Q4 - Assign values of variables 'a' and 'b' as 55 and 70 respectively and then check if:
i) both the conditions 'a < 50' and 'a < b' are true.
ii) at least one of the conditions 'a < 50' or 'a < b' is true.
Output:
false
true

Q5 - Find the total number of bits needed to be flipped to convert x to y.
Input: 65 80
Output: 2
*/

import java.util.Scanner;

public class _7_AssignmentQuestions {

    // Q1: ((x + 8) / 3) % 5 * 5
    static void q1(Scanner sc) {
        int x = sc.nextInt();

        int step1 = x + 8;      // 2345 + 8 = 2353
        int step2 = step1 / 3;  // 2353 / 3 = 784
        int step3 = step2 % 5;  // 784 % 5 = 4
        int result = step3 * 5; // 4 * 5 = 20

        System.out.println(result);
    }

    // Q2: Swap two numbers without using a third variable
    static void q2(Scanner sc) {
        int a = sc.nextInt();   // 5
        int b = sc.nextInt();   // 10

        a = a + b;              // a = 15
        b = a - b;              // b = 15 - 10 = 5
        a = a - b;              // a = 15 - 5 = 10

        System.out.println(a + " " + b);
    }

    // Q3: Calculate the sum of the digits of a 3-digit number
    static void q3(Scanner sc) {
        int num = sc.nextInt(); // 132

        int d1 = num % 10;      // Last digit: 132 % 10 = 2
        num = num / 10;         // Remaining: 13

        int d2 = num % 10;      // Middle digit: 13 % 10 = 3
        num = num / 10;         // Remaining: 1

        int d3 = num % 10;      // First digit: 1 % 10 = 1

        int sum = d1 + d2 + d3; // 2 + 3 + 1 = 6
        System.out.println(sum);
    }

    // Q4: Check logical AND (&&) and logical OR (||) conditions
    static void q4() {
        int a = 55;
        int b = 70;

        System.out.println(a < 50 && a < b); // false && true -> false
        System.out.println(a < 50 || a < b); // false || true -> true
    }

    // Q5: Count the total number of bits needed to be flipped to convert x to y
    static void q5(Scanner sc) {
        int x = sc.nextInt();   // 65 -> 01000001
        int y = sc.nextInt();   // 80 -> 01010000

        int xor = x ^ y;        // 65 ^ 80 = 17 -> 00010001 (1s mark differing bits)
        int count = 0;

        while (xor > 0) {
            if ((xor & 1) == 1) {
                count++;
            }
            xor = xor >> 1;
        }

        System.out.println(count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Uncomment one method at a time to run and test:
        // q1(sc);
        // q2(sc);
        // q3(sc);
        // q4();
        // q5(sc);

        sc.close();
    }
}