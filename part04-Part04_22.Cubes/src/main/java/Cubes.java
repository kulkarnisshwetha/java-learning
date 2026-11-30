
import java.util.Scanner;

public class Cubes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //int numberEntered = 0;

        while(true){
            String stringEntered = scanner.nextLine();
            if(stringEntered.equals("end")){
                break;
            }
            int numberEntered = Integer.valueOf(stringEntered);
            numberEntered = numberEntered * numberEntered * numberEntered;
            System.out.println(numberEntered);
        }

    }
}
