
class Solution:

    # Approach-1 (Direct Character-by-Character Matching)
    # T.C: O(M), where M = len(s)
    # S.C: O(1)

    def isPrefixString(self, s: str, words: List[str]) -> bool:
        j = 0
        m = len(s)

        for word in words:

            for ch in word:

                if j == m or s[j] != ch:
                    return False

                j += 1

            # The complete prefix must end at a word boundary.
            if j == m:
                return True

        return False


# Approach-2 (Incremental String Concatenation)
# T.C: O(M + L), where L is the length of the final appended word
# S.C: O(M + L)

class Solution2:

    def isPrefixString(self, s: str, words: List[str]) -> bool:
        result = ""

        for word in words:

            result += word

            if len(result) == len(s):
                return result == s

            if len(result) > len(s):
                return False

        return False
