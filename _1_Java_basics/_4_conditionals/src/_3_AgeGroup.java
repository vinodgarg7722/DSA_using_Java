import java.util.Scanner;

public class _3_AgeGroup {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age <= 12){
            System.out.println("child");
        } else if (age > 12 && age < 18 ) {
            System.out.println("teenager");
        } else {
            System.out.println("adult");
        }
    }
}
