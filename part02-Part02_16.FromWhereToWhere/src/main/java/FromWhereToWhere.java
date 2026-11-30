
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Where to? ");
        int countTo = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from? ");
        int countFrom = Integer.valueOf(scanner.nextLine());
        for (int i = countFrom; i <= countTo; i++){
            System.out.println(i);
        }
    }
}
