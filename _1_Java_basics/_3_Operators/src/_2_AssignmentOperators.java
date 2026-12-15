public class AssignmentOperators {
    public static void main(String[] args) {

        // ---------------------------------------------------------
        // 1. SIMPLE ASSIGNMENT:  =
        // ---------------------------------------------------------
        // Stores the value on the RIGHT into the variable on the LEFT.
        // NOTE: The left side must always be a variable (you can't write 5 = x).
        // NOTE: "=" is assignment, "==" is comparison. They are NOT the same.
        int a = 10;
        System.out.println("a = " + a); // 10

        // ---------------------------------------------------------
        // 2. COMPOUND ASSIGNMENT:  +=  -=  *=  /=  %=
        // ---------------------------------------------------------
        // a += 5  is a short form of  a = a + 5
        int y = 10;
        y += 5;  // y = y + 5  -> 15
        System.out.println("\ny += 5  -> " + y);
        y -= 3;  // y = y - 3  -> 12
        System.out.println("y -= 3  -> " + y);
        y *= 2;  // y = y * 2  -> 24
        System.out.println("y *= 2  -> " + y);
        y /= 5;  // y = y / 5  -> 4 (integer division, decimal part dropped)
        System.out.println("y /= 5  -> " + y);
        y %= 3;  // y = y % 3  -> 1 (remainder)
        System.out.println("y %= 3  -> " + y);

        // NOTE: The whole right side is calculated FIRST, then the operator is applied.
        int z = 10;
        z *= 2 + 3;  // z = z * (2 + 3) = 50, NOT (z * 2) + 3 = 23
        System.out.println("\nz *= 2 + 3 -> " + z); // 50

        // ---------------------------------------------------------
        // 3. HIDDEN TYPE CASTING IN COMPOUND ASSIGNMENT (IMPORTANT)
        // ---------------------------------------------------------
        // Compound operators automatically cast the result back to the variable's type.
        // The decimal part is silently lost (no error, no warning).
        int i = 10;
        i += 3.7;     // i = (int)(i + 3.7) = (int) 13.7 = 13
        System.out.println("\nint i += 3.7 -> " + i); // 13

        int j = 10;
        j *= 2.5;     // j = (int)(10 * 2.5) = 25
        System.out.println("int j *= 2.5 -> " + j);   // 25

        // A normal assignment does NOT do this and gives a compile error:
        // i = i + 3.7;   // ERROR: double cannot be converted to int (needs explicit cast)
        i = (int) (i + 3.7); // correct long form

        // The same applies to byte, short and char:
        byte small = 10;
        small += 5;              // works fine
        // small = small + 5;    // ERROR: byte + int = int, needs a cast
        System.out.println("byte small += 5 -> " + small); // 15

        char ch = 'A';
        ch += 1;                 // 'A' (65) + 1 = 66 -> 'B'
        System.out.println("char ch += 1 -> " + ch); // B

        // ---------------------------------------------------------
        // 4. CHAINED ASSIGNMENT
        // ---------------------------------------------------------
        // Assignment works from RIGHT to LEFT.
        int p, q, r;
        p = q = r = 5;  // r = 5, then q = r, then p = q
        System.out.println("\np = " + p + ", q = " + q + ", r = " + r); // 5 5 5

        // NOTE: Declaring and chaining together works only if the first variable already exists:
        // int m = n = 5;   // ERROR if n is not declared before

        // ---------------------------------------------------------
        // 5. ASSIGNMENT RETURNS A VALUE
        // ---------------------------------------------------------
        // An assignment is also an expression: it gives back the assigned value.
        int k;
        System.out.println("\n(k = 7) gives " + (k = 7)); // 7
        // Common use: read and test in one line, e.g. while ((line = reader.readLine()) != null)

        // ---------------------------------------------------------
        // 6. COMPOUND ASSIGNMENT WITH STRINGS
        // ---------------------------------------------------------
        // += on a String appends to it.
        String s = "Hello";
        s += " World";   // "Hello World"
        s += 5;          // "Hello World5" (number is converted to text)
        System.out.println("\n" + s);
        // NOTE: Only += works with Strings. -=, *=, /= give an error.
        // NOTE: Strings are immutable, so s += ... creates a NEW String every time.
        // Inside big loops, use StringBuilder instead.

        // ---------------------------------------------------------
        // 7. BITWISE COMPOUND ASSIGNMENT:  &=  |=  ^=  <<=  >>=  >>>=
        // ---------------------------------------------------------
        // (Covered in detail in the Bitwise Operators topic.)
        int n = 6;   // 110 in binary
        n &= 3;      // 110 & 011 = 010 -> 2
        System.out.println("\nn &= 3   -> " + n);
        n |= 8;      // 0010 | 1000 = 1010 -> 10
        System.out.println("n |= 8   -> " + n);
        n ^= 5;      // 1010 ^ 0101 = 1111 -> 15
        System.out.println("n ^= 5   -> " + n);
        n <<= 2;     // shift left by 2 = multiply by 4 -> 60
        System.out.println("n <<= 2  -> " + n);
        n >>= 1;     // shift right by 1 = divide by 2 -> 30
        System.out.println("n >>= 1  -> " + n);
        n >>>= 1;    // unsigned shift right by 1 -> 15
        System.out.println("n >>>= 1 -> " + n);

        // ---------------------------------------------------------
        // 8. COMMON TRAP:  x = x++
        // ---------------------------------------------------------
        // x++ returns the OLD value, then x is overwritten with that old value.
        int x = 5;
        x = x++;
        System.out.println("\nx = x++ -> " + x); // 5 (NOT 6)

        // ---------------------------------------------------------
        // 9. SWAPPING TWO VARIABLES
        // ---------------------------------------------------------
        int first = 10, second = 20;

        // Method 1: using a temporary variable (clearest, always safe)
        int temp = first;
        first = second;
        second = temp;
        System.out.println("\nAfter swap: first = " + first + ", second = " + second); // 20, 10

        // Method 2: without a temp variable (using + and -)
        first = first + second;   // 30
        second = first - second;  // 20 (old first)
        first = first - second;   // 10 (old second)
        System.out.println("After 2nd swap: first = " + first + ", second = " + second); // 10, 20
        // NOTE: Method 2 can overflow with very large ints. Prefer Method 1.

        // ---------------------------------------------------------
        // 10. ASSIGNMENT WITH final
        // ---------------------------------------------------------
        // A final variable can be assigned only ONCE.
        final int MAX = 100;
        // MAX = 200;   // ERROR: cannot assign a value to final variable
        // MAX += 1;    // ERROR for the same reason
        System.out.println("\nMAX = " + MAX);

        // ---------------------------------------------------------
        // 11. ASSIGNMENT OF PRIMITIVES vs REFERENCES (arrays/objects)
        // ---------------------------------------------------------
        // Primitives (int, double, char, boolean...): the VALUE is copied.
        int c1 = 5;
        int c2 = c1;
        c2 = 99;
        System.out.println("c1 = " + c1 + ", c2 = " + c2); // 5, 99 (independent)

        // Arrays/objects: the REFERENCE (address) is copied, not the data.
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;     // both names point to the SAME array
        arr2[0] = 99;
        System.out.println("arr1[0] = " + arr1[0]); // 99 (changed through arr2!)

        // ---------------------------------------------------------
        // 12. WIDENING vs NARROWING IN SIMPLE ASSIGNMENT
        // ---------------------------------------------------------
        int whole = 42;
        double wide = whole;          // automatic (int -> double), no data loss
        // int narrow = 3.99;         // ERROR: needs an explicit cast
        int narrow = (int) 3.99;      // 3 (decimal part is truncated, not rounded)
        System.out.println("\nwide = " + wide + ", narrow = " + narrow); // 42.0, 3
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * =     assign
 * +=    a = a + b          -=    a = a - b
 * *=    a = a * b          /=    a = a / b
 * %=    a = a % b
 * &=    a = a & b          |=    a = a | b          ^=   a = a ^ b
 * <<=   a = a << b         >>=   a = a >> b         >>>= a = a >>> b
 * ------------------------------------------------------------
 * - Assignment works RIGHT to LEFT (p = q = r = 5).
 * - Compound operators include a hidden cast: int x += 3.7 compiles and drops the .7.
 * - Right side is fully calculated first: z *= 2 + 3 means z = z * 5.
 * - For arrays/objects, = copies the reference, not the data.
 * - final variables can be assigned only once.
 * ------------------------------------------------------------
 */