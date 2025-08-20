package com.example.streammusic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.streammusic.models.Song;
import com.example.streammusic.sharedviewmodel.SongInfo;

import java.util.ArrayList;
import java.util.List;

public class SongListAdapter extends RecyclerView.Adapter<SongListAdapter.SongViewHolder> {

    public interface OnSongClickListener {
        void onSongClick(SongInfo songId);
    }

    private List<Song> songs = new ArrayList<>();
    private final OnSongClickListener listener;

    public SongListAdapter(OnSongClickListener listener) {
        this.listener = listener;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_song, parent, false);
        return new SongViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        Song song = songs.get(position);
        holder.textViewTitle.setText(song.getTitle());

        int totalSeconds = (int) Math.round(song.getDuration());
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        String durationFormatted = String.format("%d:%02d", minutes, seconds);
        holder.textViewDuration.setText(durationFormatted);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSongClick(new SongInfo(song.getId(), song.getTrackNumber()));
            }
        });
    }

    @Override
    public int getItemCount() {
        return songs.size();
    }

    static class SongViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle;
        TextView textViewDuration;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewSongTitle);
            textViewDuration = itemView.findViewById(R.id.textViewSongDuration);
        }
    }
}

