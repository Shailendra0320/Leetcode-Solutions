/*
 * LeetCode 278. First Bad Version
 *
 * Pattern: Binary Search
 *
 * API:
 * isBadVersion(version) is provided by LeetCode.
 */

#include <bits/stdc++.h>
using namespace std;


// ============================================================
// Approach-1: Standard Binary Search (Lower Bound)
// ============================================================

/*
 * How to recognize this pattern:
 * - Versions are sorted by their status.
 * - Good versions appear before bad versions.
 * - We need the first position where the condition becomes true.
 *
 * Logic:
 * 1. Search between version 1 and version n.
 * 2. Calculate mid using left + (right - left) / 2.
 * 3. If mid is bad, the answer lies at mid or before it.
 *    Set right = mid.
 * 4. If mid is good, the answer must be after it.
 *    Set left = mid + 1.
 * 5. When left == right, return that position.
 *
 * Why it works:
 * The search interval always contains the first bad version.
 * Each iteration reduces the interval by approximately half.
 *
 * T.C : O(log n)
 * S.C : O(1)
 */

class Solution : public VersionControl {

public:

    int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }
};


// ============================================================
// Approach-2: Boundary-Based Binary Search
// ============================================================

/*
 * How to recognize this pattern:
 * - The input has a monotonic good-to-bad transition.
 * - We can maintain one known good boundary and one known bad
 *   boundary.
 * - The first bad version is immediately after the final
 *   good boundary.
 *
 * Logic:
 * 1. Set left = 0 as a conceptual good boundary.
 * 2. Set right = n as the guaranteed bad boundary.
 * 3. While the boundaries are not adjacent:
 *    a. Calculate mid.
 *    b. If mid is bad, move right to mid.
 *    c. Otherwise, move left to mid.
 * 4. Return right.
 *
 * Why it works:
 * The invariant is maintained throughout the search:
 * left is good and right is bad.
 * When they become adjacent, right is the first bad version.
 *
 * T.C : O(log n)
 * S.C : O(1)
 */

class Solution2 : public VersionControl {

public:

    int firstBadVersion(int n) {

        int left = 0;
        int right = n;

        while (right - left > 1) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            }
            else {
                left = mid;
            }
        }

        return right;
    }
};