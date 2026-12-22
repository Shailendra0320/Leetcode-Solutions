
class Solution:

    # Approach-1: Frequency Counting + Sorting
    # T.C: O(n + 26 log 26) = O(n)
    # S.C: O(26) = O(1)

    def minDeletion(self, s: str, k: int) -> int:
        freq = [0] * 26

        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        frequencies = [f for f in freq if f > 0]

        frequencies.sort()

        remove = len(frequencies) - k

        return sum(frequencies[:remove])


# Approach-2: Greedy Minimum Frequency Selection
# T.C: O(n + 26 * 26) = O(n)
# S.C: O(26) = O(1)

class Solution2:

    def minDeletion(self, s: str, k: int) -> int:
        freq = [0] * 26

        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        distinct = sum(1 for f in freq if f > 0)

        deletions = 0
        remove = distinct - k

        while remove > 0:
            min_freq = float('inf')
            min_index = -1

            for i in range(26):
                if 0 < freq[i] < min_freq:
                    min_freq = freq[i]
                    min_index = i

            deletions += min_freq
            freq[min_index] = 0
            remove -= 1

        return deletions
