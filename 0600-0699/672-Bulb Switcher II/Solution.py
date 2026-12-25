
# Approach-1: BFS State Simulation
# T.C: O(presses * 64 * 4) = O(presses)
# S.C: O(64) = O(1)

class Solution:

    def flipLights(self, n: int, presses: int) -> int:

        if presses == 0:
            return 1

        k = min(n, 6)
        initial = (1 << k) - 1

        buttons = [0] * 4

        for i in range(k):

            bulb = i + 1

            buttons[0] |= (1 << i)

            if bulb % 2 == 0:
                buttons[1] |= (1 << i)

            if bulb % 2 == 1:
                buttons[2] |= (1 << i)

            if bulb % 3 == 1:
                buttons[3] |= (1 << i)

        states = {initial}

        for _ in range(presses):

            next_states = set()

            for state in states:

                for button in buttons:

                    next_states.add(state ^ button)

            states = next_states

        return len(states)


# Approach-2: Bitmask Enumeration
# T.C: O(16 * 4) = O(1)
# S.C: O(16) = O(1)

class Solution2:

    def flipLights(self, n: int, presses: int) -> int:

        k = min(n, 6)
        initial = (1 << k) - 1

        buttons = [0] * 4

        for i in range(k):

            bulb = i + 1

            buttons[0] |= (1 << i)

            if bulb % 2 == 0:
                buttons[1] |= (1 << i)

            if bulb % 2 == 1:
                buttons[2] |= (1 << i)

            if bulb % 3 == 1:
                buttons[3] |= (1 << i)

        states = set()

        for mask in range(16):

            count = mask.bit_count()

            if count > presses:
                continue

            if (presses - count) % 2 != 0:
                continue

            state = initial

            for button in range(4):

                if mask & (1 << button):
                    state ^= buttons[button]

            states.add(state)

        return len(states)


# Approach-3: Mathematical Case Analysis
# T.C: O(1)
# S.C: O(1)

class Solution3:

    def flipLights(self, n: int, presses: int) -> int:

        if presses == 0:
            return 1

        if n == 1:
            return 2

        if n == 2:
            return 3 if presses == 1 else 4

        if presses == 1:
            return 4

        if presses == 2:
            return 7

        return 8
