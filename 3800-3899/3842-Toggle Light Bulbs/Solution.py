
from typing import List

# Approach-1: Boolean Array Simulation (XOR)
# T.C: O(n + 100) = O(n)
# S.C: O(100) = O(1)

class Solution:

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        state = [0] * 101

        for bulb in bulbs:
            state[bulb] ^= 1

        ans = []

        for i in range(1, 101):

            if state[i] == 1:
                ans.append(i)

        return ans

# Approach-2: HashSet Toggle
# T.C: Expected O(n + k log k)
# S.C: O(k)

class Solution2:

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        on = set()

        for bulb in bulbs:

            if bulb in on:
                on.remove(bulb)
            else:
                on.add(bulb)

        return sorted(on)

# Approach-3: Sorting + Frequency Counting
# T.C: O(n log n)
# S.C: O(n)

class Solution3:

    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:

        arr = sorted(bulbs)

        ans = []

        n = len(arr)
        i = 0

        while i < n:

            j = i

            while j < n and arr[j] == arr[i]:
                j += 1

            frequency = j - i

            if frequency % 2 == 1:
                ans.append(arr[i])

            i = j

        return ans