package com.example.streammusic.room;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "album")
public class AlbumEntity {

    @PrimaryKey
    @NonNull
    private String id;

    private String name;

    private String albumArtistId;

    private String albumArtist;

    private int songCount;

    public AlbumEntity(@NonNull String id, String name, String albumArtistId, String albumArtist, int songCount) {
        this.id = id;
        this.name = name;
        this.albumArtistId = albumArtistId;
        this.albumArtist = albumArtist;
        this.songCount = songCount;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlbumArtistId() {
        return albumArtistId;
    }

    public void setAlbumArtistId(String albumArtistId) {
        this.albumArtistId = albumArtistId;
    }

    public String getAlbumArtist() {
        return albumArtist;
    }

    public void setAlbumArtist(String albumArtist) {
        this.albumArtist = albumArtist;
    }

    public int getSongCount() {
        return songCount;
    }

    public void setSongCount(int songCount) {
        this.songCount = songCount;
    }
}
