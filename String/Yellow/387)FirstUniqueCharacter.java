/*
url : https://leetcode.com/problems/first-unique-character-in-a-string/

Code Review & Edge Cases
State machine (-1, >= 0, -2):

-1: character not seen yet -> store its index i.
>= 0: seen once so far -> on a second visit, overwrite with -2 (marked duplicate).
-2: already seen at least twice -> your else branch sets it to -2 again. That is harmless here because -2 is a fixed state, though else if (idxAr[idx] >= 0) makes state transitions slightly clearer.

Empty string ("") & all-repeating strings: len == 0 skips the string loop, ans stays Integer.MAX_VALUE, and the ternary returns -1. Correct.

Uppercase / non-lowercase characters: s.charAt(i) - 97 still assumes lowercase 'a'–'z' (97–122). Characters outside that range will throw ArrayIndexOutOfBoundsException or corrupt unrelated slots.

Approach (GitHub Notes)
First-index tracking array (idxAr of size 26): Initialize all 26 slots to -1 using Arrays.fill(idxAr, -1).

Single pass over s: For each index i, map 'a'–'z' to 0–25. If unseen (-1), record i; if seen once (>= 0), mark as duplicate (-2).

Minimum valid index lookup: Scan the 26 slots in idxAr to find the smallest non-negative index (>= 0). Return -1 if no unique character exists.

Complexity
Time Complexity: O(n + 26) = O(n), where n is s.length(). Filling 26 elements and scanning 26 elements are constant-time operations (O(1)), while the string scan takes O(n).

Space Complexity: O(1) auxiliary space because idxAr always has length 26.
*/

import java.util.Arrays;

class Solution {
    public int firstUniqChar(String s) {
        int len = s.length();

        // Tracks status for 'a' (0) through 'z' (25):
        // -1 = unseen, >= 0 = first index of a unique char, -2 = seen more than once
        int[] idxAr = new int[26];
        Arrays.fill(idxAr, -1);

        // Scan s once to record first occurrences and mark duplicates
        for (int i = 0; i < len; i++) {
            int idx = s.charAt(i) - 97;
            if (idxAr[idx] == -1) {
                idxAr[idx] = i;
            } else if (idxAr[idx] >= 0) {
                idxAr[idx] = -2;
            }
        }

        // Find the smallest index among characters that appeared only once
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (idxAr[i] >= 0) {
                ans = Math.min(ans, idxAr[i]);
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
