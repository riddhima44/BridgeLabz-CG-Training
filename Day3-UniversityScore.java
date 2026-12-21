
public class UniversityScore {

    static double calculatePercentage(int m1, int m2, int m3) {
        return (m1 + m2 + m3) / 3.0;
    }

    static String calculateStanding(int m1, int m2, int m3, double score) {

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            return "Fail";
        }
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            return "First Division with Distinction";
        }
        else if (score >= 6.0) {
            return "First Division";
        }
        else if (score >= 4.0) {
            return "Pass";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        int m1 = 92, m2 = 88, m3 = 90;

        double percentage = calculatePercentage(m1, m2, m3);
        double score = percentage / 10.0;

        String standing = calculateStanding(m1, m2, m3, score);

        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.printf("Score: %.2f/10%n", score);
        System.out.println("Standing: " + standing);
    }
}
