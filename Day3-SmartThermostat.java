import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        if (season == 'S' || season == 's') {

            if (temp > 28) {
                System.out.println("Mode: High Cool");
            }
            else if (temp >= 23) {
                System.out.println("Mode: Eco Cool");
            }
            else {
                System.out.println("Mode: Fan Only");
            }

        }
        else if (season == 'W' || season == 'w') {

            if (temp < 16) {
                System.out.println("Mode: High Heat");
            }
            else if (temp <= 22) {
                System.out.println("Mode: Eco Heat");
            }
            else {
                System.out.println("Mode: Fan Only");
            }

        }
        else {
            System.out.println("Invalid Season");
        }
    }
}
