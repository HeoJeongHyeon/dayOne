import java.io.*;

public class p1152{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String str = br.readLine();
        int cnt = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ' && (i == 0 || str.charAt(i - 1) == ' ')) {
                cnt++;
            }
        }
        System.out.println(cnt);
    }
//StringTokenizer st = new StringTokenizer(br.readLine());
//System.out.println(st.countTokens());
}