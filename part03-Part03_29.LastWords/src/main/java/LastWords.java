
import java.util.Scanner;

public class LastWords {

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
        //System.out.println(stringEntered);
        String[] stringArrays = stringEntered.split(" ");
        int lastIndex = stringArrays.length - 1;
        System.out.println(stringArrays[lastIndex]);
    }
}
