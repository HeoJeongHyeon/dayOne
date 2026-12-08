import java.io.*;
import java.util.StringTokenizer;

public class p27866 {
    static void main() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String word = br.readLine();
        int position = Integer.parseInt(br.readLine());

        System.out.println(word.charAt(position - 1));
    }
}