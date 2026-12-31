import java.util.Scanner;
import java.util.Arrays;

public class ConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[6];

        System.out.println("Enter 6 badge numbers:");

        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < 6; i++) {

            if (arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] == arr[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }

            if (count > maxCount) {
                maxCount = count;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + maxCount);

        sc.close();
    }
}
