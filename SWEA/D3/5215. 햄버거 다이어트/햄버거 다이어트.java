import java.util.*;
import java.io.*;

class Solution
{
    static int max;

	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int T;
		T= Integer.parseInt(st.nextToken());

		for(int test_case = 1; test_case <= T; test_case++)
		{
            max =0;
         	st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()); // 입력갯수
            int l = Integer.parseInt(st.nextToken()); // 칼로리
            
            int[][] arr = new int[n][2];

            for(int i=0; i<n; i++){
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());

                arr[i][0] = a;
                arr[i][1] = b;
            }

        	dfs(0,0,arr, 0, 0,l);

			System.out.println("#"+test_case+" "+max);
		
		}
	}
    
    public static void dfs(int index, int cal, int[][] arr, int score, int cnt, int max_cal){

        if (cal > max_cal){
        	return;
        }
         
        if(index == arr.length){
            if(max < score){
                max = score;
            }
            return;
        }

        dfs(index+1,cal+arr[index][1], arr, score+arr[index][0], cnt+1, max_cal);

        dfs(index+1,cal, arr, score, cnt,max_cal);

    }
}