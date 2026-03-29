package com.example.footballmanager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
/**
 * Adapter for ViewPager2 to manage fragments.
 * Creates TeamsFragment, PlayersFragment, and MatchesFragment based on position.
 */
public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(MainActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        switch (position) {

            case 0:
                return new TeamsFragment();

            case 1:
                return new PlayersFragment();

            default:
                return new MatchesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
