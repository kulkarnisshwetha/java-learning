
import java.util.Scanner;

public class LineByLine {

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
        String[] array = stringEntered.split(" ");
        for(String arrays:array){
            System.out.println(arrays);
        }
    }
}
