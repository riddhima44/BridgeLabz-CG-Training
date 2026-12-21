
public class ExactChange {

    static void calculateChange(int change) {

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }

            change = change % notes[i];
        }
    }

    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        calculateChange(change);
    }
}
