
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input;
        double number = 0.0;
        double sum = 0.0;
        Double avg = 0.0;
        int onlyNegative = 0;
        while(true){
            System.out.println("Give a number:");
            input = Integer.valueOf(scanner.nextLine());
            if (input  == 0){
                onlyNegative = 1;
                //System.out.println("Cannot calculate the average");
                break;
            }
            if(input > 0){
                number = number + 1;
                sum = sum + input;
                continue;
            }
            if(input < 0){
                onlyNegative = onlyNegative +1;
                continue;
            }
        }
        //System.out.println(" only negative " + onlyNegative);
        //System.out.println(" number counter " + number);
        if(onlyNegative > 0 && number == 0.0){
            System.out.println("Cannot calculate the average");
        }else{
            avg = sum / number;
            System.out.println(avg);
        }

    }
}
