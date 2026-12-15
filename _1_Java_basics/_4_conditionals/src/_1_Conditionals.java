public class _1_Conditionals {
    public static void main(String[] args) {

        // =========================================================
        // WHAT ARE CONDITIONALS?
        // =========================================================
        // Conditionals let the program take DECISIONS: run some code only when a condition is true.
        // Java has:  if, if-else, else-if ladder, nested if, ternary (?:), switch.
        // NOTE: The condition inside if( ) must be a BOOLEAN (true/false).
        //       Unlike C/C++, if (1) or if (x) with an int is an ERROR in Java.

        // ---------------------------------------------------------
        // 1. SIMPLE if
        // ---------------------------------------------------------
        int age = 20;
        if (age >= 18) {
            System.out.println("You can vote");
        }

        // NOTE: Without braces { }, if controls ONLY the very next statement.
        if (age >= 18)
            System.out.println("Only this line belongs to the if");
        System.out.println("This line ALWAYS runs (it is outside the if)");
        // TIP: Always use braces, even for a single statement. It avoids bugs.

        // ---------------------------------------------------------
        // 2. if-else
        // ---------------------------------------------------------
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("\n" + number + " is even");
        } else {
            System.out.println("\n" + number + " is odd");   // runs
        }

        // ---------------------------------------------------------
        // 3. else-if LADDER
        // ---------------------------------------------------------
        // Conditions are checked TOP to BOTTOM. The FIRST true one runs, the rest are skipped.
        // else runs only if NOTHING above was true (optional).
        int marks = 78;
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");      // runs (78 >= 75)
        } else if (marks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // NOTE: ORDER MATTERS. If you write marks >= 50 first, then 78 gets Grade C
        // (it matches the first true condition) and the higher grades never run.
        // Always put the most specific / strictest condition first.

        // ---------------------------------------------------------
        // 4. NESTED if (if inside if)
        // ---------------------------------------------------------
        String username = "vinod";
        int password = 1234;
        if (username.equals("vinod")) {
            if (password == 1234) {
                System.out.println("\nLogin successful");     // runs
            } else {
                System.out.println("\nWrong password");
            }
        } else {
            System.out.println("\nUser not found");
        }

        // TIP: Nested ifs can often be shortened using &&
        if (username.equals("vinod") && password == 1234) {
            System.out.println("Login successful (using &&)");
        }

        // ---------------------------------------------------------
        // 5. DANGLING else
        // ---------------------------------------------------------
        // An else always belongs to the NEAREST if above it, no matter how you indent.
        int p = 5;
        if (p > 3)
            if (p > 10)
                System.out.println("p is big");
            else
                System.out.println("\np is medium");   // this else belongs to (p > 10), and runs
        // Use braces to make it clear which if the else belongs to.

        // ---------------------------------------------------------
        // 6. COMMON MISTAKES
        // ---------------------------------------------------------
        // a) Semicolon right after the condition:
        //      if (age > 100); { System.out.println("always prints"); }
        //    The ; is an EMPTY statement, so the block below is no longer part of the if.
        //
        // b) Using = instead of ==:
        //      if (age = 18) { }          // COMPILE ERROR (int is not a boolean)
        //      boolean flag = false;
        //      if (flag = true) { }       // compiles, but ASSIGNS true, so it always runs!
        //
        // c) Comparing Strings with == instead of .equals():
        String s1 = "hello";
        String s2 = new String("hello");
        System.out.println("\ns1 == s2      : " + (s1 == s2));        // false (different objects)
        System.out.println("s1.equals(s2) : " + s1.equals(s2));      // true  (same content)
        //
        // d) Chained comparison: if (18 < age < 30) is an ERROR. Use (age > 18 && age < 30).
        //
        // e) Variables declared inside an if block are NOT available outside it:
        if (age > 10) {
            int inside = 5;
        }
        // System.out.println(inside);   // ERROR: inside is out of scope

        // ---------------------------------------------------------
        // 7. TERNARY OPERATOR (?:) - SHORT FORM OF if-else
        // ---------------------------------------------------------
        // Syntax: condition ? valueIfTrue : valueIfFalse
        int n1 = 10, n2 = 25;
        int max = (n1 > n2) ? n1 : n2;
        System.out.println("\nMax = " + max); // 25

        System.out.println(number % 2 == 0 ? "Even" : "Odd"); // can be used directly inside print

        // Nested ternary (right to left): works, but gets hard to read quickly.
        String size = marks > 90 ? "Large" : marks > 50 ? "Medium" : "Small";
        System.out.println("Size = " + size); // Medium

        // NOTE: Both results should be compatible types.
        // int bad = (n1 > n2) ? 1 : "two";   // ERROR
        // NOTE: Use ternary only for simple choices. Use if-else for bigger logic.

        // ---------------------------------------------------------
        // 8. switch STATEMENT (classic style)
        // ---------------------------------------------------------
        // Compares ONE value against many fixed choices (cases).
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("\nMonday");
                break;
            case 2:
                System.out.println("\nTuesday");
                break;
            case 3:
                System.out.println("\nWednesday");   // runs
                break;
            default:
                System.out.println("\nInvalid day"); // runs if no case matches
        }

        // NOTE: break is IMPORTANT. Without it, execution FALLS THROUGH into the next cases.
        int level = 2;
        System.out.print("Fall-through demo: ");
        switch (level) {
            case 1:
                System.out.print("one ");
            case 2:
                System.out.print("two ");     // runs, and with no break...
            case 3:
                System.out.print("three ");   // ...this runs too
            case 4:
                System.out.print("four ");    // ...and this
                break;                        // stops here
            default:
                System.out.print("default ");
        }
        System.out.println(); // prints: two three four

        // Intentional fall-through: group several cases that do the same thing.
        char ch = 'e';
        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("'" + ch + "' is a vowel");   // runs
                break;
            default:
                System.out.println("'" + ch + "' is a consonant");
        }

        // switch works on Strings too (uses equals() internally, so it is case-sensitive).
        String command = "stop";
        switch (command) {
            case "start":
                System.out.println("Starting...");
                break;
            case "stop":
                System.out.println("Stopping...");   // runs
                break;
            default:
                System.out.println("Unknown command");
        }

        // RULES FOR switch:
        // - Allowed types: byte, short, char, int (and their wrappers), String, enum.
        // - NOT allowed: long, float, double, boolean (old Java versions).
        // - case values must be CONSTANTS (literals or final variables) and must be UNIQUE.
        // - default is optional and can be placed anywhere (usually last).
        // - switch checks only EQUALITY. For ranges (marks >= 90) use if-else.

        // ---------------------------------------------------------
        // 9. MODERN switch (Java 14+): ARROW STYLE
        // ---------------------------------------------------------
        // No break needed and NO fall-through. Multiple values can be put in one case.
        int month = 4;
        switch (month) {
            case 12, 1, 2 -> System.out.println("\nWinter");
            case 3, 4, 5 -> System.out.println("\nSpring");   // runs
            case 6, 7, 8 -> System.out.println("\nSummer");
            default -> System.out.println("\nOther season");
        }

        // ---------------------------------------------------------
        // 10. switch EXPRESSION (returns a value)
        // ---------------------------------------------------------
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 2 -> {
                // use a block when you need more than one statement, and 'yield' the result
                int leapDays = 28;
                yield leapDays;
            }
            default -> 30;
        };
        System.out.println("Days in month " + month + " = " + days); // 30

        // NOTE: A switch expression must cover ALL possible values (so default is required
        // for int/String), and it ends with a semicolon.

        // ---------------------------------------------------------
        // 11. PRACTICAL EXAMPLES
        // ---------------------------------------------------------
        // a) Largest of three numbers
        int x = 12, y = 45, z = 30;
        int largest;
        if (x >= y && x >= z) {
            largest = x;
        } else if (y >= z) {
            largest = y;
        } else {
            largest = z;
        }
        System.out.println("\nLargest of 12, 45, 30 = " + largest); // 45

        // b) Leap year: divisible by 4 AND (not by 100 OR divisible by 400)
        int year = 2024;
        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }

        // c) Simple calculator using switch
        double num1 = 10, num2 = 4;
        char op = '/';
        switch (op) {
            case '+' -> System.out.println("10 + 4 = " + (num1 + num2));
            case '-' -> System.out.println("10 - 4 = " + (num1 - num2));
            case '*' -> System.out.println("10 * 4 = " + (num1 * num2));
            case '/' -> {
                if (num2 != 0) {
                    System.out.println("10 / 4 = " + (num1 / num2));   // 2.5
                } else {
                    System.out.println("Cannot divide by zero");
                }
            }
            default -> System.out.println("Invalid operator");
        }
    }
}

/*
 * QUICK SUMMARY
 * ------------------------------------------------------------
 * if            run a block only when the condition is true
 * if-else       choose between two blocks
 * else-if       choose among many conditions (first true one wins)
 * nested if     if inside if (can often be replaced with &&)
 * ?:            short form of if-else, gives a value
 * switch        choose among fixed values (int, char, String, enum)
 * ------------------------------------------------------------
 * - Condition must be boolean.
 * - Always use braces { }.
 * - Use .equals() for Strings, never ==.
 * - Classic switch needs break (else fall-through); arrow switch (->) doesn't.
 * - switch checks equality only; use if-else for ranges.
 * - Put the strictest condition first in an else-if ladder.
 * ------------------------------------------------------------
 */