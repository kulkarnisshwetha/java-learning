
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {

        // This exercise is worth five exercise points, and it is
        // gradually extended part by part.

        // If you want, you can send this exercise to the server
        // when it's just partially done. In that case the server will complain about
        // the parts you haven't done, but you'll get points for the finished parts.

        Scanner scanner = new Scanner(System.in);
        System.out.println("Give numbers: ");
        double sumOfNumbers = 0;
        double numOfNumbers = 0;
        int numOfEven = 0;
        int numOfOdd = 0;
        while(true){
            int numbersGiven = Integer.valueOf(scanner.nextLine());

            if(numbersGiven == -1){
                System.out.println("Thx! Bye!");
                break;
            }
            if((numbersGiven % 2) == 0){
                numOfEven++;
            }else{
                numOfOdd++;
            }
            sumOfNumbers = sumOfNumbers + numbersGiven;
            numOfNumbers ++;
        }
        double avgOfNumbers = (sumOfNumbers / numOfNumbers);
        System.out.println("Sum: " + (int) sumOfNumbers);
        System.out.println("Numbers: " + (int) numOfNumbers);
        System.out.println("Average: " + avgOfNumbers);
        System.out.println("Even: " + numOfEven);
        System.out.println("Odd: " + numOfOdd);
    }
}
