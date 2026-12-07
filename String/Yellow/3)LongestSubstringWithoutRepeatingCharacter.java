/*
url : https://leetcode.com/problems/longest-substring-without-repeating-characters/

Approach & Thinking Process:
- Core Idea: Maintain a sliding window [left, right] that always contains unique characters, while using a HashMap (lastIndex) to store the most recent index of each seen character.

- Shrinking / Jumping the Window: As right advances, check if ch already exists in lastIndex at or after left (lastIndex.get(ch) >= left). If so, ch is a duplicate inside the active window, so jump left to lastIndex.get(ch) + 1 to exclude the previous occurrence. Ignoring indices less 
than left prevents left from moving backward on stale duplicates.

- Updating State & Answer: Store right as the latest index for ch in lastIndex, then update ans with the current window length (right - left + 1).

Complexity:
- Time Complexity: O(n), where n is s.length(). The loop visits each character once, and HashMap operations take O(1) average time.
- Space Complexity: O(min(n, Σ)), where Σ is the character set size, to store character-to-index entries in lastIndex.
*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, len = s.length(); // left: start of current unique window; len: length of input string
        int ans = 0; // Tracks maximum length of a substring with unique characters
        Map<Character, Integer> lastIndex = new HashMap<>(); // Maps each seen character to its most recent index

        for (int right = 0; right < len; right++) { // Expand window right boundary one character at a time
            char ch = s.charAt(right);

            // Advance left past prior occurrence only if it lies inside the active window [left, right - 1]
            if (lastIndex.containsKey(ch) && lastIndex.get(ch) >= left) {
                left = lastIndex.get(ch) + 1;
            }

            lastIndex.put(ch, right); // Update latest index of ch (covers both new and previously seen chars)
            ans = Math.max(ans, right - left + 1); // Update max length using current valid window [left, right]
        }

        return ans;
    }
}
