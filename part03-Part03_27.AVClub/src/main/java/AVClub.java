
import java.util.Scanner;

public class AVClub {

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
        String[] stringArray = stringEntered.split(" ");
        for(String stringArrays:stringArray){
            if(stringArrays.contains("av")){
                System.out.println(stringArrays);
            }
        }
    }
}
