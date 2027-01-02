/*
 * LeetCode 1796. Second Largest Digit in a String
 *
 * Pattern: String Traversal + Top Two Distinct Elements
 */


// ============================================================
// Approach-1: Single Pass (Track Largest and Second Largest)
// ============================================================

/*
 * How to recognize this pattern:
 * - We need the second largest DISTINCT digit.
 * - The input is a string containing letters and digits.
 * - Sorting is unnecessary because we only need two maximum values.
 *
 * Logic:
 * 1. Maintain two variables:
 *      largest = -1
 *      secondLargest = -1
 *
 * 2. Traverse every character in the string.
 *
 * 3. Ignore characters that are not numerical digits.
 *
 * 4. Convert the character into an integer.
 *
 * 5. If the digit equals largest or secondLargest,
 *    skip it to avoid duplicates.
 *
 * 6. If digit > largest:
 *      secondLargest = largest
 *      largest = digit
 *
 * 7. Otherwise, if digit > secondLargest:
 *      secondLargest = digit
 *
 * 8. Return secondLargest.
 *
 * Why it works:
 * We always maintain the two largest distinct digits
 * encountered so far.
 *
 * When a new largest digit appears, the previous largest
 * automatically becomes the second largest.
 *
 * T.C : O(n)
 * S.C : O(1)
 */

class Solution {

    public int secondHighest(String s) {

        int largest = -1;
        int secondLargest = -1;

        for (char ch : s.toCharArray()) {

            // Ignore non-digit characters.
            if (!Character.isDigit(ch)) {
                continue;
            }

            int digit = ch - '0';

            // Ignore duplicate tracked digits.
            if (digit == largest || digit == secondLargest) {
                continue;
            }

            // Found a new largest digit.
            if (digit > largest) {

                secondLargest = largest;
                largest = digit;
            }

            // Found a new second largest digit.
            else if (digit > secondLargest) {

                secondLargest = digit;
            }
        }

        return secondLargest;
    }
}


// ============================================================
// Approach-2: Boolean Array (Digit Presence Tracking)
// ============================================================

/*
 * How to recognize this pattern:
 * - The possible values belong to a small fixed range.
 * - Here, only ten digits (0 to 9) are possible.
 * - We need distinct values in descending order.
 *
 * Logic:
 * 1. Create a Boolean array of size 10.
 * 2. Traverse the string.
 * 3. For every numerical character:
 *      Mark seen[digit] = true.
 *
 * 4. Traverse the array from digit 9 down to digit 0.
 *
 * 5. Maintain a count of distinct present digits.
 *
 * 6. When count becomes 2, return the current digit.
 *
 * 7. If the complete scan finishes without finding
 *    two distinct digits, return -1.
 *
 * Why it works:
 * The Boolean array stores whether a digit exists,
 * automatically eliminating duplicates.
 *
 * Scanning from 9 to 0 visits present digits in
 * descending order. The second present digit is
 * therefore the required answer.
 *
 * T.C : O(n + 10) = O(n)
 * S.C : O(10) = O(1)
 */

class Solution2 {

    public int secondHighest(String s) {

        boolean[] seen = new boolean[10];

        // Record the presence of every digit.
        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {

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
}