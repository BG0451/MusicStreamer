package com.example.streammusic;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MenuPagerAdapter extends FragmentStateAdapter {

    public MenuPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new AlbumFragment();
            case 1: return new PlaylistFragment();
            case 2: return new PlaybackFragment();
            case 3: return new UserFragment();
            default: return new AlbumFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}

