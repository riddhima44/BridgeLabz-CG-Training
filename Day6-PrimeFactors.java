import java.util.Scanner;
import java.util.ArrayList;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number: ");
        int n = sc.nextInt();

        int num = n;
        ArrayList<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= n; i++) {

            while (n % i == 0) {
                factors.add(i);
                n = n / i;
            }
        }

        System.out.println("Prime Factors of " + num + ": " + factors);

        sc.close();
    }
}
