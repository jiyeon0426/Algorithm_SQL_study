import java.util.*;
import java.io.*;

public class Main{

    static List<Integer> list = new ArrayList<>();
    static int answer = 0;

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int sum = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        while(st.hasMoreTokens()){
            list.add(Integer.parseInt(st.nextToken()));
        }

        dfs(0,0,0, sum);
        System.out.print(answer);
    }

    public static void dfs(int index, int math, int count, int sum){
        if(index == list.size()){ // 끝까지 탐색햇을 경우
            if(math == sum && count >0){ // 합이 같을 경우
                answer++;
            }
            return;
        }

        dfs(index+1, math+list.get(index),count+1, sum); // 선택

        dfs(index+1, math, count, sum); // 선택 X

    }
}