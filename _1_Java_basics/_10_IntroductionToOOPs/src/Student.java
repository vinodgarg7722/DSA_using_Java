import java.util.Scanner;

public class Student {
    int rollNo;
    String studentName;

    static void main() {
        Student obj1 = new Student();

        System.out.println(obj1.rollNo); // 0
        System.out.println(obj1.studentName); // null
    }
}
