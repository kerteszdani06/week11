package com.example.footballmanager;

import java.util.List;
/**
 * Repository for Player entities.
 * Adds method to filter players by team.
 */
public class PlayerRepository extends Repository<Player>{

    public List<Player> filterByTeam(String team){
        return filter(player -> player.getTeam()
                .equalsIgnoreCase(team));
    }
}
