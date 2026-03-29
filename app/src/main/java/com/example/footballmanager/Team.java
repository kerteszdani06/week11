package com.example.footballmanager;
/**
 * Represents a soccer team.
 * Implements SoccerEntity interface.
 */
public class Team implements SoccerEntity{
    private String id;
    private String name;
    private String  country;
    private String league;
    private String stadium;
    private int foundedYear;

    private static int counter = 1;
    /**
     * Constructor for Team.
     * Validates that name is not empty.
     */
    public Team(String name, String country, String league, String stadium, int foundedYear){
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Team name required");
        this.id = "T" + counter++;
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }
    //Returns id
    @Override
    public String getID(){
        return id;
    }
    //Returns name of the team
    @Override
    public String getName(){
        return name;
    }
    //Returns country of the team
    public String getCountry(){
        return country;
    }
    //Returns the league of the team
    public String getLeague(){
        return league;
    }
    //Returns the stadium of the team
    public String getStadium(){
        return stadium;
    }
    //Returns the founding year
    public int getFoundedYear(){
        return foundedYear;
    }
}
