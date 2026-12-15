import java.io.*;
import java.util.*;

public class Solution {

    static int max;
    static int min;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for(int test_case=1; test_case<=T; test_case++){
            max= Integer.MIN_VALUE;
            min= Integer.MAX_VALUE;
            int n = Integer.parseInt(br.readLine()); // N
            int[] operator = new int[4];
            int[] nums = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());

            for(int i=0; i<4; i++){
                operator[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n; i++){
                nums[i] = Integer.parseInt(st.nextToken());
            }

            dfs(1, nums, operator, nums[0]);
            System.out.println("#"+test_case+" "+ (max-min));
        }
    }

    public static void dfs(int depth, int[] nums, int[] operator, int sum){
        if(depth == nums.length){
            min = Math.min(min, sum);
            max = Math.max(max, sum);

            return;
        }

        for(int i=0; i<operator.length; i++){

            int operatorCnt = operator[i];

            if(operatorCnt == 0) continue;

            operator[i]--;

            int next = sum;
            switch (i){
                case 0:
                    next += nums[depth];
                    break;
                case 1:
                    next -= nums[depth];
                    break;
                case 2:
                    next *= nums[depth];
                    break;
                case 3:
                    next /= nums[depth];
            }

            dfs(depth+1, nums, operator, next);
            operator[i]++;
        }

    }


}