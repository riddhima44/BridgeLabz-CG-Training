
import java.util.Scanner;
public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day: ");
        int day = sc.nextInt();
        System.out.print("Enter month: ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        int daysInMonth = 0;
        boolean leapYear = (year % 400 == 0) ||
                           (year % 4 == 0 && year % 100 != 0);
        if (month == 2) {
            if (leapYear) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else if (month >= 1 && month <= 12) {
            daysInMonth = 31;
        }
        else {
            System.out.println("Invalid month");
            return;
        }
        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid date");
            return;
        }
        if (day < daysInMonth) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);
    }
}
