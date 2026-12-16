import java.io.*;
import java.util.*;

public class Main {

    public static int max = Integer.MIN_VALUE;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];
        boolean[][] visited = new boolean[n][m];
        ArrayList<int[]> virus = new ArrayList<>();

        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 2){ // 바이러스일 경우 좌표 저장
                    virus.add(new int[]{i,j});
                }
            }
        }

        makeWall(0, n, m, map, 0, virus, visited);

        System.out.println(max);

    }

    public static void makeWall(int count, int n, int m, int[][] map, int start, ArrayList<int[]> virus, boolean[][] visited) {
        visited = new boolean[n][m];

        if(count == 3) {
            // 바이러스 DFS 실행
            for(int[] vi : virus){
                int x = vi[0];
                int y = vi[1];
                // 바이러스 퍼뜨리기
                dfs(x,y, virus, visited, map, n, m);
            }

            // 안전 영역 계산
            max = Math.max(max, cntArea(visited,map));

            return;
        }

        for(int i=start; i<n*m; i++){ // 2차원 배열을 1차원 배열로 변형
            int x = i / m; // 행
            int y = i % m ; // 열

            if(map[x][y] == 0){
                // 1. 벽 세우기
                map[x][y] = 1;

                // 2. makeWall(count+1);
                makeWall(count+1, n, m, map, i+1, virus, visited);

                // 3. 벽 허물기
                map[x][y] = 0;
            }

        }

    }

    public static void dfs(int r, int c, ArrayList<int[]> virus, boolean[][] visited, int[][] map, int n, int m){

        int[] dist_r = {-1,1,0,0};
        int[] dist_c = {0,0,-1,1};

        if(visited[r][c]) return; // 방문햇을 경우 종료

        visited[r][c] = true;

        for(int i=0; i<4; i++){
            int n_r = r + dist_r[i];
            int n_c = c + dist_c[i];

            if(n_r <0 || n_r >=n || n_c <0 || n_c >=m){
                continue;
            }

            if (map[n_r][n_c] == 1) { // 벽일 경우 건너뛰기
                continue;
            }

            dfs(n_r, n_c, virus, visited, map, n, m);

        }

    }

    public static int cntArea(boolean[][] map, int[][] origin){
        int cnt=0;

        for(int i=0; i<map.length; i++){
            for(int j=0; j<map[0].length; j++){
                if(!map[i][j] && origin[i][j] != 1){ // 안전구역
                    cnt+=1;
                }
            }
        }

        return cnt;
    }

}