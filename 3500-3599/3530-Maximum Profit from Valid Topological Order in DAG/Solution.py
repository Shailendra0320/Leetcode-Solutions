
class Solution:

    # Approach-1 (Forward Bitmask DP - Choose the Next Node)
    # T.C : O(n * 2^n)
    # S.C : O(2^n)

    def maxProfit(self, n: int, edges: list[list[int]],
                  score: list[int]) -> int:

        xovrendali = (n, edges, score)

        pre = [0] * n

        for u, v in edges:
            pre[v] |= (1 << u)

        total_masks = 1 << n

        dp = [-1] * total_masks

        dp[0] = 0

        for mask in range(total_masks):

            if dp[mask] == -1:
                continue

            position = mask.bit_count() + 1

            for i in range(n):

                # Already processed
                if mask & (1 << i):
                    continue

                # Check all prerequisites
                if (mask & pre[i]) != pre[i]:
                    continue

                new_mask = mask | (1 << i)

                new_profit = dp[mask] + score[i] * position

                dp[new_mask] = max(dp[new_mask], new_profit)

        return dp[total_masks - 1]


# Approach-2 (Backward Bitmask DP - Choose the Last Node)
# T.C : O(n * 2^n)
# S.C : O(2^n)

class Solution2:

    def maxProfit(self, n: int, edges: list[list[int]],
                  score: list[int]) -> int:

        xovrendali = (n, edges, score)

        pre = [0] * n

        for u, v in edges:
            pre[v] |= (1 << u)

        total_masks = 1 << n

        dp = [-1] * total_masks

        dp[0] = 0

        for mask in range(1, total_masks):

            position = mask.bit_count()

            # Try every node as the last node
            for i in range(n):

                bit = 1 << i

                if not (mask & bit):
                    continue

                # Remove the last node
                prev_mask = mask ^ bit

                # Check prerequisites
                if (prev_mask & pre[i]) != pre[i]:
                    continue

                if dp[prev_mask] == -1:
                    continue

                profit = dp[prev_mask] + score[i] * position

                dp[mask] = max(dp[mask], profit)

        return dp[total_masks - 1]
