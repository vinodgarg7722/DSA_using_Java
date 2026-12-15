/*
Q1 - Write a program to print Fibonacci series of n terms where n is input by user. (Easy)
Input1: 6
Output1: 1 1 2 3 5 8
Input2: 2
Output2: 1 1

Q2 - Write a program to enter the numbers till the user wants, the number can be positive,
negative or zero. Calculate the sum of numbers until a negative number is encountered.
If the input is a negative number, current sum is discarded and print -1. (Medium)
Input1: 2 48 0 6 -5 9 7
Output1: -1
Input2: 0 2 6 1 4 0
Output2: 13

Q3 - Write a program to calculate the factorial of a number. (Easy)
Explanation:
Factorial of any number n is represented by n! and is equal to 1*2*3*....*(n-1)*n.
E.g.- 4! = 1*2*3*4 = 24, 3! = 3*2*1 = 6, 1! = 1, 0! = 1 (Note: prompt states 0! = 0 in typo, standard 0! = 1)
Input1: 5
Output1: 120
Input2: 1
Output2: 1

Q4 - Write a program to print all Armstrong numbers between 1 to n. (Medium)
Explanation:
A three digit number is called the Armstrong number if the sum of the cube of its digit is equal to the number itself.
E.g.- 153 is an Armstrong number because (1^3)+(5^3)+(3^3) = 153.
Input1: 1000
Output1: 0 1 153 370 371 407 (printed one per line)
Input2: 500
Output2: 0 1 153 370 371 407 (printed one per line)

Q5 - Write a program to print the cross pattern given below (in the shape of X): (Medium)
*   *
 * *
  *
 * *
*   *

Q6 - Write a program to print alphabet diamond pattern: (Hard)
    A
   ABC
  ABCDE
 ABCDEFG
ABCDEFGHI
 ABCDEFG
  ABCDE
   ABC
    A

Q7 - Write a program to print pattern given below (Plus '+' pattern): (Medium)
  *
  *
*****
  *
  *

Q8 - Write a program to print a triangle of prime numbers upto given number of lines of the triangle. (Hard)
Input1: 2
Output1:
2
3 5
Input2: 6
Output2:
2
3 5
7 11 13
17 19 23 29
31 37 41 43 47
53 59 61 67 71 73

Q9 - Write a program to check whether a prime Number can be expressed as a Sum of Two
Prime Numbers. (Medium)
Input1: 13
Output1: True
Input2: 2
Output2: False

Q10 - You are given n number of bulbs. They are all switched off. A weird fluctuation in voltage hits the
circuit n times. In the 1st fluctuation all bulbs are toggled, in the 2nd fluctuation every 2nd bulb is toggled,
in the 3rd fluctuation every 3rd bulb is toggled and so on. You've to find which bulbs will be switched on
after n fluctuations. (Medium)
Input1: 10
Output1: 1 4 9
Input2: 25
Output2: 1 4 9 16 25
*/

import java.util.Scanner;

public class AssignmentQuestions {

    // Q1: Fibonacci series of n terms (starting with 1, 1)
    static void q1(Scanner sc) {
        int n = sc.nextInt();
        int a = 1;
        int b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    // Q2: Sum numbers until input ends; if a negative number appears, discard sum and print -1
    static void q2(Scanner sc) {
        int sum = 0;

        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            if (num >= 0) {
                sum = sum + num;
            } else {
                sum = -1;
                break;
            }
        }

        System.out.println(sum);
    }

    // Q3: Factorial of n (1 * 2 * ... * n)
    static void q3(Scanner sc) {
        int n = sc.nextInt();
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println(fact);
    }

    // Q4: Print Armstrong numbers from 0 to n (sum of cubes of digits == number)
    static void q4(Scanner sc) {
        int n = sc.nextInt();

        for (int num = 0; num <= n; num++) {
            int temp = num;
            int sumOfCubes = 0;

            while (temp > 0) {
                int digit = temp % 10;
                sumOfCubes = sumOfCubes + (digit * digit * digit);
                temp = temp / 10;
            }

            if (sumOfCubes == num) {
                System.out.println(num);
            }
        }
    }

    // Q5: Cross (X) pattern of size 5 (works for any odd size)
    static void q5() {
        int size = 5;

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                // Main diagonal (row == col) OR anti-diagonal (row + col == size - 1)
                if (row == col || row + col == size - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // Q6: Alphabet diamond pattern (5 rows up, 4 rows down)
    static void q6() {
        int size = 5;

        // Upper half (including middle row)
        for (int row = 1; row <= size; row++) {
            // Print leading spaces
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            // Print letters A, B, C...
            int totalLetters = 2 * row - 1;
            for (int i = 0; i < totalLetters; i++) {
                System.out.print((char) ('A' + i));
            }
            System.out.println();
        }

        // Lower half
        for (int row = size - 1; row >= 1; row--) {
            // Print leading spaces
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            // Print letters A, B, C...
            int totalLetters = 2 * row - 1;
            for (int i = 0; i < totalLetters; i++) {
                System.out.print((char) ('A' + i));
            }
            System.out.println();
        }
    }

    // Q7: Plus (+) pattern of size 5 (works for any odd size)
    static void q7() {
        int size = 5;
        int mid = size / 2; // Index 2 for size 5

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (row == mid || col == mid) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // Helper method to check if a number is prime
    static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Q8: Triangle of prime numbers up to 'lines' rows
    static void q8(Scanner sc) {
        int lines = sc.nextInt();
        int candidate = 2; // First prime number

        for (int row = 1; row <= lines; row++) {
            int printedInRow = 0;

            while (printedInRow < row) {
                if (isPrime(candidate)) {
                    System.out.print(candidate + " ");
                    printedInRow++;
                }
                candidate++;
            }
            System.out.println();
        }
    }

    // Q9: Check if a prime number n can be written as sum of two prime numbers
    static void q9(Scanner sc) {
        int n = sc.nextInt();

        // Any odd prime > 2 can only be sum of two primes if n = 2 + (n - 2),
        // because sum of two odd primes is even. Still, checking all pairs is simple:
        boolean possible = false;
        for (int i = 2; i <= n / 2; i++) {
            if (isPrime(i) && isPrime(n - i)) {
                possible = true;
                break;
            }
        }

        if (possible) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }

    // Q10: Bulb switcher — only perfect squares stay ON after n toggles
    static void q10(Scanner sc) {
        int n = sc.nextInt();

        for (int i = 1; i * i <= n; i++) {
            System.out.print((i * i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Uncomment one method at a time to test:
        // q1(sc);
        // q2(sc);
        // q3(sc);
        // q4(sc);
        // q5();
        // q6();
        // q7();
        // q8(sc);
        // q9(sc);
        // q10(sc);

        sc.close();
    }
}