package com.example.streammusic.api;

import com.example.streammusic.models.Album;
import com.example.streammusic.models.LoginRequest;
import com.example.streammusic.models.LoginResponse;
import com.example.streammusic.models.Song;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MusicApi {
    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("api/album")
    Call<List<Album>> getSongList(@Header("x-nd-authorization") String authToken);
    @GET("api/song")
    Call<List<Song>> getSongList(@Header("x-nd-authorization") String authToken,
                                 @Query("album_id") String albumId);
    @GET("api/song/{songId}")
    Call<Song> getSongById(@Header("x-nd-authorization") String authToken,
                           @Path("songId") String songId);

}
