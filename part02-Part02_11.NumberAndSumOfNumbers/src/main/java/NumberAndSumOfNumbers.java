
import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input;
        int number = 0;
        int sum = 0;
        while(true){
            System.out.println("Give a number:");
            input = Integer.valueOf(scanner.nextLine());
            if (input  == 0){
                break;
            }
            if(input < 0 || input > 0){
                number = number + 1;
                sum = sum + input;
                continue;
            }
        }
        System.out.println("Number of numbers: " + number);
        System.out.println("Sum of the numbers: " + sum);

    }
}
