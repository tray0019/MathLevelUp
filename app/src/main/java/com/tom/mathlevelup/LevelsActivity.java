package com.tom.mathlevelup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LevelsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_levels);

        Button level1Btn = findViewById(R.id.level1Btn);
        Button level2Btn = findViewById(R.id.level2Btn);
        Button level3Btn = findViewById(R.id.level3Btn);

        level1Btn.setOnClickListener(v -> openLevel(1));
        level2Btn.setOnClickListener(v -> openLevel(2));
        level3Btn.setOnClickListener(v -> openLevel(3));
    }

    private void openLevel(int level){
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("LEVEL",level);
        startActivity(intent);
    }



}
