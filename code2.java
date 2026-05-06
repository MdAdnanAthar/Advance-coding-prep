import java.util.*;

public class Main {
    public static int minOperations(int[] A, int K) {
        int n = A.length;

        // Step 1: Check feasibility
        int remainder = A[0] % K;
        for (int num : A) {
            if (num % K != remainder) {
                return -1; // Not possible
            }
        }

        // Step 2: Sort array
        Arrays.sort(A);

        // Step 3: Choose median as target
        int median = A[n / 2];

        // Step 4: Calculate operations
        int operations = 0;
        for (int num : A) {
            operations += Math.abs(num - median) / K;
        }

        return operations;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] A = new int[N];

        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        int K = sc.nextInt();

        System.out.println(minOperations(A, K));
    }
}
