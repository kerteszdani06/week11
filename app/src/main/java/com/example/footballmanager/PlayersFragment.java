package com.example.footballmanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

public class PlayersFragment extends Fragment {

    private PlayerRepository repository;
    private PlayerAdapter adapter;

    public PlayersFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlayerAdapter();
        recyclerView.setAdapter(adapter);

        loadPlayers();

        return recyclerView;
    }

    private void loadPlayers() {
        repository = new PlayerRepository();
        DataProvider provider = new DataProvider();

        for (Player p : provider.createSamplePlayers()) repository.add(p);

        List<Player> players = repository.getAll();
        players.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));

        adapter.setData(players);
    }

    // Dynamic search by player name
    public void filterPlayers(String query) {
        List<Player> filtered = repository.filter(player ->
                player.getName().toLowerCase().contains(query.toLowerCase()));
        adapter.setData(filtered);
    }
}
