
import java.util.*;


// Approach-1: Common Vertex of First Two Edges
//
// Intuition:
// In a star graph, every edge contains the center.
// Therefore, the first two edges must share the center.
//
// Steps:
// 1. Extract both endpoints of the first edge.
// 2. Extract both endpoints of the second edge.
// 3. Check whether the first endpoint of edge 1
//    appears in edge 2.
// 4. If yes, return it.
// 5. Otherwise, return the second endpoint of edge 1.
//
// T.C: O(1)
// S.C: O(1)

class Solution {

    public int findCenter(int[][] edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}


// Approach-2: Degree Counting
//
// Intuition:
// The center of a star graph is connected
// to all other n-1 vertices.
//
// Steps:
// 1. Create a degree array.
// 2. Traverse every edge.
// 3. Increment the degree of both endpoints.
// 4. Find the node whose degree is n-1.
// 5. Return that node.
//
// T.C: O(n)
// S.C: O(n)

class Solution2 {

    public int findCenter(int[][] edges) {

        int n = edges.length + 1;

        int[] degree = new int[n + 1];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            degree[u]++;
            degree[v]++;
        }

        for (int node = 1; node <= n; node++) {

            if (degree[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
}


// Approach-3: Frequency Counting
//
// Intuition:
// The center appears in all n-1 edges.
// Every leaf appears exactly once.
//
// Steps:
// 1. Create a frequency array.
// 2. Count every endpoint occurrence.
// 3. Find the node appearing n-1 times.
// 4. Return that node.
//
// T.C: O(n)
// S.C: O(n)

class Solution3 {

    public int findCenter(int[][] edges) {

        int n = edges.length + 1;

        int[] frequency = new int[n + 1];

        for (int[] edge : edges) {

            for (int node : edge) {
                frequency[node]++;
            }
        }

        for (int node = 1; node <= n; node++) {

            if (frequency[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
}
