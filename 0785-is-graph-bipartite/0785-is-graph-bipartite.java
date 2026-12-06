class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {
            if (color[i] == -1 && !checkGraph(i, graph, color, 0)) {
                return false;
            }
        }
        return true;
    }

    private boolean checkGraph(int node, int[][] graph, int[] color, int filledColor) {
        color[node] = filledColor;

        for (int neighbor : graph[node]) {
            if (color[neighbor] == color[node]) {
                return false;
            }
            if (color[neighbor] == -1 && !checkGraph(neighbor, graph, color, 1 - filledColor)) {
                return false;
            }
        }
        return true;
    }
}
