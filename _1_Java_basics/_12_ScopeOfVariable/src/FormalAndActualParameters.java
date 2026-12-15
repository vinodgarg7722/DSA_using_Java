public class FormalAndActualParameters {

    // 'x' and 'y' are FORMAL parameters (placeholders defined in the method declaration)
    static int addNumbers(int x, int y) {
        int sum = x + y;
        x = 999; // Modifies only the local copy of the formal parameter 'x'
        return sum;
    }

    // 'label' and 'delta' are FORMAL parameters
    static void printAdjustedScore(String label, int delta) {
        System.out.println(label + " -> adjusted by: " + delta);
    }

    // 'values' is a FORMAL parameter holding a copy of the array reference
    static void doubleFirstElement(int[] values) {
        if (values != null && values.length > 0) {
            values[0] = values[0] * 2; // Mutates the array object on the heap
        }
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // 'a' and 'b' are ACTUAL parameters (values/expressions passed when calling the method)
        int result = addNumbers(a, b);
        System.out.println("Sum: " + result);
        System.out.println("Actual parameter 'a' after call: " + a); // Still 10 (pass-by-value)

        // Expressions and literals can also be ACTUAL parameters
        printAdjustedScore("Bonus + Double b", a + (b * 2));

        int[] scores = {15, 25, 35};
        System.out.println("Before method call, scores[0]: " + scores[0]);
        doubleFirstElement(scores); // 'scores' reference value is passed by value
        System.out.println("After method call, scores[0]: " + scores[0]); // Becomes 30
    }
}