/*
url : https://leetcode.com/problems/group-anagrams/description/

### Thinking Process & Approach
- **Core observation:** Anagrams have the exact same character frequencies, so mapping every string to a unique frequency signature puts all anagrams into the same bucket.

- **Why frequency key over sorting:** Sorting each string of length $K$ takes $O(K \log K)$. Counting into a fixed `int[26]` array takes $O(K)$, which is faster when strings are long and the alphabet is small (`'a'` to `'z'`).

- **Why `'#'` delimiter matters:** Without a separator, counts like `[1, 11]` and `[11, 1]` could form the same string and collide. Prefixing every count with `#` keeps each of the 26 counts distinct.

- **Why `computeIfAbsent`:** It checks for `keyString`, allocates a new `ArrayList` only if absent, and returns the list in one map lookup instead of calling both `putIfAbsent` and `get`.

- **Assumptions & edge cases:** Assumes `strs` is non-null and characters are lowercase `'a'`–`'z'`; uppercase or non-ASCII characters would cause an out-of-bounds index on `freq`.

### Complexity
- **Time Complexity:** $O(N \cdot K)$, where $N$ is `strs.length` and $K$ is the maximum length of a string in `strs`. Each string is scanned once to build `freq` ($O(K)$), and 
building the 26-entry key string takes constant time relative to $K$ ($O(26)$).

- **Space Complexity:** $O(N \cdot K)$ to store all input strings inside the map lists and output list, plus $O(N)$ for the keys (each key has 26 counts, bounded by string length/constant alphabet size).
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map a canonical frequency signature to all strings sharing that character count
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // Count occurrences of lowercase letters 'a' through 'z'
            int[] freq = new int[26];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
            }

            // Use '#' before every count so keys stay unambiguous (e.g., 1,11 vs 11,1)
            StringBuilder sb = new StringBuilder(80);
            for (int count : freq) {
                sb.append('#').append(count);
            }

            String keyString = sb.toString();
            //create the key -value if 1st time keyString comes 
            map.putIfAbsent(keyString,new ArrayList<>());
            //add s to list corresponding to existing keyString
            map.get(keyString).add(s);
        }

        // Return all grouped anagram lists together
        return new ArrayList<>(map.values());
    }
}
