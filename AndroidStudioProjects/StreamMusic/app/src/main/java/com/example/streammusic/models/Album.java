package com.example.streammusic.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class Album {

    @SerializedName("id")
    private String id;

    @SerializedName("libraryId")
    private int libraryId;

    @SerializedName("libraryPath")
    private String libraryPath;

    @SerializedName("libraryName")
    private String libraryName;

    @SerializedName("name")
    private String name;

    @SerializedName("albumArtistId")
    private String albumArtistId;

    @SerializedName("albumArtist")
    private String albumArtist;

    @SerializedName("maxYear")
    private int maxYear;

    @SerializedName("minYear")
    private int minYear;

    @SerializedName("date")
    private String date;

    @SerializedName("maxOriginalYear")
    private int maxOriginalYear;

    @SerializedName("minOriginalYear")
    private int minOriginalYear;

    @SerializedName("originalDate")
    private String originalDate;

    @SerializedName("releaseDate")
    private String releaseDate;

    @SerializedName("compilation")
    private boolean compilation;

    @SerializedName("songCount")
    private int songCount;

    @SerializedName("duration")
    private double duration;

    @SerializedName("size")
    private long size;

    @SerializedName("discs")
    private Map<String, String> discs;

    @SerializedName("sortAlbumArtistName")
    private String sortAlbumArtistName;

    @SerializedName("orderAlbumName")
    private String orderAlbumName;

    @SerializedName("orderAlbumArtistName")
    private String orderAlbumArtistName;

    @SerializedName("catalogNum")
    private String catalogNum;

    @SerializedName("mbzAlbumId")
    private String mbzAlbumId;

    @SerializedName("mbzAlbumType")
    private String mbzAlbumType;

    @SerializedName("mbzReleaseGroupId")
    private String mbzReleaseGroupId;

    @SerializedName("explicitStatus")
    private String explicitStatus;

    @SerializedName("externalInfoUpdatedAt")
    private String externalInfoUpdatedAt;

    @SerializedName("genre")
    private String genre;

    @SerializedName("genres")
    private Object genres;

    @SerializedName("tags")
    private Tags tags;

    @SerializedName("participants")
    private Participants participants;

    @SerializedName("missing")
    private boolean missing;

    @SerializedName("importedAt")
    private String importedAt;

    @SerializedName("createdAt")
    private String createdAt;

    @SerializedName("updatedAt")
    private String updatedAt;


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

    public int getMaxYear() {
        return maxYear;
    }

    public void setMaxYear(int maxYear) {
        this.maxYear = maxYear;
    }

    public int getMinYear() {
        return minYear;
    }

    public void setMinYear(int minYear) {
        this.minYear = minYear;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getMaxOriginalYear() {
        return maxOriginalYear;
    }

    public void setMaxOriginalYear(int maxOriginalYear) {
        this.maxOriginalYear = maxOriginalYear;
    }

    public int getMinOriginalYear() {
        return minOriginalYear;
    }

    public void setMinOriginalYear(int minOriginalYear) {
        this.minOriginalYear = minOriginalYear;
    }

    public String getOriginalDate() {
        return originalDate;
    }

    public void setOriginalDate(String originalDate) {
        this.originalDate = originalDate;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isCompilation() {
        return compilation;
    }

    public void setCompilation(boolean compilation) {
        this.compilation = compilation;
    }

    public int getSongCount() {
        return songCount;
    }

    public void setSongCount(int songCount) {
        this.songCount = songCount;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public Map<String, String> getDiscs() {
        return discs;
    }

    public void setDiscs(Map<String, String> discs) {
        this.discs = discs;
    }

    public String getSortAlbumArtistName() {
        return sortAlbumArtistName;
    }

    public void setSortAlbumArtistName(String sortAlbumArtistName) {
        this.sortAlbumArtistName = sortAlbumArtistName;
    }

    public String getOrderAlbumName() {
        return orderAlbumName;
    }

    public void setOrderAlbumName(String orderAlbumName) {
        this.orderAlbumName = orderAlbumName;
    }

    public String getOrderAlbumArtistName() {
        return orderAlbumArtistName;
    }

    public void setOrderAlbumArtistName(String orderAlbumArtistName) {
        this.orderAlbumArtistName = orderAlbumArtistName;
    }

    public String getCatalogNum() {
        return catalogNum;
    }

    public void setCatalogNum(String catalogNum) {
        this.catalogNum = catalogNum;
    }

    public String getMbzAlbumId() {
        return mbzAlbumId;
    }

    public void setMbzAlbumId(String mbzAlbumId) {
        this.mbzAlbumId = mbzAlbumId;
    }

    public String getMbzAlbumType() {
        return mbzAlbumType;
    }

    public void setMbzAlbumType(String mbzAlbumType) {
        this.mbzAlbumType = mbzAlbumType;
    }

    public String getMbzReleaseGroupId() {
        return mbzReleaseGroupId;
    }

    public void setMbzReleaseGroupId(String mbzReleaseGroupId) {
        this.mbzReleaseGroupId = mbzReleaseGroupId;
    }

    public String getExplicitStatus() {
        return explicitStatus;
    }

    public void setExplicitStatus(String explicitStatus) {
        this.explicitStatus = explicitStatus;
    }

    public String getExternalInfoUpdatedAt() {
        return externalInfoUpdatedAt;
    }

    public void setExternalInfoUpdatedAt(String externalInfoUpdatedAt) {
        this.externalInfoUpdatedAt = externalInfoUpdatedAt;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Object getGenres() {
        return genres;
    }

    public void setGenres(Object genres) {
        this.genres = genres;
    }

    public Tags getTags() {
        return tags;
    }

    public void setTags(Tags tags) {
        this.tags = tags;
    }

    public Participants getParticipants() {
        return participants;
    }

    public void setParticipants(Participants participants) {
        this.participants = participants;
    }

    public boolean isMissing() {
        return missing;
    }

    public void setMissing(boolean missing) {
        this.missing = missing;
    }

    public String getImportedAt() {
        return importedAt;
    }

    public void setImportedAt(String importedAt) {
        this.importedAt = importedAt;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }


    public static class Tags {
        @SerializedName("disctotal")
        private List<String> discTotal;

        @SerializedName("media")
        private List<String> media;

        @SerializedName("recordlabel")
        private List<String> recordLabel;

        @SerializedName("releasecountry")
        private List<String> releaseCountry;

        @SerializedName("releasestatus")
        private List<String> releaseStatus;

        @SerializedName("releasetype")
        private List<String> releaseType;

        @SerializedName("tracktotal")
        private List<String> trackTotal;


        public List<String> getDiscTotal() {
            return discTotal;
        }

        public void setDiscTotal(List<String> discTotal) {
            this.discTotal = discTotal;
        }

        public List<String> getMedia() {
            return media;
        }

        public void setMedia(List<String> media) {
            this.media = media;
        }

        public List<String> getRecordLabel() {
            return recordLabel;
        }

        public void setRecordLabel(List<String> recordLabel) {
            this.recordLabel = recordLabel;
        }

        public List<String> getReleaseCountry() {
            return releaseCountry;
        }

        public void setReleaseCountry(List<String> releaseCountry) {
            this.releaseCountry = releaseCountry;
        }

        public List<String> getReleaseStatus() {
            return releaseStatus;
        }

        public void setReleaseStatus(List<String> releaseStatus) {
            this.releaseStatus = releaseStatus;
        }

        public List<String> getReleaseType() {
            return releaseType;
        }

        public void setReleaseType(List<String> releaseType) {
            this.releaseType = releaseType;
        }

        public List<String> getTrackTotal() {
            return trackTotal;
        }

        public void setTrackTotal(List<String> trackTotal) {
            this.trackTotal = trackTotal;
        }
    }

    public static class Participants {
        @SerializedName("albumartist")
        private List<Participant> albumArtist;

        @SerializedName("artist")
        private List<Participant> artist;

        @SerializedName("engineer")
        private List<Participant> engineer;

        @SerializedName("mixer")
        private List<Participant> mixer;

        @SerializedName("producer")
        private List<Participant> producer;

        @SerializedName("conductor")
        private List<Participant> conductor;

        @SerializedName("performer")
        private List<Participant> performer;

        public List<Participant> getAlbumArtist() {
            return albumArtist;
        }

        public void setAlbumArtist(List<Participant> albumArtist) {
            this.albumArtist = albumArtist;
        }

        public List<Participant> getArtist() {
            return artist;
        }

        public void setArtist(List<Participant> artist) {
            this.artist = artist;
        }

        public List<Participant> getEngineer() {
            return engineer;
        }

        public void setEngineer(List<Participant> engineer) {
            this.engineer = engineer;
        }

        public List<Participant> getMixer() {
            return mixer;
        }

        public void setMixer(List<Participant> mixer) {
            this.mixer = mixer;
        }

        public List<Participant> getProducer() {
            return producer;
        }

        public void setProducer(List<Participant> producer) {
            this.producer = producer;
        }

        public List<Participant> getConductor() {
            return conductor;
        }

        public void setConductor(List<Participant> conductor) {
            this.conductor = conductor;
        }

        public List<Participant> getPerformer() {
            return performer;
        }

        public void setPerformer(List<Participant> performer) {
            this.performer = performer;
        }
    }

    public static class Participant {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("missing")
        private boolean missing;

        @SerializedName("subRole")
        private String subRole;


        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public boolean isMissing() {
            return missing;
        }

        public void setMissing(boolean missing) {
            this.missing = missing;
        }

        public String getSubRole() {
            return subRole;
        }

        public void setSubRole(String subRole) {
            this.subRole = subRole;
        }
    }
}
