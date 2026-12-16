/*
url : https://leetcode.com/problems/powx-n/

/*
 * Thinking Process:
 * - Linear bottleneck: Multiplying x by itself n times takes O(n) operations and times out when n reaches 2^31 - 1.
 * - Binary decomposition: Every exponent N can be written as a sum of powers of 2 using its binary bits.
 * - Repeated squaring: Squaring x on each step doubles the exponent capacity (x -> x^2 -> x^4 -> x^8).
 * - Bitwise contribution: Whenever the lowest bit of N is 1 ((N & 1) != 0), the current power of x multiplies into ans.
 * - Overflow protection: Widening n to long N before negating prevents -(-2147483648) from overflowing 32-bit int limits.
 *
 * Approach:
 * - Zero check: Return 1 immediately when n == 0.
 * - Sign normalization: Copy n into long N, and if n < 0, invert x to 1 / x and negate N.
 * - Iterative exponentiation: Loop while N >= 1, multiplying ans by x whenever N is odd.
 * - State reduction: Square x and halve N on every iteration until N reaches 0.
 *
 * Complexity:
 * - Time: O(log |n|)
 * - Space: O(1)
 */
*/

class Solution {
    public double myPow(double x, int n) {
        // Base case: any number to the power 0 equals 1
        if (n == 0) {
            return 1;
        }

        // Promote n to 64-bit long before negation to avoid Integer.MIN_VALUE overflow
        long N = n;

        // Convert negative exponent using x^(-N) = (1 / x)^N
        if (n < 0) {
            x = 1 / x;
            N = -N;
        }

        double ans = 1;

        // Binary exponentiation: process exponent bits from LSB to MSB
        while (N >= 1) {
            // If current bit is 1 (odd exponent), multiply current power of x into ans
            if ((N & 1) != 0) {
                ans *= x;
                N--; // Aligns exponent to even (optional since integer N / 2 truncates)
            }

            // Square the base and halve the remaining exponent
            x *= x;
            N /= 2;
        }

        return ans;
    }
}
