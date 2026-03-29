package com.example.footballmanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
/**
 * RecyclerView Adapter for displaying a list of soccer players.
 *
 * Responsibilities:
 *  - Holds a list of Player objects.
 *  - Inflates a simple_list_item_2 layout for each player.
 *  - Binds player name and position to the two TextViews.
 *  - Supports dynamic updates via setData().
 *
 * Usage:
 *  - Used in PlayersFragment to display all players.
 */
public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {

    private List<Player> players = new ArrayList<>();

    public void setData(List<Player> players) {
        this.players = players;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.name.setText(player.getName());
        holder.position.setText(player.getPosition());
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView position;

        public PlayerViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(android.R.id.text1);
            position = itemView.findViewById(android.R.id.text2);
        }
    }
}
