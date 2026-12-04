
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        // Approach-1: Linear Scan
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

// Approach-2: Optimized Half Scan
// T.C: O(n)
// S.C: O(1)

class Solution2 {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

// Approach-3: Two Pointers
// T.C: O(n)
// S.C: O(1)

class Solution3 {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}
