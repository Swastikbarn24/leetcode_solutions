/*
url : https://leetcode.com/problems/generate-parentheses/
## 1. Thinking Process

- We need to generate all valid combinations of `n` pairs of parentheses.
- At every position, we have two possible choices: `(` or `)`.
- We need conditions to ensure that only valid combinations are generated.
- Since we repeatedly make choices and solve the remaining problem using the same logic, recursion is suitable.
- We use backtracking to explore each choice and undo it before trying another.

## 2. Approach – Backtracking

We maintain three variables:

- `open`: Number of opening brackets used.
- `close`: Number of closing brackets used.
- `n`: Total number of pairs required.

**Rules for making choices:**

1. Add `(` if `open < n`.
2. Add `)` if `close < open`.

**Execution:**

1. Start with an empty string and `open = 0`, `close = 0`.
2. If the string length becomes `2 * n`, add it to the result.
3. If `open < n`, append `(` and recursively explore.
4. Remove the last character to restore the previous state.
5. If `close < open`, append `)` and recursively explore.
6. Remove the last character again to restore the previous state.

These conditions ensure that every generated combination is valid and unique.


## 4. Why Recursion and Backtracking?

**Recursion:** After adding a bracket, the remaining problem is the same — generate valid parentheses using the remaining choices. So we call the same function with updated values.

**Backtracking:** Once one possibility has been explored, we remove the last added bracket to restore the previous state and explore another possibility.

## 5. Complexity Analysis

Let `C(n)` represent the number of valid combinations of `n` pairs of parentheses. It is given by the Catalan number formula:

**Catalan Number:**

C(n) = (1 / (n + 1)) × (2n)! / (n! × n!)

For example:

- n = 1 → C(1) = 1
- n = 2 → C(2) = 2
- n = 3 → C(3) = 5
- n = 4 → C(4) = 14

**Time Complexity: O(n × C(n))**

There are C(n) valid combinations, and each combination contains 2n characters. Therefore, generating and copying all results takes O(n × C(n)) time.

**Auxiliary Space: O(n)**

The maximum recursion depth is 2n, and the StringBuilder also holds at most 2n characters.

**Output Space: O(n × C(n))**

We store C(n) strings, each having 2n characters.

## 6. Key Observations
(     Valid so far
((    Valid so far
(()   Valid so far
())   Invalid
)(    Invalid

What do you notice?

At any point, the number of closing brackets must never exceed the number of opening brackets.

Therefore:
if (close < open)
We are allowed to add ).

Why? Because adding a closing bracket must not make close exceed open.

What about opening brackets?
We have only n pairs.

Therefore, we cannot add more than n opening brackets.
if (open < n)


That's our second condition.
- `open < n` prevents adding more than n opening brackets.
- `close < open` prevents an invalid parenthesis sequence.
- Every valid combination is generated exactly once, so HashSet is unnecessary.

**Pattern:** Recursion + Backtracking + Constraint-based pruning.
*/

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        backtrack(ans, new StringBuilder(), 0, 0, n);

        return ans;
    }

    private void backtrack(List<String> ans, StringBuilder sb,
                           int open, int close, int n) {

        // Base case: all n pairs have been used
        if (sb.length() == 2 * n) {
            ans.add(sb.toString());
            return;
        }

        // Choice 1: Add opening bracket
        if (open < n) {
            sb.append('(');

            backtrack(ans, sb, open + 1, close, n);

            sb.deleteCharAt(sb.length() - 1); // Undo the choice
        }

        // Choice 2: Add closing bracket only if valid
        if (close < open) {
            sb.append(')');

            backtrack(ans, sb, open, close + 1, n);

            sb.deleteCharAt(sb.length() - 1); // Undo the choice
        }
    }
}

