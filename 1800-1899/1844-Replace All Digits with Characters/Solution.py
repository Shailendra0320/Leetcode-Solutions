
class Solution2:

    # Approach-2 (Build Result Using List)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        result = []

        for ch in s:
            if ch.isdigit():
                shift = int(ch)

                previous = result[-1]

                result.append(chr(ord(previous) + shift))
            else:
                result.append(ch)

        return ''.join(result)

class Solution:

    # Approach-1 (Direct Character List Modification)
    # T.C: O(n)
    # S.C: O(n)

    def replaceDigits(self, s: str) -> str:
        chars = list(s)

        for i in range(1, len(chars), 2):
            shift = int(chars[i])

            chars[i] = chr(ord(chars[i - 1]) + shift)

        return ''.join(chars)
