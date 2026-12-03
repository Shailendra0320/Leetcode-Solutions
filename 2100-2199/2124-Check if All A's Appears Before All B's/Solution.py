
class Solution:

    # Approach-1 (Single Pass + State Tracking)
    # T.C: O(n)
    # S.C: O(1)
    def checkString(self, s: str) -> bool:
        seen_b = False

        for ch in s:
            if ch == 'b':
                seen_b = True
            elif seen_b:
                return False

        return True


# Approach-2 (Find First 'b' + Check Remaining Characters)
# T.C: O(n)
# S.C: O(1)
class Solution2:
    def checkString(self, s: str) -> bool:
        first_b = s.find('b')

        if first_b == -1:
            return True

        for i in range(first_b, len(s)):
            if s[i] == 'a':
                return False

        return True


# Approach-3 (Last 'a' Index + First 'b' Index)
# T.C: O(n)
# S.C: O(1)
class Solution3:
    def checkString(self, s: str) -> bool:
        last_a = s.rfind('a')
        first_b = s.find('b')

        return last_a == -1 or first_b == -1 or last_a < first_b
