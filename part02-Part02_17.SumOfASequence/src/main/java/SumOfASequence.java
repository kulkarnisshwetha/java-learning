
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Last number? ");
        int lastNumber = Integer.valueOf(scanner.nextLine());
        int sumSequence = 0;
        for (int i = 1; i <= lastNumber; i++){
            sumSequence += i;
            //System.out.println(sumSequence);
        }
        System.out.println(sumSequence);
    }
}
