import java.io.*;
import java.util.StringTokenizer;

public class p10871 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int arr[] = new int[A];
        for (int i = 0; i < A; i++) {
           arr[i] = Integer.parseInt(st.nextToken());
            if (arr[i] < X) {
                bw.write(arr[i] + " ");
            }
        }

        bw.flush();
        bw.close();
    }

}