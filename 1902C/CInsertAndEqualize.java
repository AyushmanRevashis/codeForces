import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * CInsertAndEqualize
 */
public class CInsertAndEqualize {
    public static long gcd(long a, long b) {
        if (b == 0)
            return a;
        else
            return gcd(b, a % b);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder(); // ans string
        while (t > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(st.nextToken());
            }
            Arrays.sort(a);
            long max = a[n - 1];
            if (n == 1) {
                sb.append(1).append('\n');
            } else {
                long g = 0;
                for (int i = 0; i < n; i++) {
                    g = gcd(max - a[i], g);
                }
                long ops = 0;
                for (int i = 0; i < n; i++) {
                    ops += (max - a[i]) / g;
                }
                long k = 1;
                while (Arrays.binarySearch(a, max - k * g) >= 0) {
                    k++;
                }
                sb.append(ops + k).append('\n');
            }
            t--;
        }
        System.out.print(sb);
    }
}