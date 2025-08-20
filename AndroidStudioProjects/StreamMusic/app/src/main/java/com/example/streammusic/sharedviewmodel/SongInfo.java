package com.example.streammusic.sharedviewmodel;

public class SongInfo {
    private String songId;
    private int trackNumber;

    public SongInfo(String songId, int trackNumber) {
        this.songId = songId;
        this.trackNumber = trackNumber;
    }

    public String getSongId() {
        return songId;
    }

    public int getTrackNumber() {
        return trackNumber;
    }
}

