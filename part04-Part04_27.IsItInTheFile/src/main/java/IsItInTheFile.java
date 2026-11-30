
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class IsItInTheFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();
        int foundException = 0;

        ArrayList<String> list = new ArrayList<>();
        try (Scanner scannedFile = new Scanner(Paths.get(file))) {
            // we read the file until all lines have been read
            while (scannedFile.hasNextLine()) {
                list.add(scannedFile.nextLine());
            }
        } catch (Exception e) {
            System.out.println("Reading the file " + e.getMessage() + " failed.");
            foundException = 1;
        }
        if(foundException == 0){
            if (list.contains(searchedFor)) {
                System.out.println("Found!");
            } else {
                System.out.println("Not found.");
            }
        }
    }
}
