/*
Q1 - Take 2 integer values in two variables x and y and print their product. (Easy)
Sample Input : x=2, y=4 (Both integers)
Sample Output : 8

Q2 - Print the ASCII value of character ‘U’. (Easy)
Sample Input : already mentioned as ‘U’
Sample Output : 85

Q3 - Write a Java program to take the length and breadth of a rectangle and print its area. (Easy)
Sample Input : 7, 4
Sample Output : 28

Q4 - Write a Java program to calculate the cube of a number. (Easy)
Sample Input : 4
Sample Output : 64
The sizeof(bool) : 1 bytes

Q5 - Write a Java program to swap two numbers with the help of a third variable.
Sample Input : 2,3
Sample Output : 3,2
*/

import java.util.Scanner;

public class AssignmentQuestions {

    static void Q1() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number to get product of them ");

        System.out.println("Enter number 1 : ");
        int x = sc.nextInt();

        System.out.println("Enter number 2 : ");
        int y = sc.nextInt();

        System.out.println("the product of " + x + " and " + y + " is " + (x * y));
    }

    static void Q2() {
        char ch = 'U';
        int ascii = ch;
        System.out.println("ASCII value of " + ch + " is : " + ascii);
    }

    static void Q3() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of rectangle : ");
        int length = sc.nextInt();

        System.out.println("Enter breadth of rectangle : ");
        int breadth = sc.nextInt();

        int area = length * breadth;
        System.out.println("Area of rectangle is : " + area);
    }

    static void Q4() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number to find its cube : ");
        int num = sc.nextInt();

        int cube = num * num * num;
        System.out.println("Cube of " + num + " is : " + cube);
    }

    static void Q5() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int a = sc.nextInt();

        System.out.println("Enter second number : ");
        int b = sc.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping : " + a + "," + b);
    }

    static void main() {
        Q1();
        Q2();
        Q3();
        Q4();
        Q5();
    }
}