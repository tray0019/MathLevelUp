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
        Button level4Btn = findViewById(R.id.level4Btn);

        Button bckButton = findViewById(R.id.bckButton);

        int unlockedLevel = getSharedPreferences("MathLevelUpPrefs", MODE_PRIVATE)
                .getInt("LAST_LEVEL", 1);

        bckButton.setOnClickListener(v ->
        {
            finish();
        });

        //Always show level 1
        level1Btn.setOnClickListener(v -> openLevel(1));

        //Condition to show level 2
        if (unlockedLevel >= 2){
            level2Btn.setOnClickListener(v -> openLevel(2));
            level2Btn.setAlpha(1f);
            level2Btn.setText("Level 2");
            level2Btn.setEnabled(true);
        }else{
            level2Btn.setAlpha(0.5f);
            level2Btn.setText("Locked \uD83D\uDD12");
            level2Btn.setEnabled(false);
        }
        //Condition to show level 3
        if (unlockedLevel >= 3){
            level3Btn.setOnClickListener(v -> openLevel(3));
            level3Btn.setAlpha(1f);
            level3Btn.setText("Level 3");
            level3Btn.setEnabled(true);
        }else{
            level3Btn.setAlpha(1f);
            level3Btn.setText("Locked \uD83D\uDD12");
            level3Btn.setEnabled(false);
        }
        //Condition to show level 4
        if (unlockedLevel >= 4){
            level4Btn.setOnClickListener(v -> openLevel(4));
            level4Btn.setAlpha(1f);
            level4Btn.setText("Level 4");
            level4Btn.setEnabled(true);
        }else{
            level4Btn.setAlpha(1f);
            level4Btn.setText("Locked \uD83D\uDD12");
            level4Btn.setEnabled(false);
        }

    }

    private void openLevel(int level){
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("LEVEL",level);
        startActivity(intent);
    }



}
