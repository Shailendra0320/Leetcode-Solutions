
#include <bits/stdc++.h>
using namespace std;

// Approach-1: Boolean Array Simulation (XOR)
// T.C: O(n + 100) = O(n)
// S.C: O(100) = O(1)

class Solution {

public:

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        vector<int> state(101, 0);

        for (int bulb : bulbs) {
            state[bulb] ^= 1;
        }

        vector<int> ans;

        for (int i = 1; i <= 100; i++) {

            if (state[i] == 1) {
                ans.push_back(i);
            }
        }

        return ans;
    }
};

// Approach-2: HashSet Toggle
// T.C: Expected O(n + k log k)
// S.C: O(k)

class Solution2 {

public:

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        unordered_set<int> on;

        for (int bulb : bulbs) {

            if (on.count(bulb)) {
                on.erase(bulb);
            } else {
                on.insert(bulb);
            }
        }

        vector<int> ans(on.begin(), on.end());

        sort(ans.begin(), ans.end());

        return ans;
    }
};

// Approach-3: Sorting + Frequency Counting
// T.C: O(n log n)
// S.C: O(n)

class Solution3 {

public:

    vector<int> toggleLightBulbs(vector<int>& bulbs) {

        vector<int> arr = bulbs;

        sort(arr.begin(), arr.end());

        vector<int> ans;

        int n = arr.size();
        int i = 0;

        while (i < n) {

            int j = i;

            while (j < n && arr[j] == arr[i]) {
                j++;
            }

            int frequency = j - i;

            if (frequency % 2 == 1) {
                ans.push_back(arr[i]);
            }

            i = j;
        }

        return ans;
    }
};