/*
url : https://leetcode.com/problems/longest-consecutive-sequence/

Approach
- Store all elements of `nums` in a `HashSet` for average O(1) lookups and automatic duplicate removal.
- Iterate through `nums` and check if `num + 1` exists in the set; if it does, `num` is not the top end of a consecutive sequence, so skip it (`continue`).
- When `num + 1` is absent, treat `num` as the end of a consecutive sequence and walk backward (`num - 1`) while consecutive smaller elements exist in the set, counting the streak length.
- Track and return the maximum sequence length found (`0` if `nums` is empty).

### Complexity
- **Time Complexity:** O(n) on average, since building the `HashSet` takes O(n) and each element is visited at most once during the backward `while` traversal.
- **Space Complexity:** O(n) in the worst case to store up to n elements in the `HashSet`.
*/
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        // Store unique elements for O(1) average existence checks
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int c;
        int ans = 0; // Tracks the maximum consecutive sequence length (0 for empty input)

        for (int num : nums) {
            c = 1; // Current consecutive sequence starts with `num` itself

            // Skip if `num + 1` exists so we only start walking from the top of a sequence
            if (set.contains(num + 1)) {
                continue;
            }

            // Walk backward while consecutive smaller numbers exist in the set
            while (set.contains(num - 1)) {
                c++;
                num = num - 1;
            }

            // Update the best length found so far
            ans = Math.max(ans, c);
        }

        return ans;
    }
}
