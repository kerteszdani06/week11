package com.example.footballmanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TeamsFragment extends Fragment {

    private TeamRepository repository;
    private TeamAdapter adapter;

    public TeamsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new TeamAdapter();
        recyclerView.setAdapter(adapter);

        loadTeams();

        return recyclerView;
    }

    private void loadTeams() {
        repository = new TeamRepository();
        DataProvider provider = new DataProvider();

        for (Team t : provider.createSampleTeams()) repository.add(t);

        List<Team> teams = repository.getAll();
        teams.sort((t1, t2) -> t1.getName().compareTo(t2.getName()));

        adapter.setData(teams);
    }

    // Dynamic search by team name
    public void filterTeams(String query) {
        List<Team> filtered = repository.filter(team ->
                team.getName().toLowerCase().contains(query.toLowerCase()));
        adapter.setData(filtered);
    }
}
