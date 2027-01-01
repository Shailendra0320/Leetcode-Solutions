/*
 * LeetCode 278. First Bad Version
 *
 * Pattern: Binary Search
 *
 * API:
 * isBadVersion(version) is provided by LeetCode.
 */

// ============================================================
// Approach-1: Standard Binary Search (Lower Bound)
// ============================================================

/*
 * How to recognize this pattern:
 * - Versions are arranged in sorted order.
 * - Every version before the first bad version is good.
 * - Every version from the first bad version onward is bad.
 * - We need the smallest version satisfying isBadVersion(version).
 *
 * Logic:
 * 1. Search in the range [1, n].
 * 2. Calculate mid safely to avoid integer overflow.
 * 3. If mid is bad, the answer can be mid or somewhere before it.
 *    Therefore, move right = mid.
 * 4. If mid is good, the first bad version must be after mid.
 *    Therefore, move left = mid + 1.
 * 5. When left == right, that position is the first bad version.
 *
 * Why it works:
 * Every iteration eliminates half of the possible answers
 * without removing the actual first bad version.
 *
 * T.C : O(log n)
 * S.C : O(1)
 */

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}


// ============================================================
// Approach-2: Boundary-Based Binary Search
// ============================================================

/*
 * How to recognize this pattern:
 * - We have a monotonic sequence of good and bad versions.
 * - We know version 0 can be treated as a conceptual good
 *   boundary because valid versions start from 1.
 * - We need to locate the boundary between good and bad.
 *
 * Logic:
 * 1. Initialize left = 0 as a conceptual good boundary.
 * 2. Initialize right = n as the guaranteed bad boundary.
 * 3. Continue while right - left > 1.
 * 4. Calculate the middle version.
 * 5. If mid is bad, update right = mid.
 * 6. Otherwise, update left = mid.
 * 7. When the boundaries become adjacent, right is the
 *    first bad version.
 *
 * Why it works:
 * left always represents a good boundary and right always
 * represents a bad boundary. The algorithm narrows this
 * interval until the first bad version is found.
 *
 * T.C : O(log n)
 * S.C : O(1)
 */

class Solution2 extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 0;
        int right = n;

        while (right - left > 1) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid;
            }
        }

        return right;
    }
}