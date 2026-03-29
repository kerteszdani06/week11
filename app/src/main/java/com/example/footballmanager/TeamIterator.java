package com.example.footballmanager;

import java.util.List;
/**
 * Custom iterator for Team list.
 * Demonstrates custom traversal instead of for-each loop.
 */
public class TeamIterator implements CustomIterator<Team>{
    private List<Team> teams;
    private int position = 0;

    public TeamIterator(List<Team> teams){
        this.teams = teams;
    }

    @Override
    public boolean hasNext(){
        return position < teams.size();
    }

    @Override
    public Team next(){
        if(!hasNext())
            throw new IndexOutOfBoundsException();
        return teams.get(position++);
    }
}
