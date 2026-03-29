package com.example.footballmanager;
/**
 * Represents a soccer player.
 * Implements SoccerEntity interface.
 */
public class Player implements SoccerEntity{
    private String id;
    private String name;
    private int age;
    private String nationality;
    private String position;
    private String team;
    private int jerseyNumber;

    private static int counter = 1;
    /**
     * Constructor for Player.
     * Validates name and age.
     */
    public Player(String name, int age, String nationality,
                  String position, String team, int jerseyNumber){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("Player name required");
        }
        if (age < 0){
            throw new IllegalArgumentException("Invalid age");
        }

        this.id = "P" + counter++;
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.position = position;
        this.team = team;
        this.jerseyNumber = jerseyNumber;
    }
    //Getter methods
    @Override
    public String getID(){
        return id;
    }

    @Override
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getNationality(){
        return nationality;
    }

    public String getPosition(){
        return position;
    }

    public String getTeam(){
        return team;
    }

    public int getJerseyNumber(){
        return jerseyNumber;
    }
}
