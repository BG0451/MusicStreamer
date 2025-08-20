package com.example.streammusic.models;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.List;

public class Song {

    @SerializedName("bookmarkPosition")
    private int bookmarkPosition;

    @SerializedName("id")
    private String id;

    @SerializedName("libraryId")
    private int libraryId;

    @SerializedName("libraryPath")
    private String libraryPath;

    @SerializedName("libraryName")
    private String libraryName;

    @SerializedName("folderId")
    private String folderId;

    @SerializedName("path")
    private String path;

    @SerializedName("title")
    private String title;

    @SerializedName("album")
    private String album;

    @SerializedName("artistId")
    private String artistId;

    @SerializedName("artist")
    private String artist;

    @SerializedName("albumArtistId")
    private String albumArtistId;

    @SerializedName("albumArtist")
    private String albumArtist;

    @SerializedName("albumId")
    private String albumId;

    @SerializedName("hasCoverArt")
    private boolean hasCoverArt;

    @SerializedName("trackNumber")
    private int trackNumber;

    @SerializedName("discNumber")
    private int discNumber;

    @SerializedName("year")
    private int year;

    @SerializedName("duration")
    private double duration;

    @SerializedName("bitRate")
    private int bitRate;

    @SerializedName("sampleRate")
    private int sampleRate;

    @SerializedName("channels")
    private int channels;

    @SerializedName("genre")
    private String genre;

    @SerializedName("tags")
    private Map<String, List<String>> tags;

    @SerializedName("participants")
    private Map<String, List<Participant>> participants;


    public int getBookmarkPosition() {
        return bookmarkPosition;
    }

    public void setBookmarkPosition(int bookmarkPosition) {
        this.bookmarkPosition = bookmarkPosition;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getLibraryId() {
        return libraryId;
    }

    public void setLibraryId(int libraryId) {
        this.libraryId = libraryId;
    }

    public String getLibraryPath() {
        return libraryPath;
    }

    public void setLibraryPath(String libraryPath) {
        this.libraryPath = libraryPath;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public String getFolderId() {
        return folderId;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getArtistId() {
        return artistId;
    }

    public void setArtistId(String artistId) {
        this.artistId = artistId;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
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

    public String getAlbumId() {
        return albumId;
    }

    public void setAlbumId(String albumId) {
        this.albumId = albumId;
    }

    public boolean isHasCoverArt() {
        return hasCoverArt;
    }

    public void setHasCoverArt(boolean hasCoverArt) {
        this.hasCoverArt = hasCoverArt;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    public void setTrackNumber(int trackNumber) {
        this.trackNumber = trackNumber;
    }

    public int getDiscNumber() {
        return discNumber;
    }

    public void setDiscNumber(int discNumber) {
        this.discNumber = discNumber;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public int getBitRate() {
        return bitRate;
    }

    public void setBitRate(int bitRate) {
        this.bitRate = bitRate;
    }

    public int getSampleRate() {
        return sampleRate;
    }

    public void setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public int getChannels() {
        return channels;
    }

    public void setChannels(int channels) {
        this.channels = channels;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Map<String, List<String>> getTags() {
        return tags;
    }

    public void setTags(Map<String, List<String>> tags) {
        this.tags = tags;
    }

    public Map<String, List<Participant>> getParticipants() {
        return participants;
    }

    public void setParticipants(Map<String, List<Participant>> participants) {
        this.participants = participants;
    }

    public static class Participant {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("missing")
        private boolean missing;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public boolean isMissing() { return missing; }
        public void setMissing(boolean missing) { this.missing = missing; }
    }

}

