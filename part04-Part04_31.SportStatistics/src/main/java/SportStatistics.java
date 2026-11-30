
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Filename:");
        String file = scan.nextLine();

        System.out.println("Team:");
        String team = scan.nextLine();

        int playedCount = 0;
        int numOfWins = 0;
        int numOfLosses = 0;

        ArrayList<String> sportStatistics = new ArrayList<>();
        try (Scanner scannedFile = new Scanner(Paths.get(file))) {
            // we read the file until all lines have been read
            while (scannedFile.hasNextLine()) {
                String nextLine = scannedFile.nextLine();
                String[] dataPart = nextLine.split(",");
                String hostingTeamName = dataPart[0];
                String visitingTeamName = dataPart[1];
                int homeTeamPoints = Integer.valueOf(dataPart[2]);
                int visitingTeamPoints = Integer.valueOf(dataPart[3]);
                if(hostingTeamName.equals(team) || visitingTeamName.equals(team)){
                    playedCount++;
                }
                if(hostingTeamName.equals(team) && homeTeamPoints > visitingTeamPoints){
                    numOfWins++;
                }else if(hostingTeamName.equals(team) && homeTeamPoints < visitingTeamPoints){
                    numOfLosses++;
                }
                if(visitingTeamName.equals(team) && homeTeamPoints < visitingTeamPoints){
                    numOfWins++;
                }else if(visitingTeamName.equals(team) && homeTeamPoints > visitingTeamPoints){
                    numOfLosses++;
                }
            }
        } catch (Exception e) {
            System.out.println("Reading the file " + e.getMessage() + " failed.");
        }
        System.out.println("Games: " + playedCount);
        System.out.println("Wins: " + numOfWins);
        System.out.println("Losses: " + numOfLosses);
    }

}
