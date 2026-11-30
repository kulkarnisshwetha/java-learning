
import java.util.Scanner;

public class SecondsInADay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("How many days would you like to convert to seconds?");
        Integer numofDays = Integer.valueOf(scanner.nextLine());
        Integer numofHours = numofDays * 24;
        Integer numofMinutes = numofHours * 60;
        Integer numOfSeconds = numofMinutes * 60;

        //System.out.println(numofHours);
        //System.out.println(numofMinutes);
        System.out.println(numOfSeconds);

    }
}
