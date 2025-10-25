// ProfileActivity.java
package com.example.project_chikatilo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        String username = getIntent().getStringExtra("username");
        if (username == null) username = "Гость";

        TextView tvName = findViewById(R.id.tvProfileName);
        tvName.setText("Привет, " + username + "!");

        // Здесь можно добавить: история просмотров, избранное, комментарии и т.д.
    }
}