
# Approach-1 (Brute Force Simulation)
# T.C: O(n^2) worst case
# S.C: O(n)

class Solution:
    def isConsecutive(self, a: str, b: str) -> bool:
        diff = abs(ord(a) - ord(b))
        return diff == 1 or diff == 25

    def resultingString(self, s: str) -> str:
        chars = list(s)

        while True:
            removed = False

            for i in range(len(chars) - 1):
                if self.isConsecutive(chars[i], chars[i + 1]):
                    del chars[i:i + 2]
                    removed = True
                    break

            if not removed:
                return "".join(chars)


# Approach-2 (Stack Using List)
# T.C: O(n)
# S.C: O(n)

class Solution2:
    def isConsecutive(self, a: str, b: str) -> bool:
        diff = abs(ord(a) - ord(b))
        return diff == 1 or diff == 25

    def resultingString(self, s: str) -> str:
        stack = []

        for current in s:
            if stack and self.isConsecutive(stack[-1], current):
                stack.pop()
            else:
                stack.append(current)

        return "".join(stack)


# Approach-3 (Compact Stack Simulation)
# T.C: O(n)
# S.C: O(n)

class Solution3:
    def resultingString(self, s: str) -> str:
        stack = []

        for current in s:
            if stack:
                diff = abs(ord(stack[-1]) - ord(current))

                if diff == 1 or diff == 25:
                    stack.pop()
                    continue

            stack.append(current)

        return "".join(stack)
