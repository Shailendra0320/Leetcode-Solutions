
//Approach-1 (Turn-by-Turn Simulation)
//T.C: O(1)
//S.C: O(1)

class Solution {
public:
    bool canAliceWin(int n) {
        int move = 10;
        bool aliceTurn = true;

        while (move > 0) {
            if (n < move) {
                return !aliceTurn;
            }

            n -= move;
            move--;
            aliceTurn = !aliceTurn;
        }

        return false;
    }
};


//Approach-2 (Optimized Simulation + Move Parity)
//T.C: O(1)
//S.C: O(1)

class Solution2 {
public:
    bool canAliceWin(int n) {
        int move = 10;

        while (n >= move) {
            n -= move;
            move--;
        }

        return move % 2 == 1;
    }
};
