package com.example.footballmanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MatchesFragment extends Fragment {

    private MatchRepository repository;
    private MatchAdapter adapter;

    public MatchesFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new MatchAdapter();
        recyclerView.setAdapter(adapter);

        loadMatches();

        return recyclerView;
    }

    private void loadMatches() {
        repository = new MatchRepository();
        DataProvider provider = new DataProvider();

        for (Match m : provider.createSampleMatches()) repository.add(m);

        List<Match> matches = repository.getAll();
        matches.sort((m1, m2) -> m1.getName().compareTo(m2.getName()));

        adapter.setData(matches);
    }

    // Dynamic search by match name (home vs away)
    public void filterMatches(String query) {
        List<Match> filtered = repository.filter(match ->
                match.getName().toLowerCase().contains(query.toLowerCase()));
        adapter.setData(filtered);
    }
}
