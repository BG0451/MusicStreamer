package com.example.streammusic;

import static com.example.streammusic.api.BaseURL.BASE_API_URL;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.streammusic.api.MusicApi;
import com.example.streammusic.api.RetrofitInstance;
import com.example.streammusic.models.Song;
import com.example.streammusic.sharedviewmodel.SharedViewModel;
import com.example.streammusic.sharedviewmodel.SongInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlaybackFragment extends Fragment {

    private SharedViewModel sharedViewModel;
    private MusicApi musicApi;
    private ImageView imageViewAlbumCover;
    private TextView textViewSongName;
    private TextView textViewAlbumName;
    private TextView textViewArtistName;
    private ImageButton buttonPlayPause;
    private TextView textViewElapsedTime;
    private TextView textViewRemainingTime;
    private SeekBar seekBarProgress;
    private MediaPlayer mediaPlayer;

    private String currentStreamUrl = null;
    private boolean isPlaying = false;
    private boolean isPrepared = false;
    private List<SongInfo> songInfoList = new ArrayList<>();
    private SongInfo currentSongInfo;

    Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_playback, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        imageViewAlbumCover = view.findViewById(R.id.imageViewAlbumCover);
        textViewSongName = view.findViewById(R.id.textViewSongName);
        textViewAlbumName = view.findViewById(R.id.textViewAlbumName);
        textViewArtistName = view.findViewById(R.id.textViewArtistName);
        buttonPlayPause = view.findViewById(R.id.buttonPlayPause);
        textViewElapsedTime = view.findViewById(R.id.textViewElapsedTime);
        textViewRemainingTime = view.findViewById(R.id.textViewRemainingTime);
        seekBarProgress = view.findViewById(R.id.seekBarProgress);

        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        musicApi = RetrofitInstance.getRetrofitInstance().create(MusicApi.class);

        mediaPlayer = new MediaPlayer();

        sharedViewModel.getSongInfoList().observe(getViewLifecycleOwner(), songInfos -> {
            songInfoList = songInfos != null ? songInfos : new ArrayList<>();
            updatePrevNextButtons();
        });

        sharedViewModel.getSelectedSongInfo().observe(getViewLifecycleOwner(), selectedSong -> {
            currentSongInfo = selectedSong;
            if (currentSongInfo != null) {
                fetchSongById(currentSongInfo.getSongId());
                updatePrevNextButtons();
                Log.i("TrackNumber", "current song change " + selectedSong.getTrackNumber());
            }
        });

        ImageButton buttonPrevious = view.findViewById(R.id.buttonPrevious);
        buttonPrevious.setOnClickListener(v -> {
            if (currentSongInfo == null || songInfoList.isEmpty()) return;

            int currentTrack = currentSongInfo.getTrackNumber();
            int targetTrack = currentTrack - 1;

            for (SongInfo song : songInfoList) {
                if (song.getTrackNumber() == targetTrack) {
                    sharedViewModel.selectSong(song);
                    break;
                }
            }
        });

        ImageButton buttonNext = view.findViewById(R.id.buttonNext);
        buttonNext.setOnClickListener(v -> {
            if (currentSongInfo == null || songInfoList.isEmpty()) return;

            int currentTrack = currentSongInfo.getTrackNumber();
            int targetTrack = currentTrack + 1;

            for (SongInfo song : songInfoList) {
                if (song.getTrackNumber() == targetTrack) {
                    sharedViewModel.selectSong(song);
                    break;
                }
            }
        });



        Log.i("TrackNumber", "onViewCreated call");

        buttonPrevious.setEnabled(false);
        buttonNext.setEnabled(false);

        buttonPlayPause.setOnClickListener(v -> {
            if (currentStreamUrl == null) {
                return;
            }
            if (isPlaying) {
                pausePlayback();
            } else {
                startPlayback();
            }
        });

        seekBarProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            boolean userSeeking = false;

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    textViewElapsedTime.setText(formatTime(progress));
                    int duration = mediaPlayer.getDuration();
                    textViewRemainingTime.setText("-" + formatTime(duration - progress));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                userSeeking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                userSeeking = false;
                if (mediaPlayer != null) {
                    mediaPlayer.seekTo(seekBar.getProgress());
                }
            }
        });

    }

    private void fetchSongById(String songId) {
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String authToken = sharedPreferences.getString("token", "");
        String username = sharedPreferences.getString("username", "");
        String subsonicToken = sharedPreferences.getString("subsonicToken", "");
        String subsonicSalt = sharedPreferences.getString("subsonicSalt", "");

        Call<Song> call = musicApi.getSongById("Bearer " + authToken, songId);
        call.enqueue(new Callback<Song>() {
            @Override
            public void onResponse(Call<Song> call, Response<Song> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Song song = response.body();

                    textViewSongName.setText(song.getTitle());
                    textViewAlbumName.setText(song.getAlbum());
                    textViewArtistName.setText(song.getArtist());

                    String albumCoverUrl = BASE_API_URL + "rest/getCoverArt?"
                            + "u=" + username
                            + "&t=" + subsonicToken
                            + "&s=" + subsonicSalt
                            + "&f=json"
                            + "&v=1.8.0"
                            + "&c=NavidromeUI"
                            + "&id=al-" + song.getAlbumId()
                            + "&size=300&square=true";

                    Glide.with(requireContext())
                            .load(albumCoverUrl)
                            .placeholder(R.drawable.ic_album_placeholder)
                            .error(R.drawable.ic_album_placeholder)
                            .into(imageViewAlbumCover);

                    currentStreamUrl = BASE_API_URL + "rest/stream?"
                            + "u=" + username
                            + "&t=" + subsonicToken
                            + "&s=" + subsonicSalt
                            + "&f=json"
                            + "&v=1.8.0"
                            + "&c=NavidromeUI"
                            + "&id=" + song.getId();

                    resetMediaPlayer();
                }
            }

            @Override
            public void onFailure(Call<Song> call, Throwable t) {
                currentStreamUrl = null;
                textViewSongName.setText("");
                textViewAlbumName.setText("");
                textViewArtistName.setText("");
                imageViewAlbumCover.setImageResource(R.drawable.ic_album_placeholder);
            }
        });
    }

    private void resetMediaPlayer() {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
        }
        mediaPlayer.reset();
        isPlaying = false;
        isPrepared = false;
        buttonPlayPause.setImageResource(R.drawable.play);
    }

    private void startPlayback() {
        try {
            if (!isPrepared) {
                mediaPlayer.reset();
                mediaPlayer.setDataSource(currentStreamUrl);
                mediaPlayer.setOnPreparedListener(mp -> {
                    mp.start();
                    isPlaying = true;
                    buttonPlayPause.setImageResource(R.drawable.pause);
                    handler.post(updateProgressAction);
                });
                mediaPlayer.prepareAsync();
                isPrepared = true;
            } else {
                mediaPlayer.start();
                isPlaying = true;
                buttonPlayPause.setImageResource(R.drawable.pause);
                handler.post(updateProgressAction);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void pausePlayback() {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPlaying = false;
            buttonPlayPause.setImageResource(R.drawable.play);
            handler.removeCallbacks(updateProgressAction);
        }
    }

    private void updatePrevNextButtons() {
        ImageButton buttonPrevious = requireView().findViewById(R.id.buttonPrevious);
        ImageButton buttonNext = requireView().findViewById(R.id.buttonNext);

        int currentIndex = currentSongInfo != null ? currentSongInfo.getTrackNumber() : -1;

        buttonPrevious.setEnabled(currentIndex > 1);
        buttonNext.setEnabled(currentIndex >= 1 && currentIndex < songInfoList.size());
    }


    private final Runnable updateProgressAction = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null && isPlaying) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                int duration = mediaPlayer.getDuration();

                seekBarProgress.setMax(duration);
                seekBarProgress.setProgress(currentPosition);

                textViewElapsedTime.setText(formatTime(currentPosition));
                textViewRemainingTime.setText("-" + formatTime(duration - currentPosition));

                handler.postDelayed(this, 1000);
            }
        }
    };

    private String formatTime(int milliseconds) {
        int totalSeconds = milliseconds / 1000;
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format(Locale.getDefault(), "%d:%02d", minutes, seconds);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}