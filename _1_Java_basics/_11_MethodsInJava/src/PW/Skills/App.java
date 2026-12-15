package PW.Skills;

public class App {
     public String str_1 = "I am a public member ";

    void printFromClass(){
        System.out.println("Within class: " + str_1 );
    }
    static void main() {
        App obj = new App();
        obj.printFromClass();
        System.out.println("Within class: " + obj.str_1);
        App2 obj1 = new App2();
        obj1.printFromOutsideclass();


    }

}

class App2{

    void printFromOutsideclass(){
        App obj = new App();
        System.out.println("Within package , outside class: " + obj.str_1);
    }

}
