
# Approach-1 (Conditional Simulation)
# T.C : O(1)
# S.C : O(1)

class Solution:

    def trafficSignal(self, timer: int) -> str:

        if timer == 0:
            return "Green"

        elif timer == 30:
            return "Orange"

        elif 30 < timer <= 90:
            return "Red"

        return "Invalid"


# Approach-2 (Match-Case + Range Checking)
# T.C : O(1)
# S.C : O(1)

class Solution2:

    def trafficSignal(self, timer: int) -> str:

        match timer:

            case 0:
                return "Green"

            case 30:
                return "Orange"

        if 30 < timer <= 90:
            return "Red"

        return "Invalid"
