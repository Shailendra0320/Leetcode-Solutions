
class Solution:

    # Approach-1 (Direct Simulation)
    # T.C: O(N * M)
    # S.C: O(1)

    def arrayChange(
        self,
        nums: list[int],
        operations: list[list[int]]
    ) -> list[int]:

        for old_value, new_value in operations:
            for i in range(len(nums)):
                if nums[i] == old_value:
                    nums[i] = new_value
                    break

        return nums


class Solution2:

    # Approach-2 (Hash Map: Value to Index)
    # T.C: O(N + M) average
    # S.C: O(N)

    def arrayChange(
        self,
        nums: list[int],
        operations: list[list[int]]
    ) -> list[int]:

        value_to_index = {
            value: i for i, value in enumerate(nums)
        }

        # Apply operations in order.
        for old_value, new_value in operations:
            index = value_to_index[old_value]

            nums[index] = new_value

            del value_to_index[old_value]
            value_to_index[new_value] = index

        return nums
