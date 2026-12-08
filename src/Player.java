public class Player 
{
    private String name;
    private String team;
    private int numGamesPlayed;
    private int plateAppearances;
    private int atBats;
    private int runs;
    private int hits;
    private int doubles;
    private int triples;
    private int homeRuns;
    private int runsBattedIn;
    private int stolenBases;
    private int caughtStealing;
    private int walks;
    private int strikeouts;
    private String playerID;

    public Player(String name, String team, int numGamesPlayed, int plateAppearances, int atBats, int runs, int hits, 
                  int doubles, int triples, int homeRuns, int runsBattedIn, int stolenBases, int caughtStealing,
                  int walks, int strikeouts, String playerID){

        this.name = name;
        this.team = team;
        this.numGamesPlayed = numGamesPlayed;
        this.plateAppearances = plateAppearances;
        this.atBats = atBats;
        this.runs = runs;
        this.hits = hits;
        this.doubles = doubles;
        this.triples = triples;
        this.homeRuns = homeRuns;
        this.runsBattedIn = runsBattedIn;
        this.stolenBases = stolenBases;
        this.caughtStealing = caughtStealing;
        this.walks = walks;
        this.strikeouts = strikeouts;
        this.playerID = playerID;            
                    
    }

    public String getName()
    {
        return name;
    }

    public String getTeam()
    {
        return team;
    }

    public int getNumGamesPlayed()
    {
        return numGamesPlayed;
    }
    
    public int getPlateAppearances()
    {
        return plateAppearances;
    }

    public int getAtBats()
    {
        return atBats;
    }

    public int getRuns()
    {
        return runs;
    }

    public int getHits()
    {
        return hits;
    }

    public int getDoubles()
    {
        return doubles;
    }

    public int getTriples()
    {
        return triples;
    }

    public int getHomeRuns()
    {
        return homeRuns;
    }

    public int getRunsBattedIn()
    {
        return runsBattedIn;
    }

    public int getStolenBases()
    {
        return stolenBases;
    }

    public int getCaughtStealing()
    {
        return caughtStealing;
    }

    public int getWalks()
    {
        return walks;
    }

    public int getStrikeouts()
    {
        return strikeouts;
    }

    public String playerID()
    {
        return playerID;
    }

    public String toString()
    {
        return "";
    }
}