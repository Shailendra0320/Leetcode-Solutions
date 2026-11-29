
//Approach-1 (Turn-by-Turn Simulation)
//T.C: O(1)
//S.C: O(1)

class Solution {
    public boolean canAliceWin(int n) {
        int move = 10;
        boolean aliceTurn = true;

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
}


//Approach-2 (Optimized Simulation + Move Parity)
//T.C: O(1)
//S.C: O(1)

class Solution2 {
    public boolean canAliceWin(int n) {
        int move = 10;

        while (n >= move) {
            n -= move;
            move--;
        }

        return move % 2 == 1;
    }
}
