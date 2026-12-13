/*
url : https://leetcode.com/problems/longest-repeating-character-replacement/

Thinking Process

Goal identification: You want the longest substring with identical letters after at most k changes.

Key observation: In any window, keeping the most frequent letter saves work.

Replacement formula: Characters to change equal (window length) - maxFreq.

Validity rule: A window is valid only when replacements needed is <= k.

Sliding window choice: Expanding right and shrinking left avoids checking every substring.

Important nuance: Keeping maxFreq without decrementing it on shrink still works for finding a larger best.

Approach

Initialize pointers: Set left to 0, best to 0, and maxFreq to 0.

Expand window: Move right from 0 to len - 1 and increment freq[idx].

Update peak count: Set maxFreq to freq[idx] whenever freq[idx] is larger.

Check limit: Compute (right - left + 1) - maxFreq.

While this value is greater than k, decrement freq at left and increment left.

Save answer: Update best with the current window size right - left + 1.
*/

class Solution {
    public int characterReplacement(String s, int k) {
        // Track counts of uppercase letters 'A' to 'Z'.
        int[] freq = new int[26];

        // Define the sliding window boundaries and best length.
        int left = 0, best = 0;

        // Track the highest count of one letter in the window.
        int maxFreq = 0;

        // Store the input string length once.
        int len = s.length();

        // Expand the right edge of the window one character at a time.
        for (int right = 0; right < len; right++) {
            // Convert character 'A'-'Z' into index 0-25.
            int idx = s.charAt(right) - 'A';

            // Increase frequency for the current right character.
            freq[idx]++;

            // Update the highest count seen inside the window.
            if (freq[idx] > maxFreq) {
                maxFreq = freq[idx];
            }

            // Shrink from the left if replacements needed exceed k.
            while ((right - left + 1) - maxFreq > k) {
                // Remove the left character from the window count.
                freq[s.charAt(left) - 'A']--;

                // Move the left pointer forward.
                left++;
            }

            // Record the largest valid window size found so far.
            best = Math.max(best, right - left + 1);
        }

        // Return the maximum length of a valid substring.
        return best;
    }
}
