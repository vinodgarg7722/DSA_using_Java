/*
Q1 - Write a program which takes the values of length and breadth from user and check if it is
a square or not. (Easy)
Sample Input :
Enter length:
5
Enter breadth:
4
Sample Output :
It is a rectangle

Q2 - Write a program to print absolute value of a number entered by the user. (Easy)
Sample Input :
-1
Sample Output :
1

Q3 - Write a program to take input from user for Cost Price (C.P.) and Selling Price(S.P.) and
calculate Profit or Loss. (Easy)
Explanation : Formula for profit and loss
Profit = S.P - C.P
Loss = C.P - S.P
(S.P is Selling Price and C.P is Cost Price)
Sample Input :
Enter cost price: 4000
Enter selling price: 9560
Sample Output :
Profit = 5560

Q4 - Write a program to print positive number entered by the user, if user enters a negative
number, it is skipped (Easy)
Sample Input :
Enter an integer: -6
Sample Output :
The number is negative and skipped

Q5 - Create a calculator using switch statement to perform addition, subtraction, multiplication
and division. (Medium)
Sample Input :
Enter an operator (+, -, *, /): -
Enter two numbers:
6
8
Sample Output :
6 - 8 = -2

Q6 - Write a program to calculate marks to grades . Follow the conversion rule as given below :
100 - 90 : A+
90 - 80  : A
80 - 70  : B+
70 - 60  : B
60 - 50  : C
50 - 40  : D
40 - 30  : E
30 - 0   : F
Sample Input :
Enter Your Marks: 98
Sample Output :
Your Grade is A+
*/

import java.util.Scanner;

public class _4_AssignmentQuestions {

    // Q1: Check if length and breadth form a square or a rectangle
    static void q1(Scanner sc) {
        System.out.println("Enter length:");
        int length = sc.nextInt();

        System.out.println("Enter breadth:");
        int breadth = sc.nextInt();

        if (length == breadth) {
            System.out.println("It is a square");
        } else {
            System.out.println("It is a rectangle");
        }
    }

    // Q2: Print absolute value of a number
    static void q2(Scanner sc) {
        int num = sc.nextInt();

        if (num < 0) {
            num = num * -1; // Flip negative sign to positive
        }

        System.out.println(num);
    }

    // Q3: Calculate Profit or Loss from Cost Price and Selling Price
    static void q3(Scanner sc) {
        System.out.print("Enter cost price: ");
        int cp = sc.nextInt();

        System.out.print("Enter selling price: ");
        int sp = sc.nextInt();

        if (sp > cp) {
            int profit = sp - cp;
            System.out.println("Profit = " + profit);
        } else if (cp > sp) {
            int loss = cp - sp;
            System.out.println("Loss = " + loss);
        } else {
            System.out.println("No Profit No Loss");
        }
    }

    // Q4: Print number only if positive; skip if negative
    static void q4(Scanner sc) {
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (num >= 0) {
            System.out.println("You entered a positive number: " + num);
        } else {
            System.out.println("The number is negative and skipped");
        }
    }

    // Q5: Basic calculator using switch statement
    static void q5(Scanner sc) {
        System.out.print("Enter an operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        System.out.println("Enter two numbers:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        switch (op) {
            case '+':
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                break;
            case '-':
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case '*':
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("Invalid operator");
        }
    }

    // Q6: Convert numeric marks to letter grade using if-else-if ladder
    static void q6(Scanner sc) {
        System.out.print("Enter Your Marks: ");
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Your Grade is A+");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("Your Grade is A");
        } else if (marks >= 70 && marks < 80) {
            System.out.println("Your Grade is B+");
        } else if (marks >= 60 && marks < 70) {
            System.out.println("Your Grade is B");
        } else if (marks >= 50 && marks < 60) {
            System.out.println("Your Grade is C");
        } else if (marks >= 40 && marks < 50) {
            System.out.println("Your Grade is D");
        } else if (marks >= 30 && marks < 40) {
            System.out.println("Your Grade is E");
        } else if (marks >= 0 && marks < 30) {
            System.out.println("Your Grade is F");
        } else {
            System.out.println("Enter valid marks between 0 and 100");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Uncomment one method at a time to test:
        // q1(sc);
        // q2(sc);
        // q3(sc);
        // q4(sc);
        // q5(sc);
        // q6(sc);

        sc.close();
    }
}