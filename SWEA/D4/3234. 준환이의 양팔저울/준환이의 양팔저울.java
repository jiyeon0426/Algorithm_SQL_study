import java.util.*;
import java.io.*;

class Solution
{
    
    static int answer;
    static boolean[] visited;

	public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for(int test_case=1; test_case<=T; test_case++){
            int n = Integer.parseInt(br.readLine());
            visited = new boolean[n];
            answer=0;
            int remain=0;

            int[] arr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());

            for(int i=0; i<n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
                remain += arr[i];
            }

            dfs(0, n, arr, 0, 0, remain);
            System.out.println("#"+test_case+" "+answer);

        }


    }

    public static void dfs(int depth, int n, int[] arr, int left, int right, int remain){

        if(depth == n){
            if(left >= right){
                answer +=1;
            }
            return;
        }

        if(left >= remain + right){ // 남은 무게를 오른쪽에 다 더해도 왼쪽이 더 클 경우 나머지 경우의 수는 "남은 무게추!"
            int remainCount = n - depth;
            answer += factorial(remainCount) * (1<< remainCount);
            return;
        }

        for(int i=0; i<n; i++){

            if(visited[i]){ // 사용한 무게추일 경우 종료
                continue;
            }

            visited[i] = true;
            dfs(depth+1, n, arr, left+arr[i], right, remain-arr[i]); // 왼쪽에 무게 추가

            if(left >= right+arr[i]){ // 오른쪽에 무게를 추가해도 왼쪽이 더 클 시 무게 추가
                dfs(depth+1, n, arr, left, right+arr[i], remain-arr[i]);
            }
            visited[i] = false;

        }

    }

    public static int factorial(int n){

        if(n <= 1){
            return 1;
        }

        return n * factorial(n-1);
    }
}