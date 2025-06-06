package com.tom.mathlevelup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        setContentView(R.layout.activity_home);

        Button playBtn = findViewById(R.id.playBtn);
        Button levelsBtn = findViewById(R.id.levelsBtn);
        Button settingsBtn = findViewById(R.id.settingsBtn);

        playBtn.setOnClickListener(v ->{
            Intent intent = new Intent(HomeActivity.this,MainActivity.class);
            startActivity(intent);
        });

        /**
         * Come back to this later
         */
        levelsBtn.setOnClickListener(v ->{

        });

        /**
         * Come back later
         */
        settingsBtn.setOnClickListener(v ->{

        });

    }
}