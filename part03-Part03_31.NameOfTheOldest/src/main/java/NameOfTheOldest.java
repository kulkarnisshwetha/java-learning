
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int oldestAge = 0;
        String oldestPerson = "";
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            if(oldestAge < Integer.valueOf(parts[1])){
                oldestAge = Integer.valueOf(parts[1]);
                oldestPerson = parts[0];
            }
        }

        if (oldestAge > 0) {
            System.out.println("Name of the oldest: " + oldestPerson);
        } else {
            System.out.println("No input.");
        }


    }
}
