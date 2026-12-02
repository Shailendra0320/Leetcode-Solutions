
import java.util.*;

class Solution {

    // Approach-1 (DFS + Connected Components + Sorting)
    // T.C: O(n + m + n log n)
    // S.C: O(n + m)

    private void dfs(
        int node,
        List<List<Integer>> graph,
        boolean[] visited,
        List<Integer> component
    ) {
        visited[node] = true;
        component.add(node);

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, component);
            }
        }
    }

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {
        int n = s.length();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        boolean[] visited = new boolean[n];
        char[] answer = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            List<Integer> indices = new ArrayList<>();

            dfs(i, graph, visited, indices);

            Collections.sort(indices);

            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                answer[indices.get(j)] = chars.get(j);
            }
        }

        return new String(answer);
    }
}


// Approach-2 (Union-Find + Component-wise Sorting)
// T.C: O((n + m) * α(n) + n log n)
// S.C: O(n)

class Solution2 {

    private int[] parent;
    private int[] size;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {
        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            groups
                .computeIfAbsent(root, key -> new ArrayList<>())
                .add(s.charAt(i));
        }

        for (List<Character> chars : groups.values()) {
            chars.sort(Collections.reverseOrder());
        }

        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            List<Character> chars = groups.get(root);

            answer.append(chars.remove(chars.size() - 1));
        }

        return answer.toString();
    }
}
