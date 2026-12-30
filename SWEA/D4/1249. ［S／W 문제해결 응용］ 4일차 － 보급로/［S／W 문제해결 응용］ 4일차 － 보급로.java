import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Solution{

    static int[] dist_x = {-1,1,0,0};
    static int[] dist_y = {0,0,-1,1};// 상 하 좌 우

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T;

        T = Integer.parseInt(br.readLine());

        for(int test_case = 1; test_case<=T; test_case++) {
            int n = Integer.parseInt(br.readLine());

            int[][] dist = new int[n][n];
            int[][] map = new int[n][n];

            for (int i = 0; i < n; i++) {
                Arrays.fill(dist[i], Integer.MAX_VALUE);
            }

            for(int i=0; i<n; i++){
                String input = br.readLine();
                for(int j=0; j<n; j++){
                    map[i][j] = input.charAt(j) - '0';
                }
            }

            Queue<int[]> q = new PriorityQueue<>(
                    (a,b) -> Integer.compare(a[2],b[2])
            );

            q.offer(new int[]{0,0,map[0][0]});
            dist[0][0] = map[0][0];

            while (!q.isEmpty()){
                int[] cur = q.poll();
                int c_r = cur[0];
                int c_c = cur[1];
                int c_cost = cur[2];

                for (int i=0; i<4; i++){

                    int n_r = c_r + dist_x[i];
                    int n_c = c_c + dist_y[i];

                    if(n_r <0 || n_c <0 || n_r >=n || n_c >= n){
                        continue;
                    }

                    if(c_cost > dist[n_r][n_c]){
                        continue;
                    }

                    int n_cost = c_cost + map[n_r][n_c];

                    if(dist[n_r][n_c] > n_cost){
                        dist[n_r][n_c] = n_cost;
                        q.offer(new int[]{n_r, n_c, n_cost});
                    }
                }
            }


            System.out.println("#"+test_case+" "+dist[n-1][n-1]);


        }

    }

}