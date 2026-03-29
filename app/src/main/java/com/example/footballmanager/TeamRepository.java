package com.example.footballmanager;

import java.util.List;
/**
 * Repository for Team entities.
 * Adds method to filter by league.
 */
public class TeamRepository extends Repository<Team>{

    public List<Team> filterByLeague(String league){
        return filter(team -> team.getLeague()
                .equalsIgnoreCase(league));
    }
}
