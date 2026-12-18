import java.io.*;
import java.util.*;

class Main{

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean[] visited = new boolean[100001];

        int subin = Integer.parseInt(st.nextToken());
        int sister = Integer.parseInt(st.nextToken());

        if(sister == subin){
            System.out.println(0);
            return;
        }

        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{subin,0});
        visited[subin] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();

            int dist = cur[0];
            int second = cur[1];

            int[] next = {dist*2, dist+1, dist-1};

            for (int j : next) {
                if(j == sister){
                    System.out.println(second+1);
                    return;

                } else {
                    if (j >= 0 && j < 100001 && !visited[j] ) {
                        q.offer(new int[]{j, second + 1});
                        visited[dist] = true;
                    }
                }
            }
        }
    }
}