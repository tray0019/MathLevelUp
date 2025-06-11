package com.tom.mathlevelup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    private Button resetBtn;
    private Button backBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        backBtn = findViewById(R.id.backBtn);

        backBtn.setOnClickListener(v ->{
            Intent intent = new Intent(SettingsActivity.this,HomeActivity.class);
            startActivity(intent);
            finish();
        });

        resetBtn = findViewById(R.id.resetProgressBtn);
        resetBtn.setOnClickListener(v -> {
            getSharedPreferences("MathLevelUpPrefs", MODE_PRIVATE)
                    .edit().clear().apply();

            Toast.makeText(this,"Progress reset to Level 1", Toast.LENGTH_SHORT).show();
        });




    }
}