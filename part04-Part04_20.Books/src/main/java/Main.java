import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<BooksInformation> infos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Title: ");
            String bookTitle = scanner.nextLine();
            if(bookTitle.isEmpty()){
                break;
            }

            System.out.print("Pages: ");
            int numOfPages = Integer.valueOf(scanner.nextLine());
            System.out.print("Publication year: ");
            int pubYear = Integer.valueOf(scanner.nextLine());
            infos.add(new BooksInformation(bookTitle, numOfPages, pubYear));

        }
        System.out.println("");
        System.out.print("What information will be printed? ");
        String whatToPrint = scanner.nextLine();
        for(BooksInformation info: infos){
            if(whatToPrint.equals("everything")){
                System.out.println(info.toString());
            }
            else if(whatToPrint.equals("name")){
                System.out.println(info.getTitle());
            }
            else if(whatToPrint.equals("publicaiton year")){
                System.out.println(info.getPubYear());
            }
            else if(whatToPrint.equals("pages")){
                System.out.println(info.getNumofPages());
            }
        }

    }
}
