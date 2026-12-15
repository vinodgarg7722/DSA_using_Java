public class Loops {
    public static void main(String[] args) {

        // =========================================================
        // WHAT ARE LOOPS?
        // =========================================================
        // A loop repeats a block of code while a condition is true.
        // Java has:  for, while, do-while, for-each (enhanced for).
        // Every loop has 3 parts:
        //   1. INITIALIZATION : starting value of the counter
        //   2. CONDITION      : loop continues while this is true
        //   3. UPDATE         : changes the counter (otherwise the loop never ends)

        // ---------------------------------------------------------
        // 1. for LOOP
        // ---------------------------------------------------------
        // Syntax: for (initialization; condition; update) { body }
        // Flow: init (once) -> check condition -> run body -> update -> check condition -> ...
        // Use it when you KNOW how many times to repeat.
        System.out.print("1 to 5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Counting down
        System.out.print("5 to 1: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Custom step
        System.out.print("Even numbers up to 10: ");
        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // NOTE: The counter declared in the for is LOCAL to the loop.
        // System.out.println(i);   // ERROR: i is not accessible here
        // To use it after the loop, declare it BEFORE the loop:
        int last;
        for (last = 0; last < 3; last++) { }
        System.out.println("last after loop = " + last); // 3

        // ---------------------------------------------------------
        // 2. for LOOP VARIATIONS
        // ---------------------------------------------------------
        // Multiple variables (separated by commas):
        System.out.print("Two counters: ");
        for (int a = 0, b = 10; a < b; a += 3, b -= 3) {
            System.out.print("(" + a + "," + b + ") ");
        }
        System.out.println();

        // Any part can be left empty (the two semicolons are still required):
        int k = 1;
        for (; k <= 3; ) {
            System.out.print("k=" + k + " ");
            k++;
        }
        System.out.println();

        // for (;;) { }  -> INFINITE loop (no condition means always true)

        // char counter works too
        System.out.print("Letters: ");
        for (char ch = 'A'; ch <= 'E'; ch++) {
            System.out.print(ch + " ");
        }
        System.out.println();

        // ---------------------------------------------------------
        // 3. while LOOP
        // ---------------------------------------------------------
        // Syntax: while (condition) { body }
        // Condition is checked BEFORE every run. If it is false at the start, the body never runs.
        // Use it when you DON'T know how many times to repeat (e.g. until something happens).
        int n = 1;
        System.out.print("\nwhile: ");
        while (n <= 5) {
            System.out.print(n + " ");
            n++;   // don't forget the update, or the loop never ends
        }
        System.out.println();

        // Never runs because the condition is false at the start:
        int zero = 10;
        while (zero < 5) {
            System.out.println("This never prints");
        }

        // ---------------------------------------------------------
        // 4. do-while LOOP
        // ---------------------------------------------------------
        // Syntax: do { body } while (condition);   <- note the SEMICOLON at the end
        // Condition is checked AFTER the body, so the body runs AT LEAST ONCE.
        int attempts = 0;
        do {
            attempts++;
            System.out.println("Attempt " + attempts);
        } while (attempts < 3);

        int once = 10;
        do {
            System.out.println("Runs once even though 10 < 5 is false");
        } while (once < 5);
        // Typical use: menus and input validation (ask at least once, repeat if invalid).

        // ---------------------------------------------------------
        // 5. for-each LOOP (enhanced for)
        // ---------------------------------------------------------
        // Syntax: for (type variable : arrayOrCollection) { body }
        // Reads every element one by one. No index, no counter, no condition.
        int[] marks = {70, 85, 90, 65};
        System.out.print("\nfor-each: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();

        // NOTE: m is only a COPY of the element. Changing it does NOT change the array.
        for (int m : marks) {
            m = m + 100;   // array stays the same
        }
        System.out.println("marks[0] is still " + marks[0]); // 70
        // Use a normal for loop when you need the index or want to modify elements.
        for (int i = 0; i < marks.length; i++) {
            marks[i] += 5;   // this really changes the array
        }
        System.out.println("marks[0] after normal for = " + marks[0]); // 75

        // ---------------------------------------------------------
        // 6. break AND continue
        // ---------------------------------------------------------
        // break    : exits the loop completely.
        // continue : skips the rest of the current round and jumps to the next round.
        System.out.print("\nbreak at 5: ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;               // loop ends here
            }
            System.out.print(i + " ");
        }
        System.out.println(); // 1 2 3 4

        System.out.print("continue on 3: ");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;            // skip 3, go to i = 4
            }
            System.out.print(i + " ");
        }
        System.out.println(); // 1 2 4 5

        // NOTE: In a for loop, continue still runs the update (i++).
        // In a while loop, continue skips the update if it is written AFTER it, so the loop can get stuck:
        //   int w = 0;
        //   while (w < 5) { if (w == 2) continue; w++; }   // INFINITE LOOP (w stays 2)
        // Fix: update w BEFORE the continue.

        // ---------------------------------------------------------
        // 7. LABELED break AND continue (for nested loops)
        // ---------------------------------------------------------
        // A plain break exits ONLY the innermost loop. A label lets you exit the outer loop.
        System.out.print("\nLabeled break: ");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) {
                    break outer;     // exits BOTH loops
                }
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();

        System.out.print("Labeled continue: ");
        outer2:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue outer2; // jumps to the next i
                }
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();

        // ---------------------------------------------------------
        // 8. NESTED LOOPS
        // ---------------------------------------------------------
        // A loop inside a loop. For each round of the OUTER loop, the INNER loop runs completely.
        // Total runs = outer count x inner count. (Time complexity grows: O(n x m).)
        System.out.println("\nRight triangle:");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();   // new line after each row
        }

        System.out.println("Pyramid:");
        for (int row = 1; row <= 4; row++) {
            for (int space = 1; space <= 4 - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * row - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // NOTE: The inner loop can't reuse the outer loop's variable name:
        //   for (int i = 0; i < 3; i++) { for (int i = 0; i < 3; i++) { } }   // ERROR

        // ---------------------------------------------------------
        // 9. INFINITE LOOPS
        // ---------------------------------------------------------
        // Loops that never end. Sometimes useful (servers, games), usually a bug.
        //   while (true) { ... }
        //   for (;;) { ... }
        // Exit them with break (or return).
        int count = 0;
        while (true) {
            count++;
            if (count == 3) {
                break;
            }
        }
        System.out.println("\nExited infinite loop at count = " + count);

        // ---------------------------------------------------------
        // 10. COMMON MISTAKES
        // ---------------------------------------------------------
        // a) Semicolon right after the for/while:
        //      for (int i = 0; i < 5; i++); { System.out.println("prints once"); }
        //    The ; is the (empty) loop body, so the block below runs only ONCE after the loop.
        //
        // b) Forgetting the update:        while (n <= 5) { print(n); }     // infinite
        //
        // c) Wrong direction:              for (int i = 10; i > 0; i++)     // infinite (until overflow)
        //
        // d) Off-by-one error with arrays: indexes go from 0 to length - 1.
        //      for (int i = 0; i <= marks.length; i++)   // ERROR at runtime: ArrayIndexOutOfBoundsException
        //      for (int i = 0; i < marks.length; i++)    // correct
        //
        // e) Using a small type as counter:
        //      for (byte b = 0; b < 200; b++)  // infinite, because byte wraps from 127 to -128
        //
        // f) Using float/double as a counter (precision errors):
        int rounds = 0;
        for (double x = 0; x < 1.0; x += 0.1) {
            rounds++;
        }
        System.out.println("double counter rounds = " + rounds); // 11, not 10!
        // 0.1 added ten times gives 0.9999999999999999, which is still < 1.0.
        // Use an int counter and calculate the double inside the loop instead.

        // ---------------------------------------------------------
        // 11. PRACTICAL EXAMPLES
        // ---------------------------------------------------------
        // a) Sum of 1 to 10
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("\nSum 1 to 10 = " + sum); // 55

        // b) Factorial of 5 (use long for bigger values, factorial grows very fast)
        long fact = 1;
        for (int i = 2; i <= 5; i++) {
            fact *= i;
        }
        System.out.println("5! = " + fact); // 120

        // c) Multiplication table
        System.out.print("Table of 5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(5 * i + " ");
        }
        System.out.println();

        // d) Digit tricks with while (% 10 gets the last digit, / 10 removes it)
        int num = 1234;
        int temp = num;
        int reversed = 0;
        int digitSum = 0;
        int digits = 0;
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            digitSum += digit;
            digits++;
            temp /= 10;
        }
        System.out.println("1234 -> reversed = " + reversed + ", digit sum = " + digitSum + ", digits = " + digits);
        // 4321, 10, 4

        // e) Prime check (only check divisors up to the square root, then break early)
        int candidate = 29;
        boolean isPrime = candidate > 1;
        for (int d = 2; d * d <= candidate; d++) {
            if (candidate % d == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(candidate + " is prime? " + isPrime); // true

        // f) First 8 Fibonacci numbers
        int f1 = 0, f2 = 1;
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 8; i++) {
            System.out.print(f1 + " ");
            int next = f1 + f2;
            f1 = f2;
            f2 = next;
        }
        System.out.println(); // 0 1 1 2 3 5 8 13
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * for        known number of repetitions
 * while      repeat while a condition is true (may run 0 times)
 * do-while   body runs at least ONCE, condition checked after (needs ; at the end)
 * for-each   read every element of an array/collection (no index)
 * ------------------------------------------------------------
 * break      exit the loop
 * continue   skip to the next round
 * label      break outer; / continue outer;   (for nested loops)
 * ------------------------------------------------------------
 * - Always make sure the loop's condition can become false (update the counter!).
 * - Array indexes: 0 to length - 1 (use i < arr.length).
 * - Never put ; right after for(...) or while(...).
 * - Don't use double/float as loop counters.
 * - for-each can't modify the array elements or give the index.
 * ------------------------------------------------------------
 */