import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * CCommonDivisors
 */
public class CCommonDivisors {
    static long countDivisors(long x) {
        int ans = 1;
        for (long i = 2; i * i <= x; i++) {
            int count = 0;
            while (x % i == 0) {
                x /= i;
                count++;
            }
            ans *= (count + 1);
        }
        if (x > 1)
            ans *= 2;
        return ans;
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());

        long g = 0;
        for (int i = 0; i < n; i++) {
            g = gcd(g, Long.parseLong(st.nextToken()));
        }

        System.out.println(countDivisors(g));
    }

}