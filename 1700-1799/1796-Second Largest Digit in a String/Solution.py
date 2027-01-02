"""
LeetCode 1796. Second Largest Digit in a String

Pattern: String Traversal + Distinct Elements
"""


# ============================================================
# Approach-1: Single Pass (Track Largest and Second Largest)
# ============================================================

"""
How to recognize this pattern:
- Find the second largest distinct digit.
- Ignore alphabetic characters.
- Avoid sorting when only the top two values are required.

Logic:
1. Initialize largest and second_largest to -1.
2. Traverse every character in the string.
3. Ignore characters that are not digits.
4. Convert the character into an integer.
5. Skip the digit if it is already tracked.
6. If digit > largest:
       second_largest = largest
       largest = digit
7. Otherwise, if digit > second_largest:
       second_largest = digit
8. Return second_largest.

Why it works:
The two variables always store the two largest
distinct digits encountered so far.

T.C : O(n)
S.C : O(1)
"""


class Solution:

    def secondHighest(self, s: str) -> int:

        largest = -1
        second_largest = -1

        for ch in s:

            # Ignore non-digit characters.
            if not ch.isdigit():
                continue

            digit = int(ch)

            # Ignore duplicates.
            if digit == largest or digit == second_largest:
                continue

            # Update the largest digit.
            if digit > largest:

                second_largest = largest
                largest = digit

            # Update the second largest digit.
            elif digit > second_largest:

                second_largest = digit

        return second_largest


# ============================================================
# Approach-2: Boolean Array (Digit Presence Tracking)
# ============================================================

"""
How to recognize this pattern:
- The possible values belong to a small fixed domain.
- Decimal digits have only ten possible values.
- We need to find the second largest distinct value.

Logic:
1. Create a Boolean array of size 10.
2. Traverse the string.
3. Mark the corresponding index True for every digit.
4. Traverse the array from 9 down to 0.
5. Count the present digits.
6. Return the digit when count becomes 2.
7. If fewer than two digits exist, return -1.

Why it works:
The Boolean array automatically removes duplicates.
Descending traversal guarantees that the second
present digit is the second largest distinct digit.

T.C : O(n + 10) = O(n)
S.C : O(10) = O(1)
"""


class Solution2:

    def secondHighest(self, s: str) -> int:

        seen = [False] * 10

        # Record the presence of each digit.
        for ch in s:

            if ch.isdigit():

                digit = int(ch)

                seen[digit] = True

        count = 0

        # Traverse digits in descending order.
        for digit in range(9, -1, -1):

            if seen[digit]:

                count += 1

                if count == 2:
                    return digit

        return -1