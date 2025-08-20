package com.example.streammusic;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.streammusic.api.MusicApi;
import com.example.streammusic.api.RetrofitInstance;
import com.example.streammusic.models.Album;
import com.example.streammusic.models.LoginRequest;
import com.example.streammusic.models.LoginResponse;
import com.example.streammusic.room.AlbumDao;
import com.example.streammusic.room.AlbumEntity;
import com.example.streammusic.room.AppDatabase;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private EditText username;
    private EditText password;
    private MusicApi musicApi;
    private AppDatabase db;
    private AlbumDao albumDao;

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);

        musicApi = RetrofitInstance.getRetrofitInstance().create(MusicApi.class);

        db = AppDatabase.getInstance(getApplicationContext());
        albumDao = db.albumDao();

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        long expirationTime = sharedPreferences.getLong("token_expiration", 0);

        if (token != null && !token.isEmpty() && System.currentTimeMillis() < expirationTime) {
            username.setFocusable(false);
            password.setFocusable(false);
            username.setEnabled(false);
            password.setEnabled(false);
            fetchAndStoreAlbumsThenRedirect(token);
        }
    }

    public void onClickLogInButton(View view) {
        String user = username.getText().toString();
        String pass = password.getText().toString();

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please fill in both username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        LoginRequest loginRequest = new LoginRequest(user, pass);
        Call<LoginResponse> call = musicApi.login(loginRequest);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {

                    LoginResponse loginResponse = response.body();

                    long oneWeekInMillis = 7 * 24 * 60 * 60 * 1000;
                    long expirationTime = System.currentTimeMillis() + oneWeekInMillis;

                    SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();

                    editor.putString("token", loginResponse.getToken());
                    editor.putLong("token_expiration", expirationTime);

                    editor.putString("id", loginResponse.getId());
                    editor.putBoolean("isAdmin", loginResponse.isAdmin());
                    editor.putString("name", loginResponse.getName());
                    editor.putString("subsonicSalt", loginResponse.getSubsonicSalt());
                    editor.putString("subsonicToken", loginResponse.getSubsonicToken());
                    editor.putString("token", loginResponse.getToken());
                    editor.putString("username", loginResponse.getUsername());
                    editor.apply();

                    Toast.makeText(MainActivity.this, "Login successful! Welcome " + loginResponse.getUsername(), Toast.LENGTH_SHORT).show();

                    fetchAndStoreAlbumsThenRedirect(loginResponse.getToken());

                } else {
                    Toast.makeText(MainActivity.this, "Login failed: " + response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Login error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchAndStoreAlbumsThenRedirect(String token) {
        Call<List<Album>> albumCall = musicApi.getSongList("Bearer " + token);
        albumCall.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<Album>> call, Response<List<Album>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Album> albums = response.body();

                    List<AlbumEntity> albumEntities = new ArrayList<>();
                    for (Album apiAlbum : albums) {
                        albumEntities.add(new AlbumEntity(
                                apiAlbum.getId(),
                                apiAlbum.getName(),
                                apiAlbum.getAlbumArtistId(),
                                apiAlbum.getAlbumArtist(),
                                apiAlbum.getSongCount()
                        ));
                    }

                    new SyncAlbumsAsyncTask(albumDao, albumEntities, () -> {
                        Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                        startActivity(intent);
                        finish();
                    }).execute();


                } else {
                    Log.w(TAG, "Failed to fetch albums: " + response.message());
                    Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                    startActivity(intent);
                    finish();
                }
            }

            @Override
            public void onFailure(Call<List<Album>> call, Throwable t) {
                Log.e(TAG, "Album fetch failed: " + t.getMessage());
                Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private static class SyncAlbumsAsyncTask extends AsyncTask<Void, Void, Void> {
        private final AlbumDao albumDao;
        private final List<AlbumEntity> latestAlbums;
        private final Runnable onComplete;

        SyncAlbumsAsyncTask(AlbumDao albumDao, List<AlbumEntity> latestAlbums, Runnable onComplete) {
            this.albumDao = albumDao;
            this.latestAlbums = latestAlbums;
            this.onComplete = onComplete;
        }

        @Override
        protected Void doInBackground(Void... voids) {
            List<AlbumEntity> currentAlbums = albumDao.getAllAlbums();

            Set<String> latestIds = new HashSet<>();
            for (AlbumEntity album : latestAlbums) {
                latestIds.add(album.getId());
            }

            Set<String> currentIds = new HashSet<>();
            for (AlbumEntity album : currentAlbums) {
                currentIds.add(album.getId());
            }

            List<String> idsToDelete = new ArrayList<>();
            for (String id : currentIds) {
                if (!latestIds.contains(id)) {
                    idsToDelete.add(id);
                }
            }

            if (!idsToDelete.isEmpty()) {
                albumDao.deleteByIds(idsToDelete);
            }

            albumDao.insertAll(latestAlbums);

            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            if (onComplete != null) {
                onComplete.run();
            }
        }
    }

}
