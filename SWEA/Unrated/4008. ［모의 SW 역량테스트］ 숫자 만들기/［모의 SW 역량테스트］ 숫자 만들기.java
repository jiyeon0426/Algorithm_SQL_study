import java.io.*;
import java.util.*;

public class Solution {

    static int max;
    static int min;
    static ArrayList<String> selectedOperator = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for(int test_case=1; test_case<=T; test_case++){
            selectedOperator.clear();
            min = Integer.MAX_VALUE;
            max = Integer.MIN_VALUE;;

            int n = Integer.parseInt(br.readLine());

            int[] operatorInput = new int[4];
            int[] nums = new int[n];
            String[] operator = {"+","-","*","/"};
            String[] op = new String[n-1];
            boolean[] visited = new boolean[n-1]; // 연산자 사용 여부

            StringTokenizer st = new StringTokenizer(br.readLine());

            for(int i=0; i<4; i++){
                operatorInput[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n; i++){
                nums[i] = Integer.parseInt(st.nextToken());
            }

            int idx = 0;

            for(int i=0; i<4; i++){
                for(int j=0; j<operatorInput[i]; j++){
                    if(i > 0 &&
                            operator[i].equals(operator[i-1]) &&
                            !visited[i-1]){
                        continue;
                    }
                    op[idx++] = operator[i];
                }
            }

            dfs(0, 0, n, op, nums, visited);
            System.out.println("#"+test_case+" "+ (max-min));
        }
    }

    public static void dfs(int index, int count, int n, String[] operator, int[] nums, boolean[] visited){
        if (count == n-1){
            // 정해진 연산 순서대로 연산수행 후 최댓값 최솟값 갱신
            int result = cal(selectedOperator, nums);
            min = Math.min(min, result);
            max = Math.max(max, result);

            return;
        }

        for(int i=0; i<n-1; i++){

            if(visited[i]) continue;

            if( i>0 && operator[i-1].equals(operator[i])
            && !visited[i-1]){
                continue;
            }

            visited[i] = true;
            selectedOperator.add(operator[i]);

            dfs(index+1, count+1, n, operator, nums, visited);

            selectedOperator.remove(selectedOperator.size()-1);
            visited[i] = false;
        }

    }

    public static int cal(ArrayList<String> operator, int[] nums){
        int sum = nums[0];

        for(int i=0; i<operator.size(); i++){
            String op = operator.get(i);

            switch (op){
                case "+":
                    sum += nums[i+1];
                    continue;
                case "-":
                    sum -= nums[i+1];
                    continue;
                case "*":
                    sum *= nums[i+1];
                    continue;
                case "/":
                    sum /= nums[i+1];
            }

        }

        return sum;
    }

}