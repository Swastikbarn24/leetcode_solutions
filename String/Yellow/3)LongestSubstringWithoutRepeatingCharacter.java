/*
url : https://leetcode.com/problems/longest-substring-without-repeating-characters/

### Approach
* Maintain a sliding window `[left, i]` over `s` containing only distinct characters.
* Use a `256`-element `int` array (`idxAr`) to store `lastSeenIndex + 1` for each character, allowing `0` to represent an unseen character without calling `Arrays.fill`.
* As `i` moves right, compute `prevIdx = idxAr[idx] - 1`. If `prevIdx >= left`, a duplicate exists inside the current window, so update `ans` with `i - left` and jump `left` to `prevIdx + 1`.
* Update `idxAr[idx] = i + 1` on every step, and take one final `Math.max(ans, i - left)` after the loop for the trailing window.

### Thinking Process & Notes
* Using a primitive `int[256]` avoids `HashMap` autoboxing (`char` to `Character` and `Integer` to `int`) and repeated hash lookups, while fixing the `128` limit so extended ASCII characters (`128..255`) do not throw `ArrayIndexOutOfBoundsException` (characters with code at least `256` still need a larger array such as `65536` or a `Map`).
* Storing `i + 1` eliminates a separate `O(256)` initialization loop and keeps `prevIdx >= left` straightforward.
* Updating `ans` before moving `left` captures the exact length `i - left` of the valid window right before the duplicate conflict, and the post-loop check handles windows that reach the end without triggering a duplicate jump.

### Complexity
* **Time Complexity:** `O(n)`, where `n` is `s.length()`. `i` advances from `0` to `len` once, and `left` only moves forward (`prevIdx + 1 >= left`), never backward.
* **Space Complexity:** `O(1)` auxiliary space because `idxAr` uses a fixed `256` integers regardless of input length `n`.
*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        // Strings of length 0 or 1 already have all unique characters.
        if (len < 2) {
            return len;
        }

        int left = 0; // Left boundary of the current unique-character window.
        int i = 0; // Right pointer scanning forward through the string.
        // Stores (lastSeenIndex + 1) so 0 cleanly means "not seen yet" without an extra fill pass.
        int[] idxAr = new int[256];
        int ans = Integer.MIN_VALUE; // Updated at least once since len >= 2 guarantees loop execution.

        while (i < len) {
            int idx = s.charAt(i);
            int prevIdx = idxAr[idx] - 1; // -1 if unseen, otherwise the last index where s.charAt(i) appeared.

            // If the previous occurrence lies inside the active window [left, i - 1],
            // record the valid substring length ending at i - 1 and advance left past prevIdx.
            if (prevIdx >= left) {
                ans = Math.max(ans, i - left);
                left = prevIdx + 1;
            }

            idxAr[idx] = i + 1; // Record 1-based position of current character.
            i++;
        }

        // Account for the final window [left, len - 1] when the loop ends.
        ans = Math.max(ans, i - left);
        return ans;
    }
}
