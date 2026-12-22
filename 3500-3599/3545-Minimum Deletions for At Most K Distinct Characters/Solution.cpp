
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Frequency Counting + Sorting
    // T.C: O(n + 26 log 26) = O(n)
    // S.C: O(26) = O(1)

    int minDeletion(string s, int k) {
        vector<int> freq(26, 0);

        for (char ch : s) {
            freq[ch - 'a']++;
        }

        vector<int> frequencies;

        for (int f : freq) {
            if (f > 0) {
                frequencies.push_back(f);
            }
        }

        sort(frequencies.begin(), frequencies.end());

        int deletions = 0;
        int remove = (int)frequencies.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += frequencies[i];
        }

        return deletions;
    }
};


// Approach-2: Greedy Minimum Frequency Selection
// T.C: O(n + 26 * 26) = O(n)
// S.C: O(26) = O(1)

class Solution2 {

public:

    int minDeletion(string s, int k) {
        vector<int> freq(26, 0);

        for (char ch : s) {
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int deletions = 0;
        int remove = distinct - k;

        while (remove > 0) {
            int minFreq = INT_MAX;
            int minIndex = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < minFreq) {
                    minFreq = freq[i];
                    minIndex = i;
                }
            }

            deletions += minFreq;
            freq[minIndex] = 0;
            remove--;
        }

        return deletions;
    }
};
