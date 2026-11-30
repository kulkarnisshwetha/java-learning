
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class NumbersFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("File? ");
        String file = scanner.nextLine();
        System.out.print("Lower bound? ");
        int lowerBound = Integer.valueOf(scanner.nextLine());
        System.out.print("Upper bound? ");
        int upperBound = Integer.valueOf(scanner.nextLine());
        ArrayList<Integer> list = new ArrayList<>();
        int foundException = 0;
        int numbersFound = 0;
        try (Scanner scannedFile = new Scanner(Paths.get(file))) {
            // we read the file until all lines have been read
            while (scannedFile.hasNextLine()) {
                list.add(Integer.valueOf(scannedFile.nextLine()));
            }
        } catch (Exception e) {
            System.out.println("Reading the file " + e.getMessage() + " failed.");
            foundException = 1;
        }
        if(foundException == 0){
            for(Integer lists:list){
                if(lists >= lowerBound && lists <= upperBound){
                    numbersFound ++;
                }
            }
            System.out.println("Numbers: " + numbersFound);
        }

    }

}
