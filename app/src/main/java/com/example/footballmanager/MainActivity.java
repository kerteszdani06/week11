package com.example.footballmanager;


/**
 * Main activity that holds the TabLayout and ViewPager2.
 * Sets up three tabs: Teams, Players, Matches.
 * Implements search functionality:
 *   - Detects current tab
 *   - Calls fragment-specific filter methods
 *   - Updates RecyclerView dynamically
 */
import android.os.Bundle;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        // Set adapter
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Attach TabLayout to ViewPager
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Teams"); break;
                case 1: tab.setText("Players"); break;
                case 2: tab.setText("Matches"); break;
            }
        }).attach();

        setupSearch();
    }

    private void setupSearch() {
        SearchView searchView = findViewById(R.id.searchView);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                int currentTab = viewPager.getCurrentItem();

                switch (currentTab) {
                    case 0: // Teams tab
                        TeamsFragment teamsFragment = (TeamsFragment) getSupportFragmentManager()
                                .findFragmentByTag("f" + currentTab);
                        if (teamsFragment != null) {
                            teamsFragment.filterTeams(newText);
                        }
                        break;

                    case 1: // Players tab
                        PlayersFragment playersFragment = (PlayersFragment) getSupportFragmentManager()
                                .findFragmentByTag("f" + currentTab);
                        if (playersFragment != null) {
                            playersFragment.filterPlayers(newText);
                        }
                        break;

                    case 2: // Matches tab
                        MatchesFragment matchesFragment = (MatchesFragment) getSupportFragmentManager()
                                .findFragmentByTag("f" + currentTab);
                        if (matchesFragment != null) {
                            matchesFragment.filterMatches(newText);
                        }
                        break;
                }

                return true;
            }
        });
    }
}