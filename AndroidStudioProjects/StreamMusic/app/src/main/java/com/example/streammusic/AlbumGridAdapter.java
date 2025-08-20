package com.example.streammusic;

import static com.example.streammusic.api.BaseURL.BASE_API_URL;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.streammusic.R;
import com.example.streammusic.room.AlbumEntity;

import java.util.List;

public class AlbumGridAdapter extends RecyclerView.Adapter<AlbumGridAdapter.AlbumViewHolder> {
    public interface OnAlbumClickListener {
        void onAlbumClick(String albumId);
    }

    private final List<AlbumEntity> albumList;
    private final Context context;
    private final SharedPreferences sharedPreferences;

    private final OnAlbumClickListener listener;

    public AlbumGridAdapter(Context context, List<AlbumEntity> albumList, OnAlbumClickListener listener) {
        this.context = context;
        this.albumList = albumList;
        this.listener = listener;
        this.sharedPreferences = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
    }

    @NonNull
    @Override
    public AlbumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.album_grid_item, parent, false);
        return new AlbumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlbumViewHolder holder, int position) {
        AlbumEntity album = albumList.get(position);
        holder.textViewAlbumName.setText(album.getName());

        String username = sharedPreferences.getString("username", "");
        String subsonicToken = sharedPreferences.getString("subsonicToken", "");
        String subsonicSalt = sharedPreferences.getString("subsonicSalt", "");
        String albumId = album.getId();

        String imageUrl = BASE_API_URL + "rest/getCoverArt?" +
                "u=" + username +
                "&t=" + subsonicToken +
                "&s=" + subsonicSalt +
                "&f=json" +
                "&v=1.8.0" +
                "&c=NavidromeUI" +
                "&id=al-" + albumId +
                "&size=300&square=true";

        Log.i("ImageURL", imageUrl);

        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_album_placeholder)
                .error(R.drawable.ic_album_placeholder)
                .into(holder.imageViewCover);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAlbumClick(albumId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return albumList.size();
    }

    static class AlbumViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewCover;
        TextView textViewAlbumName;

        public AlbumViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewCover = itemView.findViewById(R.id.imageViewCover);
            textViewAlbumName = itemView.findViewById(R.id.textViewAlbumName);
        }
    }
}
