
#Approach-1 (Turn-by-Turn Simulation)
#T.C: O(1)
#S.C: O(1)

class Solution:
    def canAliceWin(self, n: int) -> bool:
        move = 10
        alice_turn = True

        while move > 0:
            if n < move:
                return not alice_turn

            n -= move
            move -= 1
            alice_turn = not alice_turn

        return False


#Approach-2 (Optimized Simulation + Move Parity)
#T.C: O(1)
#S.C: O(1)

class Solution2:
    def canAliceWin(self, n: int) -> bool:
        move = 10

        while n >= move:
            n -= move
            move -= 1

        return move % 2 == 1
