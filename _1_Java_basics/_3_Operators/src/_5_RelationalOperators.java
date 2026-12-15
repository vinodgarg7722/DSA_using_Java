public class RelationalOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // ---------------------------------------------------------
        // 1. RELATIONAL OPERATORS:  ==  !=  >  <  >=  <=
        // ---------------------------------------------------------
        // NOTE: Every relational operator gives a boolean result (true or false).
        System.out.println("a == b : " + (a == b)); // false (equal to)
        System.out.println("a != b : " + (a != b)); // true  (not equal to)
        System.out.println("a > b  : " + (a > b));  // false (greater than)
        System.out.println("a < b  : " + (a < b));  // true  (less than)
        System.out.println("a >= b : " + (a >= b)); // false (greater than or equal to)
        System.out.println("a <= b : " + (a <= b)); // true  (less than or equal to)

        // NOTE: Always put the comparison inside brackets when joining with a String.
        // "a > b : " + a > b  -> COMPILE ERROR (String > int makes no sense)

        // ---------------------------------------------------------
        // 2. STORING THE RESULT IN A BOOLEAN VARIABLE
        // ---------------------------------------------------------
        boolean isAdult = 18 >= 18;
        System.out.println("\nisAdult = " + isAdult); // true

        // ---------------------------------------------------------
        // 3. COMMON MISTAKE: = vs ==
        // ---------------------------------------------------------
        // =  is the ASSIGNMENT operator (stores a value).
        // == is the COMPARISON operator (checks equality).
        int x = 5;
        System.out.println("x == 5 : " + (x == 5)); // true
        // if (x = 5) { }   // COMPILE ERROR in Java (int cannot be used as boolean).
        // In C/C++ this would silently assign; Java protects you from it.

        // BUT with boolean variables this mistake does compile:
        boolean flag = false;
        // if (flag = true) { }  // assigns true to flag, always runs! Use (flag == true) or just (flag).

        // ---------------------------------------------------------
        // 4. COMPARING DIFFERENT NUMERIC TYPES
        // ---------------------------------------------------------
        // The smaller type is promoted automatically before comparing.
        int i = 5;
        double d = 5.0;
        System.out.println("\n5 == 5.0 : " + (i == d)); // true

        // char is compared using its ASCII/Unicode value.
        char c1 = 'A'; // 65
        char c2 = 'B'; // 66
        System.out.println("'A' < 'B' : " + (c1 < c2));   // true
        System.out.println("'a' > 'A' : " + ('a' > 'A')); // true (97 > 65)
        System.out.println("'A' == 65 : " + (c1 == 65));  // true

        // ---------------------------------------------------------
        // 5. FLOATING-POINT COMPARISON
        // ---------------------------------------------------------
        // NOTE: Never compare double/float with == because of precision errors.
        System.out.println("\n0.1 + 0.2 == 0.3 : " + (0.1 + 0.2 == 0.3)); // false
        // FIX: stop asking "are they EXACTLY equal?" and ask "are they CLOSE ENOUGH?"
        // Idea: if the difference between the two numbers is smaller than a tiny
        // limit (called TOLERANCE), treat them as equal.
        //
        // WHY == FAILS: decimals like 0.1 and 0.2 can't be stored exactly in binary,
        // so 0.1 + 0.2 is actually 0.30000000000000004, not exactly 0.3.
        double result = 0.1 + 0.2;     // 0.30000000000000004
        double expected = 0.3;
        double tolerance = 1e-9;       // 1e-9 = 1 x 10^-9 = 0.000000001 (largest difference we accept)

        // Step 1: find the difference.
        // Step 2: Math.abs() removes the minus sign, so only the SIZE of the difference matters
        //         (the difference can be negative, e.g. 0.3 - 0.30000000000000004).
        double difference = Math.abs(result - expected); // about 0.0000000000000000555

        // Step 3: compare the difference with the tolerance.
        System.out.println("Difference = " + difference);
        System.out.println("Close enough? " + (difference < tolerance)); // true

        // Same thing in one line:
        System.out.println("Close enough? " + (Math.abs((0.1 + 0.2) - 0.3) < 1e-9)); // true

        // NOTE: 1e-9 is not a fixed rule. Use 1e-6 or 1e-12 depending on the accuracy you need.
        // 1e-9 is just easier to read than 0.000000001.

        // NaN is not equal to anything, not even itself.
        double nan = 0.0 / 0;
        System.out.println("NaN == NaN : " + (nan == nan));          // false
        System.out.println("Is NaN? " + Double.isNaN(nan));          // true (correct way)

        // ---------------------------------------------------------
        // 6. COMPARING STRINGS (VERY IMPORTANT)
        // ---------------------------------------------------------
        // == on objects compares MEMORY ADDRESS (reference), not the content.
        // .equals() compares the actual CONTENT.
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");

        System.out.println("\ns1 == s2 : " + (s1 == s2));           // true  (same String pool object)
        System.out.println("s1 == s3 : " + (s1 == s3));             // false (different object in heap)
        System.out.println("s1.equals(s3) : " + s1.equals(s3));    // true  (same content)

        // RULE: Always use .equals() to compare Strings, never ==.
        // .equalsIgnoreCase() ignores uppercase/lowercase.
        System.out.println("\"Hello\".equalsIgnoreCase(\"hello\") : " + "Hello".equalsIgnoreCase("hello")); // true

        // NOTE: <, >, <=, >= do NOT work on Strings. Use compareTo() instead.
        // compareTo returns 0 if equal, negative if s1 < s2, positive if s1 > s2.
        System.out.println("\"apple\".compareTo(\"banana\") : " + "apple".compareTo("banana")); // negative

        // ---------------------------------------------------------
        // 7. boolean CAN ONLY USE == AND !=
        // ---------------------------------------------------------
        boolean p = true;
        boolean q = false;
        System.out.println("\np == q : " + (p == q)); // false
        System.out.println("p != q : " + (p != q));   // true
        // p > q  // COMPILE ERROR, <, >, <=, >= don't work on boolean.

        // ---------------------------------------------------------
        // 8. PRECEDENCE
        // ---------------------------------------------------------
        // Arithmetic runs BEFORE relational operators.
        System.out.println("\n5 + 3 > 2 * 3 : " + (5 + 3 > 2 * 3)); // 8 > 6 -> true

        // NOTE: Chained comparisons like 1 < x < 10 are NOT allowed in Java.
        int age = 25;
        // boolean ok = 18 < age < 30;          // COMPILE ERROR
        // Use logical AND (&&) to combine two comparisons:
        boolean ok = (age > 18) && (age < 30);
        System.out.println("18 < age < 30 : " + ok); // true

        // ---------------------------------------------------------
        // 9. USING RELATIONAL OPERATORS IN CONDITIONS
        // ---------------------------------------------------------
        if (a < b) {
            System.out.println("\na is smaller than b");
        } else {
            System.out.println("\na is not smaller than b");
        }

        // Ternary operator (short if-else)
        String result1 = (a > b) ? "a is greater" : "b is greater";
        System.out.println(result1);
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * ==   equal to                  (use .equals() for Strings/objects)
 * !=   not equal to
 * >    greater than
 * <    less than
 * >=   greater than or equal to
 * <=   less than or equal to
 * ------------------------------------------------------------
 * - The result is always boolean (true / false).
 * - boolean supports only == and !=.
 * - Never compare double with == ; use a tolerance.
 * - No chained comparisons: use && to combine conditions.
 * ------------------------------------------------------------
 */