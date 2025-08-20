package com.example.streammusic;

import static com.example.streammusic.api.BaseURL.BASE_API_URL;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.streammusic.api.MusicApi;
import com.example.streammusic.api.RetrofitInstance;
import com.example.streammusic.models.Song;
import com.example.streammusic.sharedviewmodel.SharedViewModel;
import com.example.streammusic.sharedviewmodel.SongInfo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlaylistFragment extends Fragment implements SongListAdapter.OnSongClickListener {

    private SharedViewModel sharedViewModel;
    private TextView albumTextView;
    private TextView artistTextView;
    private ImageView imageViewAlbumCover;
    private SongListAdapter adapter;
    List<SongInfo> songIds;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_playlist, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        albumTextView = view.findViewById(R.id.textViewAlbumName);
        artistTextView = view.findViewById(R.id.textViewArtistName);
        imageViewAlbumCover = view.findViewById(R.id.imageViewAlbumCover);

        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        sharedViewModel.getSelectedAlbumId().observe(getViewLifecycleOwner(), albumId -> {
            if (albumId != null) {
                fetchSongsForAlbum(albumId);
            }
        });

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewSongs);
        adapter = new SongListAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);
    }

    private void fetchSongsForAlbum(String albumId) {
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String authToken = sharedPreferences.getString("token", "");
        String username = sharedPreferences.getString("username", "");
        String subsonicToken = sharedPreferences.getString("subsonicToken", "");
        String subsonicSalt = sharedPreferences.getString("subsonicSalt", "");

        MusicApi musicApi = RetrofitInstance.getRetrofitInstance().create(MusicApi.class);

        Call<List<Song>> call = musicApi.getSongList("Bearer " + authToken, albumId);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Song>> call, Response<List<Song>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    List<Song> songs = response.body();

                    songs.sort(Comparator.comparingInt(Song::getTrackNumber));

                    songIds = new ArrayList<>();
                    for (Song song : songs) {
                        songIds.add(new SongInfo(song.getId(), song.getTrackNumber()));
                    }

                    String albumName = songs.get(0).getAlbum();
                    String artistName = songs.get(0).getArtist();
                    if (albumName != null && !albumName.isEmpty()) {
                        albumTextView.setText(albumName);
                        artistTextView.setText(artistName);

                        String albumCoverUrl = BASE_API_URL + "rest/getCoverArt?" +
                                "u=" + username +
                                "&t=" + subsonicToken +
                                "&s=" + subsonicSalt +
                                "&f=json" +
                                "&v=1.8.0" +
                                "&c=NavidromeUI" +
                                "&id=al-" + albumId +
                                "&size=300&square=true";

                        Glide.with(requireContext())
                                .load(albumCoverUrl)
                                .placeholder(R.drawable.ic_album_placeholder)
                                .error(R.drawable.ic_album_placeholder)
                                .into(imageViewAlbumCover);
                    } else {
                        albumTextView.setText("Songs found");
                        artistTextView.setText("");
                        imageViewAlbumCover.setImageResource(R.drawable.ic_album_placeholder);
                        adapter.setSongs(Collections.emptyList());
                    }
                    adapter.setSongs(songs);
                } else {
                    albumTextView.setText("Songs not found");
                    artistTextView.setText("");
                    imageViewAlbumCover.setImageResource(R.drawable.ic_album_placeholder);
                    adapter.setSongs(Collections.emptyList());
                }
            }

            @Override
            public void onFailure(Call<List<Song>> call, Throwable t) {
                albumTextView.setText("Songs not found");
                artistTextView.setText("");
                imageViewAlbumCover.setImageResource(R.drawable.ic_album_placeholder);
                adapter.setSongs(Collections.emptyList());
            }
        });
    }

    @Override
    public void onSongClick(SongInfo songId) {
        sharedViewModel.selectSong(songId);
        sharedViewModel.setSongInfoList(songIds);

        if (getActivity() instanceof MenuActivity) {
            ((MenuActivity) getActivity()).switchToPage(2);

        }
    }
}