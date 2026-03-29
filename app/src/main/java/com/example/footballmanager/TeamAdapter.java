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
 * RecyclerView Adapter for displaying a list of soccer teams.
 *
 * Responsibilities:
 *  - Holds a list of Team objects.
 *  - Inflates a simple_list_item_2 layout for each team.
 *  - Binds team name and league to the two TextViews.
 *  - Supports dynamic updates via setData().
 *
 * Usage:
 *  - Used in TeamsFragment to display all teams.
 */
public class TeamAdapter
        extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {

    private List<Team> teams = new ArrayList<>();

    public void setData(List<Team> teams) {

        this.teams = teams;

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2,
                        parent,
                        false);

        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull TeamViewHolder holder,
            int position) {

        Team team = teams.get(position);

        holder.name.setText(team.getName());
        holder.league.setText(team.getLeague());
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    static class TeamViewHolder
            extends RecyclerView.ViewHolder {

        TextView name;
        TextView league;

        public TeamViewHolder(View itemView) {

            super(itemView);

            name = itemView.findViewById(android.R.id.text1);

            league = itemView.findViewById(android.R.id.text2);
        }
    }
}
