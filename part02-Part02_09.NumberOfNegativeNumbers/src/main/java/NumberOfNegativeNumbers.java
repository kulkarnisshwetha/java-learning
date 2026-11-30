
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input;
        int number = 0;
        while(true){
            System.out.println("Give a number:");
            input = Integer.valueOf(scanner.nextLine());
            if (input  == 0){
                break;
            }
            if(input > 0){
                continue;
            }
            if(input < 0){
                number = number + 1;
                continue;
            }
        }
        System.out.println("Number of negative numbers: " + number);

    }
}
