"""
LeetCode 278. First Bad Version

Pattern: Binary Search

API:
isBadVersion(version) is provided by LeetCode.
"""


# ============================================================
# Approach-1: Standard Binary Search (Lower Bound)
# ============================================================

"""
How to recognize this pattern:
- Versions are arranged in sorted order.
- Good versions come before bad versions.
- We need the first version for which isBadVersion() is True.

Logic:
1. Initialize the search range from 1 to n.
2. Calculate the middle version.
3. If mid is bad, the answer can be mid or earlier.
   Move right = mid.
4. If mid is good, the answer must be after mid.
   Move left = mid + 1.
5. When left == right, return left.

Why it works:
The search range always contains the first bad version.
Every iteration eliminates approximately half of the range.

T.C : O(log n)
S.C : O(1)
"""


class Solution:

    def firstBadVersion(self, n: int) -> int:

        left = 1
        right = n

        while left < right:

            mid = left + (right - left) // 2

            if isBadVersion(mid):
                right = mid

            else:
                left = mid + 1

        return left


# ============================================================
# Approach-2: Boundary-Based Binary Search
# ============================================================

"""
How to recognize this pattern:
- The versions follow a monotonic good-to-bad pattern.
- We can maintain a known good boundary and a known bad boundary.
- We need to find the first bad version between these boundaries.

Logic:
1. Set left = 0 as a conceptual good boundary.
2. Set right = n as the guaranteed bad boundary.
3. Continue while the boundaries are not adjacent.
4. Calculate mid.
5. If mid is bad, move right = mid.
6. Otherwise, move left = mid.
7. Return right when the boundaries become adjacent.

Why it works:
Throughout the algorithm:
- left represents a good boundary.
- right represents a bad boundary.

When right - left == 1, right is the first bad version.

T.C : O(log n)
S.C : O(1)
"""


class Solution2:

    def firstBadVersion(self, n: int) -> int:

        left = 0
        right = n

        while right - left > 1:

            mid = left + (right - left) // 2

            if isBadVersion(mid):
                right = mid

            else:
                left = mid

        return right