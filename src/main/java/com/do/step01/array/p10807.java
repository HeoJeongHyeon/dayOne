import java.util.Scanner;

public class p10807 {
    static void main() {

        Scanner sc = new Scanner(System.in);
        int cnt = sc.nextInt();
        int[] arr = new int[cnt];
        for (int i = 0; i < cnt; i++) {
            arr[i] = sc.nextInt();
        }
        cnt =0;
        int v = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (v == arr[i]) {
                cnt++;
            }
        }
        System.out.println(cnt);
    }
}