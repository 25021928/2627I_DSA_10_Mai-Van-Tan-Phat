import java.util.ArrayList;
import java.util.List;

public class Floyd {
    public static final int INF = 1_000_000_000;

    private final int n;
    private final int[][] dist;
    private final int[][] next;

    public Floyd(int[][] graph) {
        this.n = graph.length;
        this.dist = new int[n][n];
        this.next = new int[n][n];

        for (int u = 0; u < n; u++) {
            for (int v = 0; v < n; v++) {
                if (u == v) {
                    dist[u][v] = 0;
                    next[u][v] = -1;
                } else if (graph[u][v] < INF) {
                    dist[u][v] = graph[u][v];
                    next[u][v] = v;
                } else {
                    dist[u][v] = INF;
                    next[u][v] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == INF) continue;

                    int newDist = dist[i][k] + dist[k][j];
                    if (newDist < dist[i][j]) {
                        dist[i][j] = newDist;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    public boolean hasNegativeCycle() {
        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                return true;
            }
        }
        return false;
    }
    public List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (u < 0 || u >= n || v < 0 || v >= n) {
            return path;
        }
        if (next[u][v] == -1) {
            return path;
        }

        path.add(u);
        int curr = u;
        int steps = 0;
        while (curr != v) {
            curr = next[curr][v];
            if (curr == -1 || ++steps > n) {
                return new ArrayList<>();
            }
            path.add(curr);
        }
        return path;
    }

    public int getDistance(int u, int v) {
        return dist[u][v];
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0,   3,   INF, 10},
            {INF, 0,   2,   INF},
            {INF, INF, 0,   1},
            {INF, INF, INF, 0}
        };

        Floyd fw = new Floyd(graph);

        if (fw.hasNegativeCycle()) {
            System.out.println("Cảnh báo: Đồ thị có chứa chu trình âm!");
        }

        int start = 0;
        int end = 3;
        int shortestDist = fw.getDistance(start, end);
        List<Integer> path = fw.getPath(start, end);

        if (shortestDist >= INF || path.isEmpty()) {
            System.out.println("Không có đường đi từ " + start + " đến " + end);
        } else {
            System.out.println("Độ dài đường đi ngắn nhất từ " + start + " đến " + end + ": " + shortestDist);
            System.out.print("Đường đi: ");
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i));
                if (i < path.size() - 1) System.out.print(" -> ");
            }
            System.out.println();
        }
    }
}