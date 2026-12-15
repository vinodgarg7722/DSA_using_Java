import java.util.Scanner;

class Algebra{


    int a;
    int b;

    //Default constructor
//    Algebra(){
//        System.out.println("Constructor of Algebra Called");
//    }

    //Parametrized constructor
    Algebra(int x , int y){
        System.out.println("Constructor of Algebra Called");
        a = x;
        b = y;
    }
    int add(){
        return a+b;
    }

    int sub(){
        return a-b;
    }

    int mul() {
        return a * b;
    }
}






public class Main {
    static void main() {
//
        Algebra obj = new Algebra(5,2);
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();

        System.out.println("Sum of input numbers is " + obj.add());
        System.out.println("diff of input numbers is " + obj.sub());
        System.out.println("mul of input numbers is " + obj.mul());

//
//        System.out.println(Math.ceil(Math.sqrt(24)));
//        System.out.println(Math.floor(Math.sqrt(5)));


    }
}