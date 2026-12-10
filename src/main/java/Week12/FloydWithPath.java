package Week12;

import java.util.ArrayList;
import java.util.List;

public class FloydWithPath {
    // Dùng giá trị lớn vừa đủ để tránh tràn số khi cộng hai khoảng cách
    static final int INF = 1_000_000_000;

    private final int n;
    private final int[][] dist;
    private final int[][] next;

    public FloydWithPath(int n, int[][] graph) {
        this.n = n;
        this.dist = new int[n][n];
        this.next = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = graph[i][j];
                if (i == j) {
                    next[i][j] = i;
                } else if (graph[i][j] < INF) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        floydWarshall();
    }

    private void floydWarshall() {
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

    public int getDistance(int u, int v) {
        return dist[u][v];
    }

    public List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1 || dist[u][v] == INF) {
            return path; // Không có đường đi
        }

        int curr = u;
        path.add(curr);
        while (curr != v) {
            curr = next[curr][v];
            if (curr == -1) {
                return new ArrayList<>();
            }
            path.add(curr);
        }
        return path;
    }

    public static void main(String[] args) {
        // Đồ thị có hướng 4 đỉnh (0, 1, 2, 3)
        int[][] graph = {
                {0,   3,   INF, 7},
                {8,   0,   2,   INF},
                {5,   INF, 0,   1},
                {2,   INF, INF, 0}
        };

        FloydWithPath solver = new FloydWithPath(4, graph);

        if (solver.hasNegativeCycle()) {
            System.out.println("Đồ thị chứa chu trình âm!");
            return;
        }

        int u = 0, v = 3;
        int d = solver.getDistance(u, v);
        List<Integer> path = solver.getPath(u, v);

        System.out.println("Khoảng cách ngắn nhất từ " + u + " đến " + v + ": " + d);
        System.out.println("Đường đi: " + path);
    }
}