package com.example.streammusic;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.streammusic.room.AlbumEntity;
import com.example.streammusic.room.AppDatabase;
import com.example.streammusic.sharedviewmodel.SharedViewModel;

import java.util.List;
import java.util.concurrent.Executors;

public class AlbumFragment extends Fragment implements AlbumGridAdapter.OnAlbumClickListener {
    private RecyclerView recyclerView;
    private AlbumGridAdapter adapter;
    private SharedViewModel sharedViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_album, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = view.findViewById(R.id.recyclerViewAlbums);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));

        loadAlbumsFromDatabase();
    }

    private void loadAlbumsFromDatabase() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<AlbumEntity> albums = AppDatabase.getInstance(requireContext())
                    .albumDao().getAllAlbums();

            requireActivity().runOnUiThread(() -> {
                if (albums != null) {
                    adapter = new AlbumGridAdapter(requireContext(), albums, this);
                    recyclerView.setAdapter(adapter);
                } else {
                    Log.w("AlbumFragment", "No albums found in database");
                }
            });
        });
    }

    @Override
    public void onAlbumClick(String albumId) {
        sharedViewModel.selectAlbum(albumId);
        Log.i("AlbumID", albumId);

        ((MenuActivity) requireActivity()).switchToPage(1);
    }
}

