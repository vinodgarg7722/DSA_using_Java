public class ArithmeticOperators {
    static void main() {
        int a = 17;
        int b = 5;

        // ---------------------------------------------------------
        // 1. BASIC ARITHMETIC OPERATORS:  +  -  *  /  %
        // ---------------------------------------------------------
        System.out.println("a + b = " + (a + b)); // 22  (addition)
        System.out.println("a - b = " + (a - b)); // 12  (subtraction)
        System.out.println("a * b = " + (a * b)); // 85  (multiplication)
        System.out.println("a / b = " + (a / b)); // 3   (quotient)
        System.out.println("a % b = " + (a % b)); // 2   (remainder)

        // NOTE: Always put the calculation inside brackets when joining with a String.
        // "a + b = " + a + b  -> prints "a + b = 175" (concatenation, NOT addition!)
        System.out.println("Wrong way : a + b = " + a + b);
        System.out.println("Right way : a + b = " + (a + b));

        // ---------------------------------------------------------
        // 2. INTEGER DIVISION
        // ---------------------------------------------------------
        // NOTE: int / int always gives an int. The decimal part is DISCARDED (not rounded).
        System.out.println("17 / 5 = " + (17 / 5));        // 3, not 3.4
        System.out.println("5 / 2 = " + (5 / 2));            // 2, not 2.5

        // To get a decimal result, make at least ONE operand a double (or cast it).
        System.out.println("17 / 5.0 = " + (17 / 5.0));      // 3.4
        System.out.println("(double) a / b = " + ((double) a / b)); // 3.4

        // COMMON MISTAKE: casting AFTER the division is too late.
        System.out.println("(double) (a / b) = " + ((double) (a / b))); // 3.0 (already truncated)

        // ---------------------------------------------------------
        // 3. MODULUS (%) OPERATOR
        // ---------------------------------------------------------
        // Gives the REMAINDER after division.
        // Uses: even/odd check, last digit of a number, wrapping around (clock, circular array).
        int num = 1234;
        System.out.println("Last digit of 1234 = " + (num % 10));  // 4
        System.out.println("Remove last digit  = " + (num / 10));    // 123
        System.out.println("Is 10 even? " + (10 % 2 == 0));          // true

        // NOTE: The sign of the result follows the LEFT operand (dividend).
        System.out.println("-17 % 5 = " + (-17 % 5));    // -2
        System.out.println("17 % -5 = " + (17 % -5));    // 2

        // NOTE: % also works with decimals in Java (unlike C/C++).
        System.out.println("10.5 % 3 = " + (10.5 % 3));  // 1.5

        // ---------------------------------------------------------
        // 4. DIVISION BY ZERO
        // ---------------------------------------------------------
        int zero = 0;
        try {
            System.out.println(a / zero);
        } catch (ArithmeticException e) {
            // int / 0 and int % 0 throw ArithmeticException at runtime.
            System.out.println("int / 0 -> ArithmeticException: " + e.getMessage());
        }

        // double / 0 does NOT throw an exception.
        System.out.println("5.0 / 0 = " + (5.0 / 0));    // Infinity
        System.out.println("-5.0 / 0 = " + (-5.0 / 0));  // -Infinity
        System.out.println("0.0 / 0 = " + (0.0 / 0));    // NaN (Not a Number)

        // ---------------------------------------------------------
        // 5. INCREMENT (++) AND DECREMENT (--)
        // ---------------------------------------------------------
        int x = 5;

        // POST-increment: use the value FIRST, then increase.
        System.out.println("\nx++ = " + (x++)); // prints 5, x becomes 6
        System.out.println("x now = " + x);     // 6

        // PRE-increment: increase FIRST, then use the value.
        System.out.println("++x = " + (++x));   // x becomes 7, prints 7

        System.out.println("x-- = " + (x--));   // prints 7, x becomes 6
        System.out.println("--x = " + (--x));   // x becomes 5, prints 5

        // NOTE: If used alone (x++; or ++x;), both do exactly the same thing.

        // ---------------------------------------------------------
        // 6. COMPOUND ASSIGNMENT OPERATORS:  +=  -=  *=  /=  %=
        // ---------------------------------------------------------
        int y = 10;
        y += 5;  // y = y + 5  -> 15
        y -= 3;  // y = y - 3  -> 12
        y *= 2;  // y = y * 2  -> 24
        y /= 5;  // y = y / 5  -> 4 (integer division)
        y %= 3;  // y = y % 3  -> 1
        System.out.println("\ny after all compound operations = " + y);

        // NOTE: Compound operators do an automatic type cast.
        byte small = 10;
        small += 5;               // works fine
        // small = small + 5;     // ERROR: byte + int = int, needs a cast

        // ---------------------------------------------------------
        // 7. OPERATOR PRECEDENCE
        // ---------------------------------------------------------
        // Order: ()  ->  ++ --  ->  * / %  ->  + -   (same level: left to right)
        System.out.println("10 + 5 * 2 = " + (10 + 5 * 2));     // 20, not 30
        System.out.println("(10 + 5) * 2 = " + ((10 + 5) * 2));   // 30
        System.out.println("20 / 5 * 2 = " + (20 / 5 * 2));       // 8 (left to right)
        // TIP: When in doubt, use brackets.

        // ---------------------------------------------------------
        // 8. TYPE PROMOTION IN EXPRESSIONS
        // ---------------------------------------------------------
        // byte, short, char are automatically promoted to int in arithmetic.
        // int + double -> double,  int + long -> long,  int + float -> float
        char ch = 'A';
        System.out.println("'A' + 1 = " + (ch + 1));         // 66 (int)
        System.out.println("(char)('A' + 1) = " + (char) (ch + 1)); // B
        System.out.println("5 + 2.5 = " + (5 + 2.5));          // 7.5 (double)

        // ---------------------------------------------------------
        // 9. OVERFLOW
        // ---------------------------------------------------------
        // Java does NOT show an error when a value crosses the limit; it wraps around.
        int max = Integer.MAX_VALUE; // 2147483647
        System.out.println("MAX + 1 = " + (max + 1));        // -2147483648

        // Multiplying two ints that give a big result? Use long.
        int big = 100000;
        System.out.println("int:  100000 * 100000 = " + (big * big));          // wrong (overflow)
        System.out.println("long: 100000 * 100000 = " + ((long) big * big));    // 10000000000

        // ---------------------------------------------------------
        // 10. FLOATING-POINT PRECISION
        // ---------------------------------------------------------
        // double/float cannot store every decimal exactly.
        System.out.println("\n0.1 + 0.2 = " + (0.1 + 0.2));    // 0.30000000000000004
        // NOTE: Never compare doubles with ==. Use a small tolerance instead.
        System.out.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3)); // false
        System.out.println("Close enough? " + (Math.abs((0.1 + 0.2) - 0.3) < 1e-9)); // true


/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * +   addition (also joins Strings)
 * -   subtraction
 * *   multiplication
 * /   division   (int / int -> int, decimal part dropped)
 * %   remainder   (sign follows the left operand)
 * ++  increase by 1 (pre: change then use, post: use then change)
 * --  decrease by 1
 * ------------------------------------------------------------
 */
    }
}
