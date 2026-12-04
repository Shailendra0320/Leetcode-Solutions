
class Solution:
    # Approach-1: Linear Scan
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)

        for i in range(n):
            if s[i] == s[n - i - 1]:
                return i

        return -1


class Solution2:
    # Approach-2: Optimized Half Scan
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        n = len(s)

        for i in range((n + 1) // 2):
            if s[i] == s[n - i - 1]:
                return i

        return -1


class Solution3:
    # Approach-3: Two Pointers
    # T.C: O(n)
    # S.C: O(1)

    def firstMatchingIndex(self, s: str) -> int:
        left = 0
        right = len(s) - 1

        while left <= right:
            if s[left] == s[right]:
                return left

            left += 1
            right -= 1

        return -1
