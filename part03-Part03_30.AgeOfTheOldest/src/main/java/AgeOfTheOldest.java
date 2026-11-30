
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int oldestAge = 0;

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            if(oldestAge < Integer.valueOf(parts[1])){
                oldestAge = Integer.valueOf(parts[1]);
            }
        }

        if (oldestAge > 0) {
            System.out.println("Age of the oldest: " + oldestAge);
        } else {
            System.out.println("No input.");
        }
    }
}
