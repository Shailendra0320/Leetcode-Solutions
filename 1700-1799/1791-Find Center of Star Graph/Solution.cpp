
#include <bits/stdc++.h>
using namespace std;


// Approach-1: Common Vertex of First Two Edges
//
// Intuition:
// Every edge in a star graph contains the center.
// The first two edges share exactly one endpoint.
//
// Steps:
// 1. Extract endpoints of the first two edges.
// 2. Compare the first endpoint of edge 1
//    with both endpoints of edge 2.
// 3. If a match exists, return it.
// 4. Otherwise, return the second endpoint of edge 1.
//
// T.C: O(1)
// S.C: O(1)

class Solution {

public:

    int findCenter(vector<vector<int>>& edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
};


// Approach-2: Degree Counting
//
// Intuition:
// The center has degree n-1,
// while every leaf has degree 1.
//
// Steps:
// 1. Create a degree array.
// 2. Count the degree of both endpoints
//    for every edge.
// 3. Find the node with degree n-1.
// 4. Return the center.
//
// T.C: O(n)
// S.C: O(n)

class Solution2 {

public:

    int findCenter(vector<vector<int>>& edges) {

        int n = edges.size() + 1;

        vector<int> degree(n + 1, 0);

        for (auto& edge : edges) {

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
};


// Approach-3: Frequency Counting
//
// Intuition:
// The center occurs in every edge.
// Therefore, its frequency is n-1.
//
// Steps:
// 1. Create a frequency array.
// 2. Count occurrences of all endpoints.
// 3. Find the node with frequency n-1.
// 4. Return that node.
//
// T.C: O(n)
// S.C: O(n)

class Solution3 {

public:

    int findCenter(vector<vector<int>>& edges) {

        int n = edges.size() + 1;

        vector<int> frequency(n + 1, 0);

        for (const auto& edge : edges) {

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
};
