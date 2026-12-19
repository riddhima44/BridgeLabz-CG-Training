
import java.util.Scanner;
public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().charAt(0);
        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        System.out.print("Peak Season? (Yes/No): ");
        String peak = sc.next();
        System.out.print("Weekend? (Yes/No): ");
        String weekend = sc.next();
        System.out.print("Breakfast? (Yes/No): ");
        String breakfast = sc.next();
        double baseRate = 0;
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }
        if (peak.equalsIgnoreCase("Yes")) {
            baseRate = baseRate + (baseRate * 0.25);
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            baseRate += 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            baseRate += 350;
        }
        double total = baseRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
