package com.example.streammusic.sharedviewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<String> selectedAlbumId = new MutableLiveData<>();
    private final MutableLiveData<SongInfo> selectedSongInfo = new MutableLiveData<>();
    private final MutableLiveData<List<SongInfo>> songIdList = new MutableLiveData<>();
    private final MutableLiveData<List<SongInfo>> songInfoList = new MutableLiveData<>();

    public void selectAlbum(String albumId) {
        selectedAlbumId.setValue(albumId);
    }

    public LiveData<String> getSelectedAlbumId() {
        return selectedAlbumId;
    }

    public void selectSong(SongInfo songId) {
        selectedSongInfo.setValue(songId);
    }

    public LiveData<SongInfo> getSelectedSongInfo() {
        return selectedSongInfo;
    }


    public void setSongInfoList(List<SongInfo> infoList) {
        songInfoList.setValue(infoList);
    }

    public LiveData<List<SongInfo>> getSongInfoList() {
        return songInfoList;
    }
}



