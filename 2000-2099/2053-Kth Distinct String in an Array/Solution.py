
class Solution:

    # Approach-1 (Frequency Hash Map + Two Pass)
    # T.C : O(n) average hash operations
    # S.C : O(n)

    def kthDistinct(self, arr: list[str], k: int) -> str:

        frequency = {}

        # Step 1: Count frequency of every string
        for string in arr:
            frequency[string] = frequency.get(string, 0) + 1

        # Step 2: Traverse in original order
        for string in arr:

            # Check whether the string appears exactly once
            if frequency[string] == 1:

                k -= 1

                if k == 0:
                    return string

        return ""


# Approach-2 (Two Hash Sets + Classification)
# T.C : O(n) average hash operations
# S.C : O(n)

class Solution2:

    def kthDistinct(self, arr: list[str], k: int) -> str:

        once = set()
        duplicate = set()

        # Step 1: Classify strings
        for string in arr:

            # Already repeated
            if string in duplicate:
                continue

            # Second occurrence
            if string in once:

                once.remove(string)
                duplicate.add(string)

            else:

                # First occurrence
                once.add(string)

        # Step 2: Find k-th distinct string
        for string in arr:

            if string in once:

                k -= 1

                if k == 0:
                    return string

        return ""
