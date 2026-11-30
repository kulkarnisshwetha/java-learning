
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // implement here a program that reads user input
        // until the user enters 9999

        // after that, the program prints the smallest number
        // and its index -- the smallest number
        // might appear multiple times

        ArrayList<Integer> list = new ArrayList<>();
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == 9999) {
                break;
            }
            list.add(input);
        }

        System.out.println("");

        // implement here finding the indices of a number
        int smallestListValue = list.get(0);
        ArrayList<Integer> listOfIndices = new ArrayList<>();
        for(int i = 0; i < list.size(); i++){
            int listValue = list.get(i);
            if(smallestListValue > listValue){
                smallestListValue = listValue;
            }
        }
        for(int i = 0; i < list.size(); i++){
            int svToCheck = list.get(i);
             if(smallestListValue == svToCheck){
                listOfIndices.add(i);
            }
        }
        System.out.println("The smallest number: " + smallestListValue);
        for(int j = 0 ; j < listOfIndices.size(); j++){
            System.out.println("Found at index: " + listOfIndices.get(j));
        }
    }
}