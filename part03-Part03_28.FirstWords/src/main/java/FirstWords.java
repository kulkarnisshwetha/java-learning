
import java.util.Scanner;

public class FirstWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String stringEntered = "";
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            stringEntered += input + " ";
        }
        String[] stringArrays = stringEntered.split(" ");
        System.out.println(stringArrays[0]);
    }
}
