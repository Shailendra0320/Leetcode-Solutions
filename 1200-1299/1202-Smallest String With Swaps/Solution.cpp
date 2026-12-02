
#include <bits/stdc++.h>
using namespace std;

class Solution {

    // Approach-1 (DFS + Connected Components + Sorting)
    // T.C: O(n + m + n log n)
    // S.C: O(n + m)

private:
    void dfs(
        int node,
        vector<vector<int>>& graph,
        vector<bool>& visited,
        vector<int>& component
    ) {
        visited[node] = true;
        component.push_back(node);

        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }

public:
    string smallestStringWithSwaps(
        string s,
        vector<vector<int>>& pairs
    ) {
        int n = s.size();

        vector<vector<int>> graph(n);

        for (auto& p : pairs) {
            int a = p[0];
            int b = p[1];

            graph[a].push_back(b);
            graph[b].push_back(a);
        }

        vector<bool> visited(n, false);
        string answer = s;

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            vector<int> indices;

            dfs(i, graph, visited, indices);

            sort(indices.begin(), indices.end());

            vector<char> chars;

            for (int index : indices) {
                chars.push_back(s[index]);
            }

            sort(chars.begin(), chars.end());

            for (int j = 0; j < indices.size(); j++) {
                answer[indices[j]] = chars[j];
            }
        }

        return answer;
    }
};


// Approach-2 (Union-Find + Component-wise Sorting)
// T.C: O((n + m) * α(n) + n log n)
// S.C: O(n)

class Solution2 {
private:
    vector<int> parent;
    vector<int> sz;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void unite(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (sz[rootA] < sz[rootB]) {
            swap(rootA, rootB);
        }

        parent[rootB] = rootA;
        sz[rootA] += sz[rootB];
    }

public:
    string smallestStringWithSwaps(
        string s,
        vector<vector<int>>& pairs
    ) {
        int n = s.size();

        parent.resize(n);
        sz.assign(n, 1);

        iota(parent.begin(), parent.end(), 0);

        for (auto& p : pairs) {
            unite(p[0], p[1]);
        }

        unordered_map<int, vector<char>> groups;

        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups[root].push_back(s[i]);
        }

        for (auto& entry : groups) {
            auto& chars = entry.second;
            sort(chars.rbegin(), chars.rend());
        }

        string answer;
        answer.reserve(n);

        for (int i = 0; i < n; i++) {
            int root = find(i);

            vector<char>& chars = groups[root];

            answer.push_back(chars.back());
            chars.pop_back();
        }

        return answer;
    }
};
