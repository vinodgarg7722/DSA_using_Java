import PW.Skills.*;

public class OutsidePWSkills {
    App3 obj3 = new App3();
    static void main() {
        App obj = new App();
        System.out.println("outside Package , non-child class : " + obj.str_1);

        App3 obj3 = new App3();
        obj3.printFromChildClass();
    }
}

//child class  // parent class
class App3 extends App{
    void printFromChildClass(){
        App3 obj3 = new App3();
        System.out.println("child class " + obj3.str_1);
    }

}