import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main{

    public static int max = 0;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];

        Queue<int[]> q = new ArrayDeque<>();

        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 1){ // 토마토일 경우
                    q.offer(new int[]{i,j});
                }
            }
        }

        bfs(q,n,m,map);


        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(map[i][j] == 0){
                    max = -1;
                    break;
                }
            }
        }

        System.out.println(max);

    }


    public static void bfs(Queue<int[]> q, int n, int m, int[][] map){

        int[] dist_r = {-1,1,0,0};
        int[] dist_c ={0,0,1,-1};

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for(int i=0; i<4; i++){
                int nx = x+dist_r[i];
                int ny = y+dist_c[i];

                if(nx < 0 || nx >= n || ny <0 || ny>=m){
                    continue;
                }

                if(map[nx][ny]!=0) {
                    continue;
                }

                q.offer(new int[]{nx,ny});
                map[nx][ny] = map[x][y]+1;
                max = Math.max(map[nx][ny]-1, max);

            }

        }
    }
}