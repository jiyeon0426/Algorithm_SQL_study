import java.util.*;
import java.io.*;

public class Main{

    static int answer = Integer.MAX_VALUE;
    static ArrayList<Integer> selected = new ArrayList<>();

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<int[]> house = new ArrayList<>();
        ArrayList<int[]> chicken = new ArrayList<>();

        int[][] map = new int[n][n];

        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<n; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(map[i][j] == 1){
                    house.add(new int[]{i, j});
                }else if(map[i][j] == 2){
                    chicken.add(new int[]{i,j});
                }
            }
        }

        int r = house.size();
        int c = chicken.size();

        int[][] dist = new int[r][c];

        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                int[] h = house.get(i);
                int[] ch = chicken.get(j);

                dist[i][j] = Math.abs(h[0] - ch[0])+ Math.abs(h[1] - ch[1]);
            }
        }

        dfs(0,dist,m,0);
        System.out.println(answer);

    }

    public static void dfs(int index, int[][] dist, int m, int count){

        if(count == m){ // 1. 치킨집을 모두 선택했다면 (종료 조건)
            int sum=0;

            // 각 집에서 가장 가까운 치킨집까지의 거리 계산
            for(int i=0; i<dist.length; i++){

                int min= Integer.MAX_VALUE;;

                // selected에 저장된 치킨집만 확인
                for(int j=0; j<m; j++){
                    min = Math.min(min, dist[i][selected.get(j)]); // 선택된 치킨집 중 거리가 가장 가까운 치킨집으로 거리 갱신
                }
                sum += min;
            }

            answer = Math.min(sum, answer);
            return;
        }

        // 2. 모든 치킨집을 확인했다면 종료
        if(index == dist[0].length){
            return;
        }

        // 3. 현재 치킨집 선택
        selected.add(index);
        dfs(index+1, dist, m, count+1);

        // 4. 선택 취소
        selected.remove(selected.size()-1);

        // 5. 현재 치킨집 선택하지 않음
        dfs(index+1, dist, m, count);

    }
}