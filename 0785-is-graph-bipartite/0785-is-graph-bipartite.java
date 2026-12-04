class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1); // Properly initialize all nodes as uncolored

        // Loop through all nodes to handle disconnected components
        for (int start = 0; start < n; start++) {
            if (color[start] != -1) {
                continue; // Already visited this component
            }

            color[start] = 0;
            Queue<Integer> q = new LinkedList<>();
            q.add(start);

            while (!q.isEmpty()) {
                int node = q.poll();

                for (int neighbor : graph[node]) {
                    if (color[neighbor] == -1) {
                        // Assign the opposite color (1 - 0 = 1, 1 - 1 = 0)
                        color[neighbor] = 1 - color[node];
                        q.add(neighbor);
                    } else if (color[neighbor] == color[node]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
