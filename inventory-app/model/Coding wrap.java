import java.util.*;

public class Coding wrap {
    static int n, m;
    static char[][] grid;
    static boolean[][] visited;
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        sc.nextLine();
        grid = new char[n][m];
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            for (int j = 0; j < m; j++) {
                grid[i][j] = line.charAt(j);
            }
        }
        visited = new boolean[n][m];
        int powerUsed = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!visited[i][j] && grid[i][j] == 'C') {
                    if (bfs(i, j)) powerUsed++;
                }
            }
        }
        System.out.println(powerUsed);
    }

    private static boolean bfs(int x, int y) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{x, y});
        visited[x][y] = true;
        boolean needPower = false;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int cx = curr[0], cy = curr[1];
            for (int dir = 0; dir < 4; dir++) {
                int nx = cx + dx[dir];
                int ny = cy + dy[dir];
                if (nx >= 0 && ny >= 0 && nx < n && ny < m) {
                    if (grid[nx][ny] == 'R') needPower = true;
                    if (grid[nx][ny] == 'C' && !visited[nx][ny]) {
                        visited[nx][ny] = true;
                        q.add(new int[]{nx, ny});
                    }
                }
            }
        }
        return needPower;
    }
}
