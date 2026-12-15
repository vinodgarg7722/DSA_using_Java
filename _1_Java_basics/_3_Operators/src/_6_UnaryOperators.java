public class UnaryOperators {
    public static void main(String[] args) {

        // ---------------------------------------------------------
        // 0. WHAT IS A UNARY OPERATOR?
        // ---------------------------------------------------------
        // A unary operator works on ONE operand only.
        //   Unary   -> 1 operand   (-a, !a, ++a)
        //   Binary  -> 2 operands  (a + b)
        //   Ternary -> 3 operands  (cond ? x : y)
        //
        // Unary operators in Java:  +  -  ++  --  !  ~
        // NOTE: Unary operators have HIGHER precedence than binary operators like * / + -.

        // ---------------------------------------------------------
        // 1. UNARY PLUS (+) AND UNARY MINUS (-)
        // ---------------------------------------------------------
        int a = 10;
        System.out.println("+a = " + (+a)); // 10 (unary plus does nothing to the value)
        System.out.println("-a = " + (-a)); // -10 (changes the sign)
        System.out.println("-(-a) = " + (-(-a))); // 10 (negative of negative)

        // NOTE: Write -(-5), not --5. "--" is the decrement operator, so --5 is an ERROR.

        // NOTE: Unary + and - promote byte, short and char to int.
        byte b = 5;
        // byte negB = -b;   // ERROR: -b is an int, can't go into a byte without a cast
        int negB = -b;       // correct
        byte negB2 = (byte) -b; // correct with a cast
        System.out.println("\n-b (byte 5) = " + negB);

        char ch = 'A';
        System.out.println("+ch = " + (+ch)); // 65 (char promoted to int)

        // ---------------------------------------------------------
        // 2. INCREMENT (++) AND DECREMENT (--)
        // ---------------------------------------------------------
        // ++ adds 1, -- subtracts 1. Each has two forms: PREFIX and POSTFIX.
        int x = 5;

        // POSTFIX (x++): use the CURRENT value first, THEN change it.
        System.out.println("\nx++ gives " + (x++)); // 5
        System.out.println("x is now " + x);        // 6

        // PREFIX (++x): change it FIRST, THEN use the new value.
        System.out.println("++x gives " + (++x));   // 7
        System.out.println("x is now " + x);        // 7

        System.out.println("x-- gives " + (x--));   // 7, x becomes 6
        System.out.println("--x gives " + (--x));   // 5, x is 5

        // MEMORY TRICK:
        //   x++  -> "value first, then change"
        //   ++x  -> "change first, then value"
        // NOTE: When written as a separate statement (x++; or ++x;), both do the same thing.

        // ---------------------------------------------------------
        // 3. ++ AND -- INSIDE EXPRESSIONS (TRICKY)
        // ---------------------------------------------------------
        int p = 5;
        int r1 = p++ + ++p;
        // Step 1: p++ gives 5, p becomes 6
        // Step 2: ++p makes p 7, gives 7
        // r1 = 5 + 7 = 12
        System.out.println("\np++ + ++p = " + r1 + ", p = " + p); // 12, 7

        int q = 5;
        int r2 = q-- - --q;
        // q-- gives 5, q becomes 4; --q makes q 3, gives 3 -> 5 - 3 = 2
        System.out.println("q-- - --q = " + r2 + ", q = " + q); // 2, 3

        // The compiler reads left to right and picks the longest operator:
        int u = 5, v = 3;
        int r3 = u+++v;      // read as (u++) + v = 5 + 3 = 8
        System.out.println("u+++v = " + r3 + ", u = " + u); // 8, 6
        // TIP: Avoid writing such confusing code. Use separate lines.

        // ---------------------------------------------------------
        // 4. THE x = x++ TRAP
        // ---------------------------------------------------------
        int t = 5;
        t = t++;   // t++ returns old value 5, increments t to 6, then 5 is assigned back
        System.out.println("\nt = t++ -> " + t); // 5 (NOT 6)

        // ---------------------------------------------------------
        // 5. WHERE ++ AND -- CAN AND CAN'T BE USED
        // ---------------------------------------------------------
        // Works only on VARIABLES (something that can store a value).
        // 5++;          // ERROR: constant
        // (a + b)++;    // ERROR: expression
        // final int F = 3; F++;   // ERROR: final variable

        // Works on every numeric type, including char and double.
        char letter = 'A';
        letter++;                     // 'B'
        double d = 2.5;
        d++;                          // 3.5
        System.out.println("letter++ -> " + letter + ", double d++ -> " + d);

        // NOTE: ++ and -- automatically cast back, so no error on byte/short/char.
        byte small = 127;
        small++;                      // wraps around to -128 (overflow, no error)
        System.out.println("byte 127 ++ -> " + small); // -128

        // Works on wrapper classes too (autoboxing).
        Integer boxed = 10;
        boxed++;
        System.out.println("Integer boxed++ -> " + boxed); // 11

        // ---------------------------------------------------------
        // 6. NEGATING THE MINIMUM VALUE (OVERFLOW)
        // ---------------------------------------------------------
        int min = Integer.MIN_VALUE;   // -2147483648
        System.out.println("\n-MIN_VALUE = " + (-min)); // -2147483648 (still negative!)
        // Reason: +2147483648 doesn't fit in an int (max is 2147483647), so it wraps around.
        // Math.abs(Integer.MIN_VALUE) also returns a negative number for the same reason.

        // ---------------------------------------------------------
        // 7. LOGICAL NOT (!)
        // ---------------------------------------------------------
        // Works ONLY on boolean. Reverses true <-> false.
        boolean flag = true;
        System.out.println("\n!flag = " + (!flag));       // false
        System.out.println("!!flag = " + (!!flag));       // true (double negation)

        // Toggle a boolean:
        flag = !flag;   // true -> false
        flag = !flag;   // false -> true
        System.out.println("After toggling twice: " + flag); // true

        // NOTE: !5 is an ERROR in Java (not allowed on int, unlike C/C++).
        // NOTE: Put brackets when negating a comparison: !(a > b), not !a > b.
        System.out.println("!(10 > 5) = " + (!(10 > 5))); // false

        // ---------------------------------------------------------
        // 8. BITWISE COMPLEMENT (~)
        // ---------------------------------------------------------
        // Flips every bit (0 -> 1, 1 -> 0). Works on integer types only.
        // Formula: ~n = -(n + 1)
        System.out.println("\n~5  = " + (~5));    // -6
        System.out.println("~0  = " + (~0));      // -1
        System.out.println("~-1 = " + (~-1));     // 0
        System.out.println("~-6 = " + (~-6));     // 5
        // Why? Negative numbers are stored in 2's complement: -n = ~n + 1, so ~n = -n - 1.
        // (Covered in detail in the Bitwise Operators topic.)

        // ---------------------------------------------------------
        // 9. PRECEDENCE
        // ---------------------------------------------------------
        // Unary operators run BEFORE * / % + -
        System.out.println("\n-2 * 3 = " + (-2 * 3));       // -6
        int w = 5;
        System.out.println("-w++ = " + (-w++) + ", w = " + w); // -5, 6  (w++ first, then minus)

        // Unary operators are evaluated RIGHT to LEFT: !-+~ stack up from the right.
        System.out.println("-~5 = " + (-~5)); // ~5 = -6, then -(-6) = 6

        // ---------------------------------------------------------
        // 10. COMMON USE: LOOPS
        // ---------------------------------------------------------
        System.out.print("\nCount up:   ");
        for (int i = 1; i <= 5; i++) {   // i++ here: prefix or postfix gives the same result
            System.out.print(i + " ");
        }
        System.out.print("\nCount down: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Using postfix to use a value then move on (like an index):
        int[] arr = new int[3];
        int idx = 0;
        arr[idx++] = 10;   // arr[0] = 10, then idx = 1
        arr[idx++] = 20;   // arr[1] = 20, then idx = 2
        arr[idx++] = 30;   // arr[2] = 30, then idx = 3
        System.out.println("arr = " + arr[0] + ", " + arr[1] + ", " + arr[2] + " | idx = " + idx);
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * +    unary plus        no change (promotes byte/short/char to int)
 * -    unary minus       changes the sign
 * ++   increment         ++x change first, x++ use first
 * --   decrement         --x change first, x-- use first
 * !    logical NOT       boolean only, reverses true/false
 * ~    bitwise NOT       flips all bits, ~n = -(n + 1)
 * ------------------------------------------------------------
 * - Unary operators take ONE operand and have higher precedence than binary ones.
 * - ++ and -- work only on variables, not on constants or expressions.
 * - ++ and -- include a hidden cast (byte b++ is fine).
 * - x = x++ leaves x unchanged.
 * - -Integer.MIN_VALUE stays negative because of overflow.
 * ------------------------------------------------------------
 */