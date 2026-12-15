/*
Q1 - Input name, roll number and field of interest from user and print in the format below :
Name: xyz, Roll number: xyz, Field of interest: xyz
Input : Single line format
Aman Gupta 4053 Physics
Output :
Name: Aman Gupta
Roll Number: 4053
Field of interest: Physics

Q2 - Input two different string and print them in same line.
Input :
Level
Up
Output :
LevelUp

Q3 - If the marks of Robert in three subjects are entered through keyboard (each out of
100), write a program to calculate his total marks and percentage marks.
Input :
78
89
95
Output :
Total marks: 262
Percentage marks: 87%

Q4 - Given two numbers, return their sum in the following format:
Int t representing number of test cases
T lines of Two integers representing the numbers to be added
Input :
3
4 5
18 20
49 27
Output :
9
38
76

Q5 - Given few lines of input(number of lines unknown) where each line has two
strings, concatenate the strings.
Input :
Hello World
Happy Faces
Sunny Day
Good Morning
Output :
HelloWorld
HappyFaces
SunnyDay
GoodMorning
*/

import java.util.Scanner;

public class _5_AssignmentQuestion {

    // Q1: Reads "Aman Gupta 4053 Physics" on a single line
    static void q1(Scanner sc) {
        String firstName = sc.next();
        String lastName = sc.next();
        int rollNumber = sc.nextInt();
        String interest = sc.next();

        String fullName = firstName + " " + lastName;

        System.out.println("Name: " + fullName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Field of interest: " + interest);
    }

    // Q2: Reads two strings and prints them on the same line
    static void q2(Scanner sc) {
        String first = sc.next();
        String second = sc.next();

        System.out.println(first + second);
    }

    // Q3: Calculates total marks and percentage out of 300
    static void q3(Scanner sc) {
        int sub1 = sc.nextInt();
        int sub2 = sc.nextInt();
        int sub3 = sc.nextInt();

        int total = sub1 + sub2 + sub3;
        int percentage = (total * 100) / 300;

        System.out.println("Total marks: " + total);
        System.out.println("Percentage marks: " + percentage + "%");
    }

    // Q4: Adds two integers for each of the 't' test cases
    static void q4(Scanner sc) {
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a + b);
        }
    }

    // Q5: Reads pairs of words until input ends (EOF)
    static void q5(Scanner sc) {
        while (sc.hasNext()) {
            String word1 = sc.next();
            String word2 = sc.next();
            System.out.println(word1 + word2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Uncomment the question you want to test:
        // q1(sc);
        // q2(sc);
        // q3(sc);
        // q4(sc);
        // q5(sc);

        sc.close();
    }
}