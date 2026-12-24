
#include <bits/stdc++.h>
using namespace std;


// Approach-1: Mathematical Approach - Perfect Square Counting
// T.C: O(1)
// S.C: O(1)
//
// How to Solve:
// 1. A bulb at position i is toggled once for every divisor of i.
// 2. Divisors form pairs (d, i/d).
// 3. Only perfect squares have an unpaired divisor.
// 4. Therefore, only perfect-square positions remain ON.
// 5. Return floor(sqrt(n)).

class Solution {
public:

    int bulbSwitch(int n) {
        return static_cast<int>(sqrt(n));
    }
};


// Approach-2: Binary Search - Integer Square Root
// T.C: O(log n)
// S.C: O(1)
//
// How to Solve:
// 1. Find the largest integer k satisfying k*k <= n.
// 2. Search in the range [0, n] using binary search.
// 3. If mid <= n/mid, mid is valid; search the right half.
// 4. Otherwise, search the left half.
// 5. Use division instead of multiplication to avoid overflow.

class Solution2 {
public:

    int bulbSwitch(int n) {
        long long low = 0;
        long long high = n;
        long long answer = 0;

        while (low <= high) {
            long long mid = low + (high - low) / 2;

            if (mid == 0 || mid <= n / mid) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return static_cast<int>(answer);
    }
};
