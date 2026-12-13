/*
url : https://leetcode.com/problems/minimum-window-substring/

Thinking Process
Goal: Find the shortest part of string s that has all the letters from string t (including duplicates).

Quick stop: If t is longer than s, no answer can exist, so return "" right away.

Counting letters: Use freqT to store how many times each letter appears in t.

Tracking the window: Use freqS with minus numbers (-1, -2) to count how many times each letter is inside our current window.

Why Math.abs is used: Math.abs(freqS[ch]) turns the minus number into a normal count so we can compare it with freqT[ch].

Shrinking the window: When missing becomes 0, we have all needed letters, so we move left forward to make the window as short as possible.

Saving the best answer: Keep ansL and ansR for the shortest valid window found so far.

Approach
Two pointers (left and right): Move right to add new letters to the window, and move left to cut extra letters when missing == 0.

Fast letter lookup: Use two arrays of size 128 (freqT and freqS) so checking any ASCII letter takes O(1) time.

Skip useless letters: Move left past any letter that is not in t (freqT[s.charAt(left)] == 0).

Update shortest window: Whenever right - left < ansR - ansL, save ansL = left and ansR = right.

Time Complexity: O(m + n) where m is the length of s and n is the length of t.

Why it is linear: Both left and right move forward at most m steps total, so no letter is checked more than twice.

Space Complexity: O(1) extra space because freqT and freqS always have a fixed size of 128.
*/

class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();

        // If t is longer than s, we can never find a valid window.
        if (n > m) {
            return "";
        }

        // freqT stores needed letter counts; freqS stores current window counts as negative numbers.
        int[] freqT = new int[128];
        int[] freqS = new int[128];

        for (int i = 0; i < n; i++) {
            freqT[t.charAt(i)]++;
        }

        // missing counts how many letters from t we still need to find.
        int missing = n;
        int left = 0;
        int right = 0;
        int ansL = 0;
        int ansR = Integer.MAX_VALUE;

        while (right < m) {
            char ch = s.charAt(right);

            // Skip letters on the left that are not in t at all.
            while (left < right && freqT[s.charAt(left)] == 0) {
                left++;
            }

            // If we still need this letter to match t, reduce missing by 1.
            if (freqT[ch] > Math.abs(freqS[ch])) {
                missing--;
            }

            // Add ch to our window by decreasing its count in freqS.
            freqS[ch]--;

            // Once we have all letters of t, shrink from the left to find the shortest window.
            while (missing == 0) {
                if (right - left < ansR - ansL) {
                    ansR = right;
                    ansL = left;
                }

                char c = s.charAt(left);

                // Remove the leftmost letter from our window.
                freqS[s.charAt(left)]++;

                // If removing c leaves us with fewer copies than t needs, we are missing a letter again.
                if (freqT[c] > Math.abs(freqS[c])) {
                    missing++;
                }

                left++;
            }

            right++;
        }

        // If ansR never changed, no valid window exists; otherwise return the shortest substring.
        return ansR - ansL == Integer.MAX_VALUE ? "" : s.substring(ansL, ansR + 1);
    }
}
