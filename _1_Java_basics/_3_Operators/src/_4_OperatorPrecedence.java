public class OperatorPrecedence {

    // Helper methods used in section 10 to show the ORDER OF EVALUATION
    static int f() { System.out.print("f "); return 2; }
    static int g() { System.out.print("g "); return 3; }
    static int h() { System.out.print("h "); return 4; }

    public static void main(String[] args) {

        // =========================================================
        // WHAT ARE PRECEDENCE AND ASSOCIATIVITY?
        // =========================================================
        // PRECEDENCE    : decides WHICH operator runs first when an expression has different operators.
        //                 (like BODMAS: * runs before +)
        // ASSOCIATIVITY : decides the DIRECTION (left-to-right or right-to-left) when operators
        //                 have the SAME precedence.
        //
        // PRECEDENCE TABLE (highest to lowest)
        // ---------------------------------------------------------------------------
        //  Level | Operators                          | Associativity
        // ---------------------------------------------------------------------------
        //   1    | ()  []  .   (brackets, array, dot) | Left to Right
        //   2    | expr++  expr--   (postfix)         | Left to Right
        //   3    | ++expr  --expr  +  -  ~  !  (cast) | Right to Left   (unary)
        //   4    | *  /  %                            | Left to Right
        //   5    | +  -                               | Left to Right
        //   6    | <<  >>  >>>                        | Left to Right
        //   7    | <  <=  >  >=  instanceof           | Left to Right
        //   8    | ==  !=                             | Left to Right
        //   9    | &                                  | Left to Right
        //  10    | ^                                  | Left to Right
        //  11    | |                                  | Left to Right
        //  12    | &&                                 | Left to Right
        //  13    | ||                                 | Left to Right
        //  14    | ?:   (ternary)                     | Right to Left
        //  15    | =  +=  -=  *=  /=  %=  &=  etc.    | Right to Left
        // ---------------------------------------------------------------------------
        // MEMORY TRICK: Brackets > Unary > Arithmetic > Shift > Relational > Equality
        //               > Bitwise (& ^ |) > Logical (&& ||) > Ternary > Assignment

        // ---------------------------------------------------------
        // 1. ARITHMETIC PRECEDENCE
        // ---------------------------------------------------------
        // * / % run before + -
        System.out.println("10 + 5 * 2   = " + (10 + 5 * 2));    // 20 (5*2 first), NOT 30
        System.out.println("(10 + 5) * 2 = " + ((10 + 5) * 2));  // 30 (brackets first)

        int result1 = 10 + 20 / 5 * 3 - 4 % 3;
        // Step 1: 20 / 5 = 4     (/ % * are same level, go left to right)
        // Step 2: 4 * 3 = 12
        // Step 3: 4 % 3 = 1
        // Step 4: 10 + 12 - 1 = 21 (+ - left to right)
        System.out.println("10 + 20 / 5 * 3 - 4 % 3 = " + result1); // 21

        // ---------------------------------------------------------
        // 2. ASSOCIATIVITY: LEFT TO RIGHT (most binary operators)
        // ---------------------------------------------------------
        // Same-level operators are solved from left to right.
        System.out.println("\n20 / 5 * 2   = " + (20 / 5 * 2));   // (20/5)*2 = 8
        System.out.println("20 / (5 * 2) = " + (20 / (5 * 2)));   // 2
        System.out.println("100 - 20 - 10 = " + (100 - 20 - 10)); // (100-20)-10 = 70, NOT 90
        System.out.println("100 / 10 / 2 = " + (100 / 10 / 2));   // (100/10)/2 = 5, NOT 20

        // ---------------------------------------------------------
        // 3. ASSOCIATIVITY: RIGHT TO LEFT (assignment, unary, ternary)
        // ---------------------------------------------------------
        int a, b, c;
        a = b = c = 5;     // c = 5 first, then b = c, then a = b
        System.out.println("\na = " + a + ", b = " + b + ", c = " + c); // 5 5 5

        System.out.println("-~5 = " + (-~5));   // ~5 = -6 first (right), then -(-6) = 6
        System.out.println("!!true = " + (!!true)); // true

        // Ternary is right to left: A ? X : B ? Y : Z  is  A ? X : (B ? Y : Z)
        int marks = 15;
        String grade = marks > 20 ? "A" : marks > 10 ? "B" : "C";
        System.out.println("Grade = " + grade); // B

        // ---------------------------------------------------------
        // 4. STRING CONCATENATION WITH +
        // ---------------------------------------------------------
        // + is left to right, so the type of the left part decides what happens.
        System.out.println("\n2 + 3 + \"Hi\"   = " + (2 + 3 + "Hi"));    // 5Hi   (add first, then join)
        System.out.println("\"Hi\" + 2 + 3   = " + ("Hi" + 2 + 3));      // Hi23  (joins from the start)
        System.out.println("\"Hi\" + (2 + 3) = " + ("Hi" + (2 + 3)));    // Hi5   (brackets first)
        System.out.println("1 + 2 + \"A\" + 1 + 2 = " + (1 + 2 + "A" + 1 + 2)); // 3A12

        // ---------------------------------------------------------
        // 5. UNARY vs BINARY, POSTFIX vs PREFIX
        // ---------------------------------------------------------
        // Unary operators are higher than * / + -
        System.out.println("\n-2 * 3 = " + (-2 * 3)); // -6

        int i = 5;
        int r1 = i++ * 2;   // i++ gives 5 (then i = 6), 5 * 2 = 10
        System.out.println("i++ * 2 = " + r1 + ", i = " + i);  // 10, 6

        int j = 5;
        int r2 = ++j * 2;   // ++j makes j 6, 6 * 2 = 12
        System.out.println("++j * 2 = " + r2 + ", j = " + j);  // 12, 6

        // ---------------------------------------------------------
        // 6. CASTING PRECEDENCE
        // ---------------------------------------------------------
        // A cast (int) is a unary operator, so it applies ONLY to the thing right after it.
        System.out.println("\n(int) 3.7 + 1.5   = " + ((int) 3.7 + 1.5));   // 3 + 1.5 = 4.5
        System.out.println("(int) (3.7 + 1.5) = " + ((int) (3.7 + 1.5)));   // (int) 5.2 = 5

        // ---------------------------------------------------------
        // 7. SHIFT, RELATIONAL, EQUALITY
        // ---------------------------------------------------------
        // + - run BEFORE shift operators
        System.out.println("\n2 + 3 << 1 = " + (2 + 3 << 1));   // (2+3) << 1 = 10
        System.out.println("2 << 1 + 3 = " + (2 << 1 + 3));     // 2 << (1+3) = 32

        // Relational (> <) runs BEFORE equality (== !=)
        System.out.println("5 > 3 == true = " + (5 > 3 == true)); // (5 > 3) == true -> true

        // ---------------------------------------------------------
        // 8. BITWISE vs EQUALITY (COMMON TRAP)
        // ---------------------------------------------------------
        // == runs BEFORE & ^ |  (surprising!)
        // So  5 & 3 == 3  becomes  5 & (3 == 3)  ->  5 & true  -> COMPILE ERROR
        // System.out.println(5 & 3 == 3);   // ERROR
        System.out.println("\n(5 & 3) == 3 = " + ((5 & 3) == 3)); // 1 == 3 -> false
        // Order among bitwise: & first, then ^, then |
        System.out.println("1 | 2 & 3 = " + (1 | 2 & 3));  // 1 | (2 & 3) = 1 | 2 = 3

        // ---------------------------------------------------------
        // 9. LOGICAL OPERATORS: ! then && then ||
        // ---------------------------------------------------------
        System.out.println("\ntrue || false && false   = " + (true || false && false));   // true  (&& first)
        System.out.println("(true || false) && false = " + ((true || false) && false));   // false
        System.out.println("!true && false = " + (!true && false));      // false (! first)
        System.out.println("!(true && false) = " + (!(true && false)));  // true

        // Mixed example
        boolean mixed = 5 + 3 * 2 > 10 && 4 % 2 == 0 || false;
        // 3*2=6 -> 5+6=11 -> 11 > 10 = true
        // 4%2=0 -> 0 == 0 = true
        // true && true = true -> true || false = true
        System.out.println("5 + 3 * 2 > 10 && 4 % 2 == 0 || false = " + mixed); // true

        // ---------------------------------------------------------
        // 10. PRECEDENCE IS NOT ORDER OF EVALUATION (IMPORTANT)
        // ---------------------------------------------------------
        // Precedence decides HOW operands are grouped.
        // Java still evaluates operands from LEFT to RIGHT.
        System.out.print("\nf() + g() * h() calls in order: ");
        int r3 = f() + g() * h();       // calls f, g, h (left to right), but computes g*h first
        System.out.println("-> " + r3); // 2 + (3 * 4) = 14

        int k = 1;
        int r4 = k + k++ * k;
        // Left k = 1 (read first). k++ gives 1, k becomes 2. Last k = 2.
        // 1 + (1 * 2) = 3
        System.out.println("k + k++ * k = " + r4); // 3

        // ---------------------------------------------------------
        // 11. COMPOUND ASSIGNMENT HAS THE LOWEST PRECEDENCE
        // ---------------------------------------------------------
        int z = 10;
        z *= 2 + 3;      // the whole right side is solved first: z = z * (2 + 3)
        System.out.println("\nz *= 2 + 3 -> " + z); // 50

        // ---------------------------------------------------------
        // 12. BEST PRACTICE
        // ---------------------------------------------------------
        // Don't rely on memorising the table. Use brackets to make your intention obvious.
        boolean readable = ((5 + 3) * 2 > 10) && ((4 % 2) == 0);
        System.out.println("Readable version = " + readable); // true
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * Order (high -> low):
 *   ()  >  postfix ++ --  >  unary (++x, -, !, ~, cast)  >  * / %  >  + -
 *   >  << >> >>>  >  < <= > >= instanceof  >  == !=  >  &  >  ^  >  |
 *   >  &&  >  ||  >  ?:  >  = += -= ...
 *
 * Associativity:
 *   - Right to Left : unary, cast, ternary ?:, all assignments
 *   - Left to Right : almost everything else
 *
 * Traps to remember:
 *   - == runs BEFORE & ^ |  (use brackets: (a & b) == c)
 *   - && runs BEFORE ||
 *   - 2 + 3 + "Hi" = "5Hi" but "Hi" + 2 + 3 = "Hi23"
 *   - Precedence does NOT change left-to-right evaluation of operands.
 *   - When in doubt, use brackets.
 * ------------------------------------------------------------
 */