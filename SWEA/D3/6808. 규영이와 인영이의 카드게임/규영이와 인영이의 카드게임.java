import java.util.*;
import java.io.*;

class Solution
{
    
     static int win;
    static int loose;
    static boolean[] visited;
    static ArrayList<Integer> i_card = new ArrayList<>();
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
			int[] g_card = new int[9];
            visited = new boolean[19];
            win=0;
            loose=0;
            i_card.clear();

            StringTokenizer st = new StringTokenizer(br.readLine());

            for(int i =0; i<9; i++){ // 규영 카드
                g_card[i] = Integer.parseInt(st.nextToken());
                visited[g_card[i]] = true;
            }

            dfs(0, g_card);

            System.out.println("#"+test_case+" "+win+" "+loose);
		}
	}
    
        public static void dfs(int depth, int[] g_card){

        if (depth == 9){
            winOrLoose(i_card, g_card);
            return;
        }

        for(int i=1; i<=18; i++){
            if(visited[i]){
                continue;
            }

            visited[i]= true;
            i_card.add(i);

            dfs(depth+1,g_card);
            visited[i] = false;
            i_card.remove(i_card.size()-1);
        }

    }


    public static void winOrLoose(ArrayList<Integer> i_card, int[] g_card){
        int iScore=0; // 인영 점수
        int gScore=0; // 규영 점수

        for(int i=0; i<9; i++){
            if(i_card.get(i) > g_card[i]){
                iScore += i_card.get(i) + g_card[i];
            } else if (i_card.get(i) < g_card[i]){
                gScore += i_card.get(i) + g_card[i];
            }
        }

        if(gScore >= iScore){
            win +=1;
        } else{
            loose+=1;
        }

    }
    
}