
import java.util.Scanner;

public class CarryOn {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String carryon = "yes";
        while(true){
            if (carryon.equals("no")){
                break;
            }
            System.out.println("Shall we carry on?");
            carryon = scanner.nextLine();

        }

    }
}
