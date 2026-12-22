import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Solution{

    static public int[] dist_x = {-1,1,0,0}; // 상하좌우
    static public int[] dist_y = {0,0,-1,1};
    static public ArrayList<Integer> idx = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int T;

        T = Integer.parseInt(br.readLine());

        for(int test_case = 1; test_case<=T; test_case++){
            st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            int time = Integer.parseInt(st.nextToken());

            int[][] map = new int[n][m];
            boolean[][] visited = new boolean[n][m];

            for(int i=0; i<n; i++){
                st = new StringTokenizer(br.readLine());
                for(int j=0; j<m; j++){
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            int area=1;
            Queue<int[]> q = new ArrayDeque<>();
            q.offer(new int[]{r,c,0}); // r,c 시작 / 시간=0
            visited[r][c] = true;

            while(!q.isEmpty()){
                int[] cur = q.poll();
                int c_r = cur[0];
                int c_c = cur[1];
                int c_time = cur[2];

                if(c_time >= time-1){
                    continue;
                }

                int pipe = map[c_r][c_c];

                idx.clear();
                pipeLine(pipe);

                for(int i=0; i<idx.size(); i++){
                    int dir = idx.get(i);

                    int n_r = c_r + dist_x[dir];
                    int n_c = c_c + dist_y[dir];

                    if(n_r < 0 || n_c<0 || n_r >= n || n_c >= m){
                        continue;
                    }

                    if(visited[n_r][n_c] || map[n_r][n_c] == 0){
                        continue;
                    }

                    if(!checkPipe(map[n_r][n_c], dir)){
                        continue;
                    }


                    q.offer(new int[]{n_r, n_c, c_time+1});
                    area++;
                    visited[n_r][n_c] = true;
                }

            }


            System.out.println("#"+test_case+" "+area);
        }

    }

    static boolean checkPipe(int pipe, int dir){
        int opposite = (dir%2 == 0)? dir+1 : dir-1;

        switch (pipe){
            case 1:
                return opposite == 0 || opposite == 1 || opposite == 2 || opposite == 3;
            case 2:
                return opposite == 0 || opposite == 1;
            case 3:
                return opposite == 2 || opposite == 3;
            case 4:
                return opposite == 0 || opposite == 3;
            case 5:
                return opposite == 1 || opposite == 3;
            case 6:
                return opposite == 1 || opposite == 2;
            case 7:
                return opposite == 0 || opposite == 2;
        }
        return false;

    }

    static void pipeLine(int pipe){
        switch (pipe){
            case 1:
                idx.add(0);
                idx.add(1);
                idx.add(2);
                idx.add(3);
                break;
            case 2:
                idx.add(0);
                idx.add(1);
                break;
            case 3:
                idx.add(2);
                idx.add(3);
                break;
            case 4:
                idx.add(0);
                idx.add(3);
                break;
            case 5:
                idx.add(1);
                idx.add(3);
                break;
            case 6:
                idx.add(2);
                idx.add(1);
                break;
            case 7:
                idx.add(2);
                idx.add(0);
        }
    }

}