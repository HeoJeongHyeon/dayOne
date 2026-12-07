import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class p2562{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<9; i++){
        StringTokenizer st = new StringTokenizer(br.readLine());
        list.add(Integer.parseInt(st.nextToken()));
        }

        int max = Collections.max(list);
        int maxIdx = list.indexOf(max);

        bw.write(String.valueOf(max));
        bw.newLine();
        bw.write(String.valueOf(maxIdx + 1)); // 인덱스 0 → 첫 번째
        bw.flush();



        /*int maxIdx = 0;

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > list.get(maxIdx)) {
                maxIdx = i;
            }
        }

        bw.write(String.valueOf(list.get(maxIdx))); // 최댓값
        bw.newLine();
        bw.write(String.valueOf(maxIdx + 1));       // 몇 번째로 입력됐는지
        bw.flush();*/
        }



    }