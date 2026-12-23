
class Solution:

    # Approach-1: Brute Force
    # T.C: O(n^2)
    # S.C: O(26) = O(1)

    def appealSum(self, s: str) -> int:
        n = len(s)
        answer = 0

        for left in range(n):
            freq = [0] * 26
            distinct = 0

            for right in range(left, n):
                index = ord(s[right]) - ord('a')

                if freq[index] == 0:
                    distinct += 1

                freq[index] += 1
                answer += distinct

        return answer


# Approach-2: Contribution Counting + Last Occurrence
# T.C: O(n)
# S.C: O(26) = O(1)

class Solution2:

    def appealSum(self, s: str) -> int:
        n = len(s)

        last = [-1] * 26
        answer = 0

        for i, ch in enumerate(s):
            index = ord(ch) - ord('a')

            previous = last[index]

            contribution = (i - previous) * (n - i)

            answer += contribution

            last[index] = i

        return answer


# Approach-3: Dynamic Programming
# T.C: O(n)
# S.C: O(26) = O(1)

class Solution3:

    def appealSum(self, s: str) -> int:
        last = [-1] * 26

        ending_appeal = 0
        answer = 0

        for i, ch in enumerate(s):
            index = ord(ch) - ord('a')

            ending_appeal += i - last[index]

            answer += ending_appeal

            last[index] = i

        return answer
