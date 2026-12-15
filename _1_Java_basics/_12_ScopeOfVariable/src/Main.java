class Algebra {
    // 1. Class-level (instance) scope: accessible across non-static methods in Algebra
    int a = 10;
    int b = 5;

    int add() {
        return a + b;
    }

    int sub() {
        return a - b;
    }

    int mul() {
        return a * b;
    }

    // 2. Method-level scope: p and q exist only inside addWithLocals()
    int addWithLocals() {
        int p = 100;
        int q = 20;
        return p + q;
    }

    // 3. Block-level scope: variables inside { } exist only within that block
    void demo() {
        int a = 5; // Local variable shadowing class field 'a' inside demo()
        System.out.println("Local a in demo(): " + a);
        System.out.println("Instance a via this.a: " + this.a);

        {
            int b = 10; // Scoped only to this first block
            System.out.println("Block 1 b: " + b);
        } // 'b' (10) goes out of scope here

        // Accessing 'b' here would cause a compile error because it is out of scope

        {
            int b = 100; // Valid: independent local variable in a separate block
            System.out.println("Block 2 b: " + b);
        } // 'b' (100) goes out of scope here
    }
}

public class Main {
    public static void main(String[] args) {
        Algebra obj = new Algebra();

        System.out.println("add(): " + obj.add());
        System.out.println("sub(): " + obj.sub());
        System.out.println("mul(): " + obj.mul());
        System.out.println("addWithLocals(): " + obj.addWithLocals());

        System.out.println("--- demo() ---");
        obj.demo();
    }
}