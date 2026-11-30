
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give a number: ");
        int firstNumber = Integer.valueOf(scanner.nextLine());
        int factorialNumber = 1;
        for (int i = 1; i <= firstNumber; i++){
            factorialNumber *= i;
            //System.out.println(factorialNumber);
        }
        System.out.println("Factorial: " + factorialNumber);

    }
}
