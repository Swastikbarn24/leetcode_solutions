/*
url : https://leetcode.com/problems/longest-common-prefix/

## How We Solved the Problem
- Pick `strs[0]` as the reference string and iterate `col` from `0` to `str.length() - 1`.
- For each column `col`, read `target = str.charAt(col)` and compare it against `strs[row].charAt(col)` for every `row` from `1` to `strs.length - 1`.
- If any string ends (`col >= strs[row].length()`) or has a different character (`strs[row].charAt(col) != target`), immediately return `str.substring(0, col)`.
- If the outer loop finishes without returning, `strs[0]` is a prefix of every string, so return `str`.

## Thinking Process
- Use vertical scanning instead of binary search on prefix length so we avoid repeated `substring(...)` allocations and the extra `log k` factor.
- Compare character-by-character across rows (`row = 1` to `strs.length - 1`) for one column (`col`) at a time so mismatches cut off early without scanning past the common prefix.
- Guard `col >= strs[row].length()` before calling `strs[row].charAt(col)` to prevent `StringIndexOutOfBoundsException` when shorter strings appear.

## Complexity
- Time Complexity: O(n * k) worst case (or O(S) total characters), where n is `strs.length` and k is the length of the shortest string / longest common prefix. Each character index up to the common prefix length is checked across up to n strings once.
- Space Complexity: O(1) auxiliary space (ignoring the returned prefix string), since no extra arrays or intermediate candidate strings are allocated.
*/

class Solution {
    public String longestCommonPrefix(String[] strs) {
        // Use the first string as the reference candidate for prefix characters
        String str = strs[0];

        // Scan column by column (character index `col`) across `str`
        for (int col = 0; col < str.length(); col++) {
            char target = str.charAt(col); // Expected character at position `col`

            // Check the same column index across every remaining string
            for (int row = 1; row < strs.length; row++) {
                // Stop if this string is too short for `col` or its character differs from `target`
                if (col >= strs[row].length() || strs[row].charAt(col) != target) {
                    return str.substring(0, col); // Return prefix matched before mismatch
                }
            }
        }

        // All characters of `str` matched across all strings
        return str;
    }
}
