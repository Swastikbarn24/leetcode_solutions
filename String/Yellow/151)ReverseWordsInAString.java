/*
url : https://leetcode.com/problems/reverse-words-in-a-string/

## How the Question Is Solved
- Trim outer spaces via index pointers: Move f right past leading spaces and e left past trailing spaces instead of allocating a trimmed copy up front.
- Scan right-to-left: Start i at e and walk backward to f so the last word in s is processed first.
- Extract words by slice range: Keep e pointing to the end of the current candidate word. When s.charAt(i) == ' ', append s from i + 1 to e + 1 (exclusive end), add " " only if s.charAt(i + 1) != ' ', and reset e = i - 1.
- Flush the first word at i == f: When the scan reaches index f, append s from f to e + 1 with no trailing space.

## Thinking Process
- Avoid regex and extra arrays: Instead of s.trim().split("\\s+")—which runs regex matching and allocates a String[] plus per-word String objects—scan indices directly and append slices into a single StringBuilder.
- Track word endings (e) rather than scanning forward and backward separately: Keeping e at the right end of the active word lets a space at i immediately close the slice [i + 1, e + 1].
- Handle multiple spaces naturally: On consecutive spaces, s.charAt(i + 1) == ' ' prevents adding extra spaces and updates e = i - 1 until another word boundary is crossed.

## Complexity
- Time Complexity: O(n), where n is s.length(). Trimming f and e plus scanning i from e down to f each visit each character at most once, and sb.append(s, start, end) copies characters in linear total time.
- Space Complexity: O(n) auxiliary space for StringBuilder (plus the returned String), which is optimal in Java because String is immutable.
*/

class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder(); // Accumulates reversed words separated by single spaces
        int len = s.length();
        int f = 0; // Left boundary of non-space characters
        int e = len - 1; // Right boundary of non-space characters (also tracks current word's end index)

        // Skip leading spaces to find the first non-space index f
        while (f < len && s.charAt(f) == ' ') {
            f++;
        }

        // Skip trailing spaces to find the last non-space index e
        while (e >= f && s.charAt(e) == ' ') {
            e--;
        }

        // Scan backwards from e to f so words appear in reverse order
        int i = e;
        while (i >= f) {
            if (i == f) {
                // Reached the leftmost boundary; append the remaining prefix/word from i to e
                sb.append(s, i, e + 1);
            } else if (s.charAt(i) == ' ') {
                // Found a space: append the word just before index i (from i + 1 to e)
                sb.append(s, i + 1, e + 1);

                // Append a single space only when i + 1 started a real word (skips extra spaces)
                if (s.charAt(i + 1) != ' ') {
                    sb.append(" ");
                }

                // Move e before this space to prepare for the next word to the left
                e = i - 1;
            }
            i--; // Move pointer one step left
        }

        return sb.toString(); // Convert StringBuilder buffer to final String
    }
}
