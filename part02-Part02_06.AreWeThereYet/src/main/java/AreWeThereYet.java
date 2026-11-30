
import java.util.Scanner;

public class AreWeThereYet {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        while(true){
            if (input == 4){
                break;
            }
            System.out.println("Give a number");
            input = Integer.valueOf(scanner.nextLine());
        }
    }
}
