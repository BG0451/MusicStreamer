package com.example.streammusic;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MenuActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNavigationView;
    private MenuPagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewPager = findViewById(R.id.viewPager);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        pagerAdapter = new MenuPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                switch (position) {
                    case 0: bottomNavigationView.setSelectedItemId(R.id.album); break;
                    case 1: bottomNavigationView.setSelectedItemId(R.id.playlist); break;
                    case 2: bottomNavigationView.setSelectedItemId(R.id.playback); break;
                    case 3: bottomNavigationView.setSelectedItemId(R.id.user); break;
                }
            }
        });

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.album:
                    viewPager.setCurrentItem(0);
                    return true;
                case R.id.playlist:
                    viewPager.setCurrentItem(1);
                    return true;
                case R.id.playback:
                    viewPager.setCurrentItem(2);
                    return true;
                case R.id.user:
                    viewPager.setCurrentItem(3);
                    return true;
            }
            return false;
        });
    }

    public void switchToPage(int pageIndex) {
        if (viewPager != null) {
            viewPager.setCurrentItem(pageIndex, true);
        }
    }
}

