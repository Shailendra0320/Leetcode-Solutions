/*
 * LeetCode 1796. Second Largest Digit in a String
 *
 * Pattern: String Traversal + Distinct Elements
 */

#include <bits/stdc++.h>
using namespace std;


// ============================================================
// Approach-1: Single Pass (Track Largest and Second Largest)
// ============================================================

/*
 * How to recognize this pattern:
 * - Find the second largest distinct digit.
 * - The input contains both letters and digits.
 * - We only need two maximum values, not a sorted sequence.
 *
 * Logic:
 * 1. Initialize largest = -1 and secondLargest = -1.
 * 2. Traverse every character in the string.
 * 3. Ignore characters outside the range '0' to '9'.
 * 4. Convert the character into its integer digit.
 * 5. Skip the digit if it is already tracked.
 * 6. If digit > largest:
 *      secondLargest = largest
 *      largest = digit
 * 7. Otherwise, if digit > secondLargest:
 *      secondLargest = digit
 * 8. Return secondLargest.
 *
 * Why it works:
 * We maintain the two largest distinct digits at every step.
 * Every new digit either updates the largest, updates the
 * second largest, or has no effect.
 *
 * T.C : O(n)
 * S.C : O(1)
 */

class Solution {

public:

    int secondHighest(string s) {

        int largest = -1;
        int secondLargest = -1;

        for (char ch : s) {

            // Ignore non-digit characters.
            if (ch < '0' || ch > '9') {
                continue;
            }

            int digit = ch - '0';

            // Skip duplicate tracked digits.
            if (digit == largest || digit == secondLargest) {
                continue;
            }

            // Update the largest digit.
            if (digit > largest) {

                secondLargest = largest;
                largest = digit;
            }

            // Update the second largest digit.
            else if (digit > secondLargest) {

                secondLargest = digit;
            }
        }

        return secondLargest;
    }
};


// ============================================================
// Approach-2: Boolean Array (Digit Presence Tracking)
// ============================================================

/*
 * How to recognize this pattern:
 * - Values belong to a small, fixed range.
 * - Only digits 0 through 9 can occur.
 * - We need the second largest distinct value.
 *
 * Logic:
 * 1. Create a Boolean array of size 10.
 * 2. Traverse the string.
 * 3. Mark seen[digit] = true for every numerical digit.
 * 4. Traverse digits from 9 down to 0.
 * 5. Count the digits that are present.
 * 6. Return the digit when count reaches 2.
 * 7. Otherwise return -1.
 *
 * Why it works:
 * Each digit has exactly one position in the Boolean array.
 * Repeated digits do not create additional entries.
 * Descending traversal gives the required ranking.
 *
 * T.C : O(n + 10) = O(n)
 * S.C : O(10) = O(1)
 */

class Solution2 {

public:

    int secondHighest(string s) {

        bool seen[10] = {false};

        // Record the presence of every digit.
        for (char ch : s) {

            if (ch >= '0' && ch <= '9') {

                int digit = ch - '0';

                seen[digit] = true;
            }
        }

        int count = 0;

        // Find the second largest distinct digit.
        for (int digit = 9; digit >= 0; digit--) {

            if (seen[digit]) {

                count++;

                if (count == 2) {
                    return digit;
                }
            }
        }

        return -1;
    }
};