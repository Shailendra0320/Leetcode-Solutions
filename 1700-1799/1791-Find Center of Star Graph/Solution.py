
from typing import List


# Approach-1: Common Vertex of First Two Edges
#
# Intuition:
# Every edge of a star graph contains the center.
# Hence, the first two edges share the center.
#
# Steps:
# 1. Extract both endpoints of the first edge.
# 2. Extract both endpoints of the second edge.
# 3. Check whether the first endpoint of edge 1
#    occurs in edge 2.
# 4. If yes, return it.
# 5. Otherwise, return the second endpoint of edge 1.
#
# T.C: O(1)
# S.C: O(1)

class Solution:

    def findCenter(self, edges: List[List[int]]) -> int:

        a, b = edges[0]
        c, d = edges[1]

        if a == c or a == d:
            return a

        return b


# Approach-2: Degree Counting
#
# Intuition:
# The center is connected to all other n-1 nodes.
# Therefore, its degree is n-1.
#
# Steps:
# 1. Create a degree array.
# 2. Traverse all edges.
# 3. Increment the degree of both endpoints.
# 4. Find the node whose degree is n-1.
# 5. Return that node.
#
# T.C: O(n)
# S.C: O(n)

class Solution2:

    def findCenter(self, edges: List[List[int]]) -> int:

        n = len(edges) + 1

        degree = [0] * (n + 1)

        for u, v in edges:

            degree[u] += 1
            degree[v] += 1

        for node in range(1, n + 1):

            if degree[node] == n - 1:
                return node

        return -1


# Approach-3: Frequency Counting
#
# Intuition:
# The center appears in all n-1 edges.
# Every leaf appears exactly once.
#
# Steps:
# 1. Create a frequency array.
# 2. Count every endpoint occurrence.
# 3. Find the node with frequency n-1.
# 4. Return that node.
#
# T.C: O(n)
# S.C: O(n)

class Solution3:

    def findCenter(self, edges: List[List[int]]) -> int:

        n = len(edges) + 1

        frequency = [0] * (n + 1)

        for edge in edges:

            for node in edge:
                frequency[node] += 1

        for node in range(1, n + 1):

            if frequency[node] == n - 1:
                return node

        return -1
