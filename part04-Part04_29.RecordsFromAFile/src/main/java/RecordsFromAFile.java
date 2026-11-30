
import java.nio.file.Paths;
//import java.util.ArrayList;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("File? ");
        String file = scanner.nextLine();

        try (Scanner scannedFile = new Scanner(Paths.get(file))) {
            // we read the file until all lines have been read
            while (scannedFile.hasNextLine()) {
                String nextLine = scannedFile.nextLine();
                String[] dataPart = nextLine.split(",");
                String name = dataPart[0];
                int age = Integer.valueOf(dataPart[1]);
                if(age > 1 || age == 0){
                    System.out.println(name + ", age: " + age + " years");
                }else{
                    System.out.println(name + ", age: " + age + " year");
                }
            }
        } catch (Exception e) {
            System.out.println("Reading the file " + e.getMessage() + " failed.");
        }
    }
}
