
class Solution:

    # Approach-1 (Brute Force: Try Every Replacement)
    # T.C: O(26 * N * M)
    # S.C: O(N)

    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n = len(s)
        m = len(t)

        if n > m:
            return False

        arr = list(s)

        def is_subsequence():
            i = 0

            for ch in t:
                if i < n and arr[i] == ch:
                    i += 1

            return i == n

        # Check without replacement.
        if is_subsequence():
            return True

        # Try every index and every lowercase character.
        for i in range(n):
            original = arr[i]

            for code in range(ord('a'), ord('z') + 1):
                ch = chr(code)

                if ch == original:
                    continue

                arr[i] = ch

                if is_subsequence():
                    return True

            arr[i] = original

        return False


class Solution2:

    # Approach-2 (Prefix + Suffix Greedy Matching)
    # T.C: O(N + M)
    # S.C: O(N)

    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n = len(s)
        m = len(t)

        if n > m:
            return False

        prefix = [-1] * n
        suffix = [-1] * n

        # Step 1: Earliest matching positions.
        j = 0

        for i in range(n):
            while j < m and s[i] != t[j]:
                j += 1

            if j < m:
                prefix[i] = j
                j += 1

        # Already a subsequence.
        if prefix[n - 1] != -1:
            return True

        # Step 2: Latest matching positions.
        j = m - 1

        for i in range(n - 1, -1, -1):
            while j >= 0 and s[i] != t[j]:
                j -= 1

            if j >= 0:
                suffix[i] = j
                j -= 1

        # Step 3: Try every replacement position.
        for i in range(n):
            left = -1 if i == 0 else prefix[i - 1]
            right = m if i == n - 1 else suffix[i + 1]

            if i > 0 and left == -1:
                continue

            if i < n - 1 and right == -1:
                continue

            if right - left > 1:
                return True

        return False
