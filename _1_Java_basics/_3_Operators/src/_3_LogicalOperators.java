public class LogicalOperators {
    public static void main(String[] args) {

        // ---------------------------------------------------------
        // 1. LOGICAL OPERATORS:  &&  (AND)    ||  (OR)    !  (NOT)
        // ---------------------------------------------------------
        // NOTE: Logical operators work ONLY on boolean values (true / false).
        // They are mostly used to combine several relational conditions.
        boolean t = true;
        boolean f = false;

        // AND (&&): true only if BOTH sides are true.
        System.out.println("true  && true  : " + (t && t)); // true
        System.out.println("true  && false : " + (t && f)); // false
        System.out.println("false && true  : " + (f && t)); // false
        System.out.println("false && false : " + (f && f)); // false

        // OR (||): true if AT LEAST ONE side is true.
        System.out.println("\ntrue  || true  : " + (t || t)); // true
        System.out.println("true  || false : " + (t || f));   // true
        System.out.println("false || true  : " + (f || t));   // true
        System.out.println("false || false : " + (f || f));   // false

        // NOT (!): reverses the value. It works on ONE operand (unary operator).
        System.out.println("\n!true  : " + (!t)); // false
        System.out.println("!false : " + (!f));   // true

        // TRICK TO REMEMBER:
        // AND -> "strict": needs everything to be true.
        // OR  -> "lenient": one true is enough.

        // ---------------------------------------------------------
        // 2. COMBINING RELATIONAL AND LOGICAL OPERATORS
        // ---------------------------------------------------------
        int age = 25;

        // NOTE: Java does NOT allow chained comparison like 18 < age < 30.
        // Write two separate conditions and join them with &&.
        boolean isYoungAdult = (age >= 18) && (age <= 30);
        System.out.println("\nIs young adult (18 to 30)? " + isYoungAdult); // true

        // OR example: outside a range
        boolean isOutside = (age < 18) || (age > 60);
        System.out.println("Is child or senior? " + isOutside); // false

        // ---------------------------------------------------------
        // 3. SHORT-CIRCUIT EVALUATION (VERY IMPORTANT)
        // ---------------------------------------------------------
        // && : if the LEFT side is false, the RIGHT side is NOT evaluated (result is already false).
        // || : if the LEFT side is true,  the RIGHT side is NOT evaluated (result is already true).
        int x = 5;
        boolean r1 = (x > 10) && (++x > 0); // left is false, so ++x never runs
        System.out.println("\nAfter && short-circuit, x = " + r1); // 5 (unchanged)

        boolean r2 = (x < 10) || (++x > 0); // left is true, so ++x never runs
        System.out.println("After || short-circuit, x = " + r2);   // 5 (unchanged)

        // USEFUL: short-circuit protects you from runtime errors.
        int divisor = 0;
        if (divisor != 0 && 10 / divisor > 1) {
            System.out.println("Safe division works");
        } else {
            System.out.println("Division skipped, no ArithmeticException"); // runs
        }

        String text = null;
        if (text != null && text.length() > 0) { // text.length() is never called when text is null
            System.out.println("Text has content");
        } else {
            System.out.println("Text is null or empty, no NullPointerException");
        }
        // NOTE: ORDER MATTERS. (text.length() > 0 && text != null) would crash on null.

        // ---------------------------------------------------------
        // 4. NON-SHORT-CIRCUIT OPERATORS:  &  and  |
        // ---------------------------------------------------------
        // On booleans, & and | give the same result as && and ||,
        // BUT they ALWAYS evaluate BOTH sides.
        int y = 5;
        boolean r3 = (y > 10) & (++y > 0); // both sides run
        System.out.println("\nAfter & (no short-circuit), y = " + y); // 6

        // NOTE: Prefer && and || in normal code. & and | are mainly used as BITWISE operators
        // on numbers (covered in the Bitwise Operators topic).

        // ---------------------------------------------------------
        // 5. XOR (^) ON BOOLEANS
        // ---------------------------------------------------------
        // true only if the two sides are DIFFERENT.
        System.out.println("\ntrue  ^ true  : " + (t ^ t)); // false
        System.out.println("true  ^ false : " + (t ^ f));   // true
        System.out.println("false ^ true  : " + (f ^ t));   // true
        System.out.println("false ^ false : " + (f ^ f));   // false

        // ---------------------------------------------------------
        // 6. PRECEDENCE:   !   then   &&   then   ||
        // ---------------------------------------------------------
        // && runs BEFORE ||, just like * runs before +.
        boolean p = true, q = false, r = false;
        System.out.println("\np || q && r   : " + (p || q && r));   // true || (false && false) = true
        System.out.println("(p || q) && r : " + ((p || q) && r));   // (true) && false = false
        // TIP: Use brackets to make your intention clear.

        // ---------------------------------------------------------
        // 7. PRACTICAL EXAMPLES
        // ---------------------------------------------------------
        // Leap year: divisible by 4 AND (not divisible by 100 OR divisible by 400)
        int year = 2024;
        boolean isLeap = (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
        System.out.println("\n" + year + " is leap year? " + isLeap); // true

        // Vowel check: use || to combine many options
        char ch = 'e';
        boolean isVowel = (ch == 'a') || (ch == 'e') || (ch == 'i') || (ch == 'o') || (ch == 'u');
        System.out.println(ch + " is vowel? " + isVowel); // true

        // Even number check using NOT
        int num = 7;
        boolean isOdd = !(num % 2 == 0);
        System.out.println(num + " is odd? " + isOdd); // true

        // ---------------------------------------------------------
        // 8. DE MORGAN'S LAWS (useful to simplify conditions)
        // ---------------------------------------------------------
        // !(A && B)  is the same as  !A || !B
        // !(A || B)  is the same as  !A && !B
        boolean A = true, B = false;
        System.out.println("\n!(A && B) = " + (!(A && B)) + " , !A || !B = " + (!A || !B)); // both true
        System.out.println("!(A || B) = " + (!(A || B)) + " , !A && !B = " + (!A && !B)); // both false

        // ---------------------------------------------------------
        // 9. COMMON MISTAKES
        // ---------------------------------------------------------
        // a) Using logical operators on numbers:
        //    int m = 5, n = 3;  if (m && n) { }   // COMPILE ERROR (not boolean, unlike C/C++)
        // b) Writing x == 1 || 2 instead of x == 1 || x == 2:
        //    if (x == 1 || 2) { }                 // COMPILE ERROR, 2 is not a boolean
        // c) Using & instead of && when you need short-circuit protection.
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * &&   AND   true only if both are true        (short-circuit)
 * ||   OR    true if at least one is true      (short-circuit)
 * !    NOT   reverses true/false
 * ^    XOR   true if both sides are different
 * &, | evaluate both sides always (no short-circuit)
 * ------------------------------------------------------------
 * TRUTH TABLE
 *   A      B    | A && B | A || B | A ^ B
 * true   true   | true   | true   | false
 * true   false  | false  | true   | true
 * false  true   | false  | true   | true
 * false  false  | false  | false  | false
 * ------------------------------------------------------------
 * - Precedence: !  >  &&  >  ||   (use brackets when unsure)
 * - Always put the safe check FIRST (null check, divisor != 0).
 * ------------------------------------------------------------
 */