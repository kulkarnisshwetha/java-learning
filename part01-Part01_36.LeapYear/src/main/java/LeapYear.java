
import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Give a year:");
        Integer year = Integer.valueOf(scan.nextLine());
        /*System.out.println("/ " + year / 4);
        System.out.println("% 4 " + year % 4);
        System.out.println("% 400 " + year % 400);
        System.out.println("% 100 " + year % 100);
        if((year % 400) == 0 && (year % 100) == 0){
            System.out.println("The year is a leap year");
        } else if((year % 4) == 0){
            System.out.println("The year is a leap year");
        }else {
            System.out.println("The year is not a leap year");
        }*/

        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        if (isLeapYear) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

    }
}
