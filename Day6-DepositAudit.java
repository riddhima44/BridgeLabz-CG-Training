import java.util.Scanner;

public class DepositAudit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 deposit amounts:");

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < 5; i++) {

            if (arr[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (arr[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            System.out.println("Counted slip: Rs " + arr[i]);
            total += arr[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}
