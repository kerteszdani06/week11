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
 * RecyclerView Adapter for displaying a list of soccer matches.
 *
 * Responsibilities:
 *  - Holds a list of Match objects.
 *  - Inflates a simple_list_item_2 layout for each match.
 *  - Binds "homeTeam vs awayTeam" and match date to the TextViews.
 *  - Supports dynamic updates via setData().
 *
 * Usage:
 *  - Used in MatchesFragment to display all matches.
 */
public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {

    private List<Match> matches = new ArrayList<>();

    public void setData(List<Match> matches) {
        this.matches = matches;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.teams.setText(match.getHomeTeam() + " vs " + match.getAwayTeam());
        holder.date.setText(match.getDate());
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView teams;
        TextView date;

        public MatchViewHolder(View itemView) {
            super(itemView);
            teams = itemView.findViewById(android.R.id.text1);
            date = itemView.findViewById(android.R.id.text2);
        }
    }
}
