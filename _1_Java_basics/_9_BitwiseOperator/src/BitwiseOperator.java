public class BitwiseOperator {
    public static void main(String[] args) {
        int a = 5;  // Binary (8-bit view): 0000 0101
        int b = 3;  // Binary (8-bit view): 0000 0011

        // 1. Bitwise AND (&): 1 only when BOTH bits are 1
        // 0101 & 0011 = 0001 -> 1
        int andResult = a & b;

        // 2. Bitwise OR (|): 1 when AT LEAST ONE bit is 1
        // 0101 | 0011 = 0111 -> 7
        int orResult = a | b;

        // 3. Bitwise XOR (^): 1 when bits are DIFFERENT
        // 0101 ^ 0011 = 0110 -> 6
        int xorResult = a ^ b;

        // 4. Bitwise NOT (~): flips every bit (0 -> 1, 1 -> 0)
        // For signed int, ~n equals -(n + 1): ~5 = -6
        int notResult = ~a;

        // 5. Left Shift (<<): shifts bits left, fills right with 0
        // 0101 << 1 = 1010 -> 10 (multiplies by 2^1)
        int leftShift = a << 1;

        // 6. Signed Right Shift (>>): shifts bits right, preserves sign bit
        // 0101 >> 1 = 0010 -> 2 (divides by 2^1, rounding toward -infinity)
        int rightShift = a >> 1;

        // 7. Unsigned Right Shift (>>>): shifts bits right, fills left with 0
        int neg = -8;
        int unsignedRightShift = neg >>> 1; // Large positive int (sign bit becomes 0)

        System.out.println("a & b   = " + andResult);
        System.out.println("a | b   = " + orResult);
        System.out.println("a ^ b   = " + xorResult);
        System.out.println("~a      = " + notResult);
        System.out.println("a << 1  = " + leftShift);
        System.out.println("a >> 1  = " + rightShift);
        System.out.println("-8 >>> 1 = " + unsignedRightShift);
    }
}