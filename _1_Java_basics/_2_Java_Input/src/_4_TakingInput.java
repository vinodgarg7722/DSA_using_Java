import java.util.Scanner;

public class TakingInput {

    /*
     * THEORY 1: main method
     * - Standard signature: public static void main(String[] args)
     * - It works on all Java versions.
     * - In Java 25+, "static void main()" also works (instance main / simplified main),
     *   but it is safer to use the standard signature.
     */
    public static void main(String[] args) {

        /*
         * THEORY 2: Scanner
         * - Scanner is a class from java.util used to read input.
         * - System.in means input comes from the keyboard.
         * - Scanner reads input as a stream and keeps it in a BUFFER (temporary storage).
         */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your lucky number : ");

        /*
         * THEORY 3: nextInt()
         * - Reads only the number (an int).
         * - It stops at whitespace and does NOT consume the Enter key (\n).
         * - After typing 7 and pressing Enter, the buffer holds: "\n"
         */
        int num_1 = sc.nextInt();

        /*
         * THEORY 4: The leftover newline problem
         * - Methods like next(), nextInt(), nextDouble() leave the \n in the buffer.
         * - If nextLine() is called next, it reads that leftover \n and returns an empty
         *   string without waiting for you to type anything.
         * - FIX: call sc.nextLine() once to consume the leftover \n.
         */
        sc.nextLine();

        System.out.println("lucky number is : " + num_1);

        System.out.print("Enter your Name : ");

        /*
         * THEORY 5: next()
         * - Reads only ONE word, up to the first space.
         * - If you type "vinod garg", name = "vinod".
         * - The leftover " garg\n" stays in the buffer.
         */
        String name = sc.next();

        /*
         * THEORY 6: Clearing the rest of the line
         * - sc.nextLine() here consumes the leftover " garg\n".
         * - Without it, the next nextLine() would read " garg" and skip your input.
         */
        sc.nextLine();

        System.out.println("Your name is : " + name);

        System.out.print("Enter your fullName : ");

        /*
         * THEORY 7: nextLine()
         * - Reads the ENTIRE line, including spaces, until Enter is pressed.
         * - It also consumes the \n at the end, so the buffer is clean afterwards.
         * - If you type "vinod garg", fullname = "vinod garg".
         * - NOTE: nextLine() does NOT stop at a space. Only next() does.
         */
        String fullname = sc.nextLine();

        System.out.println("Your full name is : " + fullname);

        /*
         * THEORY 8: close()
         * - Closes the Scanner and releases the resource.
         * - Good habit to always close it when you are done.
         */
        sc.close();
    }
}

/*
 * QUICK SUMMARY TABLE
 * -----------------------------------------------------------------
 * Method        | Reads                  | Leaves \n in buffer?
 * -----------------------------------------------------------------
 * nextInt()     | one integer            | Yes
 * nextDouble()  | one decimal number     | Yes
 * next()        | one word (till space)  | Yes
 * nextLine()    | whole line with spaces | No (it consumes it)
 * -----------------------------------------------------------------
 *
 * GOLDEN RULE:
 * If you call nextLine() AFTER nextInt(), nextDouble() or next(),
 * add an extra sc.nextLine() first to clear the leftover newline.
 */