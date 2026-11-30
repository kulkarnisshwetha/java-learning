
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input;
        double number = 0.0;
        double sum = 0.0;
        Double avg = 0.0;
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
        avg = sum / number;
        System.out.println("Average of the numbers: " + avg);

    }
}
