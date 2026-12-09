import java.util.*;
import java.io.*;

public class Main{

    static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];
        boolean[] visited = new boolean[n]; // true:스타트팀 false:링크팀

        for(int i=0; i<n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());

            for(int j=0; j<n; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(0,0,n,visited,arr);


        System.out.print(answer);

    }

    public static void dfs(int index, int count, int n, boolean[] visited, int[][] arr){

        int start = 0;
        int link = 0;

        if(count == n/2){ // 팀원 선택이 끝난경우
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){

                    if(i == j) continue;

                    if(visited[i] && visited[j]){
                        start += arr[i][j];
                    }

                    if(!visited[i] && !visited[j]){
                        link += arr[i][j];
                    }
                }
            }
            answer = Math.min(answer, Math.abs(start - link));
            return;
        }
        if(index == n){
            return;
        }

        // 현재 사람 선택
        visited[index] = true;
        dfs(index+1, count+1, n, visited, arr);

        // 현재 사람 선택 취소
        visited[index] = false;

        // 현재 사람 미선택
        dfs(index+1, count, n, visited, arr);
    }
}