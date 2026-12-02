
from collections import defaultdict


class Solution:

    # Approach-1 (DFS + Connected Components + Sorting)
    # T.C: O(n + m + n log n)
    # S.C: O(n + m)

    def smallestStringWithSwaps(self, s, pairs):
        n = len(s)

        graph = [[] for _ in range(n)]

        for a, b in pairs:
            graph[a].append(b)
            graph[b].append(a)

        visited = [False] * n
        answer = list(s)

        for i in range(n):
            if visited[i]:
                continue

            component = []
            stack = [i]
            visited[i] = True

            while stack:
                node = stack.pop()
                component.append(node)

                for neighbor in graph[node]:
                    if not visited[neighbor]:
                        visited[neighbor] = True
                        stack.append(neighbor)

            component.sort()

            chars = sorted(s[index] for index in component)

            for index, char in zip(component, chars):
                answer[index] = char

        return "".join(answer)


class Solution2:

    # Approach-2 (Union-Find + Component-wise Sorting)
    # T.C: O((n + m) * α(n) + n log n)
    # S.C: O(n)

    def smallestStringWithSwaps(self, s, pairs):
        n = len(s)

        parent = list(range(n))
        size = [1] * n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])

            return parent[x]

        def union(a, b):
            rootA = find(a)
            rootB = find(b)

            if rootA == rootB:
                return

            if size[rootA] < size[rootB]:
                rootA, rootB = rootB, rootA

            parent[rootB] = rootA
            size[rootA] += size[rootB]

        # Merge all connected indices.
        for a, b in pairs:
            union(a, b)

        # Group characters by component root.
        groups = defaultdict(list)

        for i, char in enumerate(s):
            root = find(i)
            groups[root].append(char)

        # Sort each group in descending order.
        for chars in groups.values():
            chars.sort(reverse=True)

        # Reconstruct the smallest string.
        answer = []

        for i in range(n):
            root = find(i)
            answer.append(groups[root].pop())

        return "".join(answer)
