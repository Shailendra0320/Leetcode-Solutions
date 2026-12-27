
// Approach-1 (Conditional Simulation)
// T.C : O(1)
// S.C : O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    string trafficSignal(int timer) {

        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
};


// Approach-2 (Switch Statement + Range Checking)
// T.C : O(1)
// S.C : O(1)

class Solution2 {

public:

    string trafficSignal(int timer) {

        switch (timer) {

            case 0:
                return "Green";

            case 30:
                return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
};
