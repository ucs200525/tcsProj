import java.util.*;

public class LadderProblem {

    static class State {
        int r, c, dir, steps;
        State(int r, int c, int dir, int steps) {
            this.r = r; this.c = c; this.dir = dir; this.steps = steps;
        }
    }

    static int M, N, length;
    static char[][] grid;
    static boolean[][][] visited;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        M = sc.nextInt();
        N = sc.nextInt();
        grid = new char[M][N];
        for (int i = 0; i < M; i++) {
            String row = sc.next();
            for (int j = 0; j < N; j++) {
                grid[i][j] = row.charAt(j);
            }
        }
        sc.close();

        List<int[]> src = new ArrayList<>();
        List<int[]> dest = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] == 'l') src.add(new int[]{i, j});
                if (grid[i][j] == 'L') dest.add(new int[]{i, j});
            }
        }

        length = src.size();

        int sdir = (src.get(0)[0] == src.get(1)[0]) ? 0 : 1;
        int ddir = (dest.get(0)[0] == dest.get(1)[0]) ? 0 : 1;

        int sr = src.get(length / 2)[0];
        int scCol = src.get(length / 2)[1];
        int drDest = dest.get(length / 2)[0];
        int dcDest = dest.get(length / 2)[1];

        visited = new boolean[M][N][2];

        int ans = bfs(sr, scCol, sdir, drDest, dcDest, ddir);
        if (ans == -1)
            System.out.println("Impossible");
        else
            System.out.println(ans);
    }

    static int bfs(int sr, int sc, int sdir, int dr, int dc, int ddir) {
        Queue<State> q = new LinkedList<>();
        q.add(new State(sr, sc, sdir, 0));
        visited[sr][sc][sdir] = true;

        while (!q.isEmpty()) {
            State cur = q.poll();

            if (cur.r == dr && cur.c == dc && cur.dir == ddir)
                return cur.steps;

            for (int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];
                if (isValid(nr, nc, cur.dir) && !visited[nr][nc][cur.dir]) {
                    visited[nr][nc][cur.dir] = true;
                    q.add(new State(nr, nc, cur.dir, cur.steps + 1));
                }
            }

            int ndir = 1 - cur.dir;
            if (canRotate(cur.r, cur.c)) {
                if (!visited[cur.r][cur.c][ndir]) {
                    visited[cur.r][cur.c][ndir] = true;
                    q.add(new State(cur.r, cur.c, ndir, cur.steps + 1));
                }
            }
        }

        return -1;
    }

    static boolean isValid(int r, int c, int dir) {
        int half = length / 2;
        for (int i = -half; i <= half; i++) {
            int nr = r + (dir == 1 ? i : 0);
            int nc = c + (dir == 0 ? i : 0);
            if (nr < 0 || nr >= M || nc < 0 || nc >= N || grid[nr][nc] == 'B')
                return false;
        }
        return true;
    }

    static boolean canRotate(int r, int c) {
        int half = length / 2;
        for (int i = -half; i <= half; i++) {
            for (int j = -half; j <= half; j++) {
                int nr = r + i, nc = c + j;
                if (nr < 0 || nr >= M || nc < 0 || nc >= N || grid[nr][nc] == 'B')
                    return false;
            }
        }
        return true;
    }
}
