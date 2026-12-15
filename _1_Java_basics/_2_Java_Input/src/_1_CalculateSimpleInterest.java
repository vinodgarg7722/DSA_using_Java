import java.util.Scanner;

public class CalculateSimpleInterest {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principle : ");
        float p = sc.nextFloat();

        System.out.print("Enter rate of Interest : ");
        float r = sc.nextFloat();

        System.out.print("Enter time : ");
        float t = sc.nextFloat();

        float SI = (p*r*t)/100;

        System.out.println("Principle = " + p);
        System.out.println("Rate = " + r);
        System.out.println("Time = " + t);

        System.out.println("Simple interest = " + SI);

    }
}
