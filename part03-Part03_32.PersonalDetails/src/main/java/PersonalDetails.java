
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nameLength = 0;
        String longestName = "";
        int sum = 0;
        int count = 0;
        double average = 0.0;

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            if(nameLength < parts[0].length()){
                nameLength = parts[0].length();
                longestName = parts[0];
            }
            sum += Integer.valueOf(parts[1]);
            count++;
        }
        average = (double) sum / count;
        System.out.println("Longest Name: " + longestName);
        System.out.println("Average of the birth years: " + average);
    }
}
