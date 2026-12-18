/*
url : https://leetcode.com/problems/decode-string/description/

### Approach: Two Stacks

**Intuition:**

Since brackets can be nested, we need to decode the innermost expressions first. We use stacks to store the previous string and its repetition count whenever we encounter an opening bracket `[`.

**Algorithm:**
1. Use `countStack` to store repetition counts.
2. Use `stringStack` to store the previously constructed strings.
3. Build multi-digit numbers using `num = num * 10 + digit`.
4. On `[`, push the current state and start a new string.
5. On `]`, pop the previous string and count, then append the current string the required number of times.
6. Return the final decoded string.

### Complexity Analysis

Let `n` be the input length and `m` be the decoded output length.

- **Time:** O(n + m) — Traverse the input and construct the decoded string.
- **Space:** O(n + m) — Stacks and decoded output.

**Key Observation:** Save the previous string at `[`, and restore it at `]`. This handles nested expressions naturally using LIFO.

*/
class Solution {
    public String decodeString(String s) {

        ArrayDeque<Integer> countStack = new ArrayDeque<>();
        ArrayDeque<StringBuilder> stringStack = new ArrayDeque<>();

        StringBuilder curr = new StringBuilder();
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                // Build multi-digit repetition count
                num = num * 10 + (ch - '0');
            }
            else if (ch == '[') {
                // Save previous state
                countStack.push(num);
                stringStack.push(curr);

                curr = new StringBuilder();
                num = 0;
            }
            else if (ch == ']') {
                int k = countStack.pop();
                StringBuilder prev = stringStack.pop();

                // Repeat current decoded string k times
                while (k-- > 0) {
                    prev.append(curr);
                }

                curr = prev;
            }
            else {
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}
