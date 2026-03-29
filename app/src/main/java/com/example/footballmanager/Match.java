package com.example.footballmanager;
/**
 * Represents a soccer match between two teams.
 * Implements SoccerEntity interface.
 */
public class Match implements SoccerEntity{
    private String id;
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String competition;
    private String date;
    private String stadium;

    private static int counter = 1;
    /**
     * Constructor for Match.
     * Requires both home and away teams.
     */
    public Match(String homeTeam, String awayTeam, String score,
    String competition, String date, String stadium){
        if (homeTeam == null || awayTeam == null)
            throw new IllegalArgumentException("Teams required");
        this.id = "M" + counter++;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.competition = competition;
        this.date = date;
        this.stadium = stadium;
    }
    //Getter methods
    @Override
    public String getID(){
        return id;
    }

    @Override
    public String getName(){
        return homeTeam + " - " + awayTeam;
    }

    public String getHomeTeam(){
        return homeTeam;
    }

    public String getAwayTeam(){
        return awayTeam;
    }

    public String getScore(){
        return score;
    }

    public String getCompetition(){
        return competition;
    }

    public String getDate(){
        return date;
    }

    public String getStadium(){
        return stadium;
    }
}
