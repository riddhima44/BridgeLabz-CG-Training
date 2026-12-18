
import java.util.Scanner;
public class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter minute: ");
        int minute = sc.nextInt();
        if (hour < 0 || hour > 23 ||
            minute < 0 || minute > 59) {
            System.out.println("Invalid time");
            return;
        }
        double hourAngle = (hour % 12) * 30
                           + minute * 0.5;
        double minuteAngle = minute * 6;
        double difference = Math.abs(hourAngle - minuteAngle);
        double angle;
        if (difference > 180) {
            angle = 360 - difference;
        } else {
            angle = difference;
        }
        System.out.printf(
            "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
            hour, minute, angle
        );
    }
}
