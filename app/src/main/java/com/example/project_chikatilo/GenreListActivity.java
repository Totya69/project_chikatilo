// GenreListActivity.java
package com.example.project_chikatilo;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import java.util.Arrays;
import java.util.List;
import android.widget.ArrayAdapter;

public class GenreListActivity extends AppCompatActivity {

    private static final List<String> GENRES = Arrays.asList(
            "Ужасы", "Слэшеры", "Детектив", "Боевик", "Драма"
    );

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle drawerToggle;
    private NavigationView navigationView;
    private String username; // Сохранённое имя пользователя

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_genre_list_with_drawer);

        // Получаем имя пользователя из Intent (передано из MainActivity)
        username = getIntent().getStringExtra("username");
        if (username == null) username = "Гость";

        // Настройка Navigation Drawer
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        // Устанавливаем header и обработчик
        View headerView = navigationView.getHeaderView(0);
        TextView tvUsername = headerView.findViewById(R.id.tvNavUsername);
        tvUsername.setText(username);

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.nav_profile) {
                    Intent intent = new Intent(GenreListActivity.this, ProfileActivity.class);
                    intent.putExtra("username", username);
                    startActivity(intent);
                }
                drawerLayout.closeDrawers();
                return true;
            }
        });

        // Кнопка "гамбургер"
        drawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Список жанров
        ListView listView = findViewById(R.id.listViewGenres);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.item_genre, GENRES);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedGenre = GENRES.get(position);
            Intent intent = new Intent(GenreListActivity.this, MovieListActivity.class);
            intent.putExtra("genre", selectedGenre);
            intent.putExtra("username", username); // Передаём дальше
            startActivity(intent);
        });
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}