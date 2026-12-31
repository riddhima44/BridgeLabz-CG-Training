import java.util.Scanner;

public class BestProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[8];

        System.out.println("Enter 8 daily profits/losses:");

        for (int i = 0; i < 8; i++) {
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < 8; i++) {

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}
