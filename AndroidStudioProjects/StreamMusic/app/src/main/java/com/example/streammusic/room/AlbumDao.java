package com.example.streammusic.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AlbumDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<AlbumEntity> albums);

    @Query("SELECT * FROM album")
    List<AlbumEntity> getAllAlbums();

    @Query("DELETE FROM album")
    void deleteAll();

    @Query("DELETE FROM album WHERE id IN(:ids)")
    void deleteByIds(List<String> ids);
}
