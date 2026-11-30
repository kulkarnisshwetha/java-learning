import java.util.Scanner;

public class FromOneToParameter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        printUntilNumber(2);

    }

    public static void printUntilNumber(int numOfTimes) {
        // write some code here
        for (int i = 1; i <= numOfTimes; i++){
            System.out.println(i);
        }
    }

}
