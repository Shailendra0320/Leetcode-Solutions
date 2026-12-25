
import java.util.*;


// Approach-1: BFS State Simulation
// T.C: O(presses * 64 * 4) = O(presses)
// S.C: O(64) = O(1)

class Solution {

    public int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        int k = Math.min(n, 6);
        int initial = (1 << k) - 1;

        int[] buttons = new int[4];

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        Set<Integer> states = new HashSet<>();
        states.add(initial);

        for (int step = 0; step < presses; step++) {

            Set<Integer> nextStates = new HashSet<>();

            for (int state : states) {

                for (int button : buttons) {

                    nextStates.add(state ^ button);
                }
            }

            states = nextStates;
        }

        return states.size();
    }
}


// Approach-2: Bitmask Enumeration
// T.C: O(16 * 4) = O(1)
// S.C: O(16) = O(1)

class Solution2 {

    public int flipLights(int n, int presses) {

        int k = Math.min(n, 6);
        int initial = (1 << k) - 1;

        int[] buttons = new int[4];

        for (int i = 0; i < k; i++) {

            int bulb = i + 1;

            buttons[0] |= (1 << i);

            if (bulb % 2 == 0) {
                buttons[1] |= (1 << i);
            }

            if (bulb % 2 == 1) {
                buttons[2] |= (1 << i);
            }

            if (bulb % 3 == 1) {
                buttons[3] |= (1 << i);
            }
        }

        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses) {
                continue;
            }

            if ((presses - count) % 2 != 0) {
                continue;
            }

            int state = initial;

            for (int button = 0; button < 4; button++) {

                if ((mask & (1 << button)) != 0) {
                    state ^= buttons[button];
                }
            }

            states.add(state);
        }

        return states.size();
    }
}


// Approach-3: Mathematical Case Analysis
// T.C: O(1)
// S.C: O(1)

class Solution3 {

    public int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        if (n == 1) {
            return 2;
        }

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) {
            return 4;
        }

        if (presses == 2) {
            return 7;
        }

        return 8;
    }
}
