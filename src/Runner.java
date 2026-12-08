import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Runner 
{
    public static void main(String[] args) throws Exception
    {
        System.out.println("Welcome to the Baseball Analyzer!");
        System.out.println("We will analyze the 2025 season.");

        ArrayList<Player> players = new ArrayList<Player>();
        File file = new File("PlayerList.csv");
        Scanner input = new Scanner(file);

        String header = input.nextLine();
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] data = line.split(",");

            String name = data[0];
            String team = data[1];
            int numGamesPlayed = Integer.parseInt(data[2]);
            int plateAppearances = Integer.parseInt(data[3]);
            int atBats = Integer.parseInt(data[4]);
            int runs = Integer.parseInt(data[5]);
            int hits = Integer.parseInt(data[6]);
            int doubles = Integer.parseInt(data[7]);
            int triples = Integer.parseInt(data[8]);
            int homeRuns = Integer.parseInt(data[9]);
            int runsBattedIn = Integer.parseInt(data[10]);
            int stolenBases = Integer.parseInt(data[11]);
            int caughtStealing = Integer.parseInt(data[12]);
            int walks = Integer.parseInt(data[13]);
            int strikeouts = Integer.parseInt(data[14]);
            String playerID = data[15];

            players.add(new Player(name, team, numGamesPlayed, plateAppearances, atBats, runs, hits, 
                doubles, triples, homeRuns, runsBattedIn, stolenBases, caughtStealing, walks, strikeouts, playerID));

        }
        
        Scanner userInput = new Scanner(System.in);
        ArrayList<String> teams = loadTeams(players);
        
        int response = -1;
        while (response != 0)
        {
            printMenu();
            response = userInput.nextInt();

            if (response == 1)
            {
                int[] teamABs = new int[teams.size()];
                int[] teamHits = new int[teams.size()];
                for (int i = 0; i < teams.size(); i++)
                {
                    for (Player player : players)
                    {
                        if (player.getTeam().equals(teams.get(i)))
                        {
                            teamABs[i] += player.getAtBats();
                            teamHits[i] += player.getHits();
                        }
                    }
                }

                double[] teamAverages = new double[teams.size()];
                for (int i = 0; i < teams.size(); i++)
                {
                    teamAverages[i] = teamHits[i]/(double)(teamABs[i]);
                }

                double maxAverage = 0;
                int maxAverageIndex = 0;
                for (int i = 0; i < teams.size(); i++)
                {
                    if (teamAverages[i] > maxAverage)
                    {
                        maxAverage = teamAverages[i];
                        maxAverageIndex = i;
                    }
                }

                System.out.println(teams.get(maxAverageIndex));
                System.out.println(teamAverages[maxAverageIndex]);
            
            }
            else if (response == 2)
            {
                int maxHomeRuns = 0;
                for (Player player : players)
                {
                    if (player.getHomeRuns() > maxHomeRuns)
                    {
                        maxHomeRuns = player.getHomeRuns();
                    }
                }
            
                for (int i = 0; i < players.size(); i++)
                {
                    if (players.get(i).getHomeRuns() == maxHomeRuns)
                    {
                        System.out.println(players.get(i).getName());
                    }
                }
            }

            else if (response == 3)
            {
                int maxWalks = 0;
                for (Player player : players)
                {
                    if (player.getWalks() > maxWalks)
                    {
                        maxWalks = player.getWalks();
                    }
                }

                for (int i = 0; i < players.size(); i++)
                {
                    if (players.get(i).getWalks() == maxWalks)
                    {
                        System.out.println(players.get(i).getName());
                    }
                }
            }

            else if (response == 4)
            {
                int[] teamStolenBases = new int[teams.size()];
                for (int i = 0; i < teams.size(); i++)
                {
                    for (Player player : players)
                    {
                        if (player.getTeam().equals(teams.get(i)))
                        {
                            teamStolenBases[i] += player.getStolenBases();
                        }
                    }
                }

                int index = 0;
                int maxSBs = teamStolenBases[0];
                for (int i = 0; i < teams.size(); i++)
                {
                    if (teamStolenBases[i] > maxSBs)
                    {
                        maxSBs = teamStolenBases[i];
                        index = i;
                    }
                }
                System.out.println(teams.get(index));
            }
        
            else if (response == 5)
            {
                int[] teamStrikeouts = new int[teams.size()];
                for (int i = 0; i < teams.size(); i++)
                {
                    for (Player player : players)
                    {
                        if (player.getTeam().equals(teams.get(i)))
                        {
                            teamStrikeouts[i] += player.getStrikeouts();
                        }
                    }
                }

                int index = 0;
                int minStrikeouts = teamStrikeouts[0];
                for (int i = 0; i < teams.size(); i++)
                {
                    if (teamStrikeouts[i] < minStrikeouts)
                    {
                        minStrikeouts = teamStrikeouts[i];
                        index = i;
                    }
                }
                System.out.println(teams.get(index));
                System.out.println(teamStrikeouts[index]);
            }
            else if (response == 6)
            {
                boolean validInput = false;
                while(!validInput)
                {
                    printMoreOptions();
                    response = userInput.nextInt();

                    if (response == 7)
                    {
                        validInput = true;
                        int[] playerABs = new int[players.size()];
                        int[] playerTBs = new int[players.size()];
                        double[] slgPcts = new double[players.size()];

                        for (int i = 0; i < players.size(); i++)
                        {
                            playerABs[i] = players.get(i).getAtBats();
                            playerTBs[i] = (players.get(i).getHits()) + players.get(i).getDoubles() +
                                            (2 * players.get(i).getTriples()) + (3 * players.get(i).getHomeRuns());
                            slgPcts[i] = playerTBs[i]/(double)playerABs[i];                          
                        }

                        String[] names = new String[teams.size()];
                        double[] highestSlgPcts = new double[teams.size()];
                        
                        for (int i = 0; i < teams.size(); i++)
                        {
                            double highestSlgPct = -1;
                            for (int j = 0; j < players.size(); j++)
                            {
                                if ((players.get(j).getPlateAppearances() >= 200) && (slgPcts[j] > highestSlgPct) && 
                                    players.get(j).getTeam().equals(teams.get(i)))
                                {
                                    names[i] = players.get(j).getName();
                                    highestSlgPcts[i] = slgPcts[j];
                                    highestSlgPct = slgPcts[j];
                                }
                            }
                        }
                        for (int i = 0; i < teams.size(); i++)
                        {
                            System.out.println("Team: " + teams.get(i));
                            System.out.println(names[i] + ": " + String.format("%.3f",highestSlgPcts[i]));
                        }
                    }
                    else if (response == 8)
                    {
                        validInput = true;
                        String[] fivePlayers = new String[5];
                        userInput.nextLine();
                        System.out.println("Choose 5 players");
                        for (int i = 0; i < 5; i++)
                        {
                            System.out.print("Player " + (i+1) + ": ");
                            String name = userInput.nextLine();
                            fivePlayers[i] = name;
                        }
                        
                        double maxBA = -1;
                        String maxBAName = "";
                        for (int i = 0; i < players.size(); i++)
                        {
                            for (int j = 0; j < fivePlayers.length; j++)
                            {
                                if (players.get(i).getName().equals(fivePlayers[j]) && 
                                (players.get(i).getHits()/(double)(players.get(i).getAtBats()) > maxBA))
                                {
                                    maxBA = players.get(i).getHits()/(double)(players.get(i).getAtBats());
                                    maxBAName = players.get(i).getName();
                                }
                            }
                        }

                        double maxSLGPct = -1;
                        String maxSLGName = "";
                        for (int i = 0; i < players.size(); i++)
                        {
                            for (int j = 0; j < fivePlayers.length; j++)
                            {
                                if (players.get(i).getName().equals(fivePlayers[j]) && 
                                ((players.get(i).getHits()) + players.get(i).getDoubles() +
                                (2 * players.get(i).getTriples()) + (3 * players.get(i).getHomeRuns()))/
                                (double)(players.get(i).getAtBats()) > maxSLGPct)
                                {
                                    maxSLGPct = (((players.get(i).getHits()) + players.get(i).getDoubles() +
                                                (2 * players.get(i).getTriples()) + (3 * players.get(i).getHomeRuns()))/
                                                (double)(players.get(i).getAtBats()));
                                    maxSLGName = players.get(i).getName();
                                }
                            }
                        }

                        int maxHRs = -1;
                        String maxHRName = "";
                        for (int i = 0; i < players.size(); i++)
                        {
                            for (int j = 0; j < fivePlayers.length; j++)
                            {
                                if (players.get(i).getName().equals(fivePlayers[j]) && 
                                (players.get(i).getHomeRuns()) > maxHRs)
                                {
                                    maxHRs = players.get(i).getHomeRuns();
                                    maxHRName = players.get(i).getName();
                                }
                            }
                        }

                        int maxRBIs = -1;
                        String maxRBIName = "";
                        for (int i = 0; i < players.size(); i++)
                        {
                            for (int j = 0; j < fivePlayers.length; j++)
                            {
                                if (players.get(i).getName().equals(fivePlayers[j]) && 
                                (players.get(i).getRunsBattedIn()) > maxRBIs)
                                {
                                    maxRBIs = players.get(i).getRunsBattedIn();
                                    maxRBIName = players.get(i).getName();
                                }
                            }
                        }

                        System.out.println("Highest batting average: " + maxBAName + " (" + maxBA + ")");
                        System.out.println("Highest slugging percentage: " + maxSLGName + " (" + maxSLGPct + ")");
                        System.out.println("Most home runs: " + maxHRName + " (" + maxHRs + ")");
                        System.out.println("Most runs batted in: " + maxRBIName + " (" + maxRBIs + ")");

                    }
                    else if (response == 9)
                    {
                        validInput = true;
                        System.out.print("Enter a stat (G, PA, AB, R, H, 2B, 3B, HR, RBI, SB, CS, BB, K): ");
                        userInput.nextLine();
                        String statLine = userInput.nextLine();

                        if (statLine.equalsIgnoreCase("G") || statLine.equalsIgnoreCase("Games"))
                        {
                            double meanGamesPlayed = 0;
                            int qualifiedCount = 0;
                            for (Player player : players)
                            {
                                if (player.getPlateAppearances() >= 200)
                                {
                                    meanGamesPlayed += player.getNumGamesPlayed();
                                    qualifiedCount++;
                                }
                            }
                            meanGamesPlayed /= qualifiedCount;

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                if (player.getPlateAppearances() >= 200)
                                {
                                    sumSquaredDiffs += Math.pow((player.getNumGamesPlayed() - meanGamesPlayed),2);
                                }
                            }

                            double standardDeviationGames = Math.sqrt(sumSquaredDiffs/qualifiedCount);

                            System.out.printf("Mean Games Played: %.2f%n", meanGamesPlayed);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationGames);
                        }
                        else if (statLine.equalsIgnoreCase("PA") || statLine.equalsIgnoreCase("Plate appearances"))
                        {
                            double meanPlateAppearances = 0;
                            for (Player player : players)
                            {
                                meanPlateAppearances += player.getPlateAppearances();
                            }
                            meanPlateAppearances /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getPlateAppearances() - meanPlateAppearances),2);
                            }

                            double standardDeviationPlateAppearances = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Plate Appearances: %.2f%n", meanPlateAppearances);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationPlateAppearances);
                        }
                        else if (statLine.equalsIgnoreCase("AB") || statLine.equalsIgnoreCase("At bats"))
                        {
                            double meanAtBats = 0;
                            for (Player player : players)
                            {
                                meanAtBats += player.getAtBats();
                            }
                            meanAtBats /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getAtBats() - meanAtBats),2);
                            }

                            double standardDeviationAtBats = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean At Bats: %.2f%n", meanAtBats);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationAtBats);
                        }
                        else if (statLine.equalsIgnoreCase("R") || statLine.equalsIgnoreCase("Runs"))
                        {
                            double meanRuns = 0;
                            for (Player player : players)
                            {
                                meanRuns += player.getRuns();
                            }
                            meanRuns /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getRuns() - meanRuns),2);
                            }

                            double standardDeviationRuns = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Runs: %.2f%n", meanRuns);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationRuns);
                        }
                        else if (statLine.equalsIgnoreCase("H") || statLine.equalsIgnoreCase("Hits"))
                        {
                            double meanHits = 0;
                            for (Player player : players)
                            {
                                meanHits += player.getHits();
                            }
                            meanHits /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getHits() - meanHits),2);
                            }

                            double standardDeviationHits = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Hits: %.2f%n", meanHits);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationHits);
                        }
                        else if (statLine.equalsIgnoreCase("2B") || statLine.equalsIgnoreCase("Doubles"))
                        {
                            double meanDoubles = 0;
                            for (Player player : players)
                            {
                                meanDoubles += player.getDoubles();
                            }
                            meanDoubles /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getDoubles() - meanDoubles),2);
                            }

                            double standardDeviationDoubles = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Doubles: %.2f%n", meanDoubles);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationDoubles);
                        }
                        else if (statLine.equalsIgnoreCase("3B") || statLine.equalsIgnoreCase("Triples"))
                        {
                            double meanTriples = 0;
                            for (Player player : players)
                            {
                                meanTriples += player.getTriples();
                            }
                            meanTriples /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getTriples() - meanTriples),2);
                            }

                            double standardDeviationTriples = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Triples: %.2f%n", meanTriples);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationTriples);
                        }
                        else if (statLine.equalsIgnoreCase("HR") || statLine.equalsIgnoreCase("Home runs"))
                        {
                            double meanHomeRuns = 0;
                            for (Player player : players)
                            {
                                meanHomeRuns += player.getHomeRuns();
                            }
                            meanHomeRuns /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getHomeRuns() - meanHomeRuns),2);
                            }

                            double standardDeviationHomeRuns = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Home Runs: %.2f%n", meanHomeRuns);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationHomeRuns);
                        }
                        else if (statLine.equalsIgnoreCase("RBI") || statLine.equalsIgnoreCase("Runs batted in"))
                        {
                            double meanRBIs = 0;
                            for (Player player : players)
                            {
                                meanRBIs += player.getRunsBattedIn();
                            }
                            meanRBIs /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getRunsBattedIn() - meanRBIs),2);
                            }

                            double standardDeviationRBIs = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Runs Batted In: %.2f%n", meanRBIs);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationRBIs);
                        }
                        else if (statLine.equalsIgnoreCase("SB") || statLine.equalsIgnoreCase("Stolen bases"))
                        {
                            double meanSBs = 0;
                            for (Player player : players)
                            {
                                meanSBs += player.getStolenBases();
                            }
                            meanSBs /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getStolenBases() - meanSBs),2);
                            }

                            double standardDeviationSBs = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Stolen Bases: %.2f%n", meanSBs);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationSBs);
                        }
                        else if (statLine.equalsIgnoreCase("CS") || statLine.equalsIgnoreCase("Caught stealing"))
                        {
                            double meanCaughtStealing = 0;
                            for (Player player : players)
                            {
                                meanCaughtStealing += player.getCaughtStealing();
                            }
                            meanCaughtStealing /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getCaughtStealing() - meanCaughtStealing),2);
                            }

                            double standardDeviationCaughtStealing = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Caught Stealing: %.2f%n", meanCaughtStealing);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationCaughtStealing);
                        }
                        else if (statLine.equalsIgnoreCase("BB") || statLine.equalsIgnoreCase("Walks"))
                        {
                            double meanWalks = 0;
                            for (Player player : players)
                            {
                                meanWalks += player.getWalks();
                            }
                            meanWalks /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getWalks() - meanWalks),2);
                            }

                            double standardDeviationWalks = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Walks: %.2f%n", meanWalks);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationWalks);
                        }
                        else if (statLine.equalsIgnoreCase("K") || statLine.equalsIgnoreCase("Strikeouts"))
                        {
                            double meanStrikeouts = 0;
                            for (Player player : players)
                            {
                                meanStrikeouts += player.getStrikeouts();
                            }
                            meanStrikeouts /= players.size();

                            double sumSquaredDiffs = 0;
                            for (Player player : players)
                            {
                                sumSquaredDiffs += Math.pow((player.getStrikeouts() - meanStrikeouts),2);
                            }

                            double standardDeviationStrikeouts = Math.sqrt(sumSquaredDiffs/players.size());

                            System.out.printf("Mean Strikeouts: %.2f%n", meanStrikeouts);
                            System.out.printf("Standard Deviation: %.2f%n", standardDeviationStrikeouts);
                        }
                    }
                    else if (response == 10)
                    {
                        validInput = true;
                    }
                    else
                    {
                        System.out.println("This is not one of the options, please try again.");
                    }
                }
            }
            else if (response == 0)
            {
                System.out.println("Thank you for using the Baseball Analyzer!");
            }
            else
            {
                System.out.println("This is not one of the options, please try again.");
            }
        }
        userInput.close();
        input.close();
    }
    
    public static void printMenu()
    {
        System.out.println("What would you like to do? Here are your options:");
        System.out.println("Type the number for the option of your choice.");
        System.out.println("");
        System.out.println("1. Find the team with the highest batting average");
        System.out.println("2. Find the league home run leader");
        System.out.println("3. Find the player with the most walks");
        System.out.println("4. Find the team with the most stolen bases");
        System.out.println("5. Find the team with the fewest total strikeouts");
        System.out.println("6. Show more options");
        System.out.println("0. Stop");
    }
    
    public static void printMoreOptions()
    {
        System.out.println();
        System.out.println("7. Find the person with the highest slugging percentage on each team");
        System.out.println("8. Choose 5 players of your choice and analyze them");
        System.out.println("9. Find the mean and standard deviation of a stat of your choice");
        System.out.println("10. Go back"); //if 10 typed, printMenu()
    }

    /**
     * 
     * @param players the list of Player objects to take names from
     * @return ArrayList containing each unique team found among the players
    */
    public static ArrayList<String> loadTeams(ArrayList<Player> players) 
    {
        ArrayList<String> teams = new ArrayList<String>();
        for (Player player : players)
        {
            // Only add each team once
            if (!teams.contains(player.getTeam()))
            {
                teams.add(player.getTeam());
            }
        }
        return teams;
    }
}