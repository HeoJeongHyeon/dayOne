import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class p10811{
    public static void main() throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int cnt = Integer.parseInt(st.nextToken(" "));
        int[] list = new int[cnt];
        for (int i = 0; i < cnt; i++) {
            list[i] = i+1;
        }

        cnt = Integer.parseInt(st.nextToken());
        for (int i = 0; i < cnt; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            while (a < b) {
                int temp = list[a];
                list[a] = list[b];
                list[b] = temp;
                a++;
                b--;
            }
        }

        bw.write(Arrays.toString(list));
        bw.flush();

    }
}