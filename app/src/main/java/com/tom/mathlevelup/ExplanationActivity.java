package com.tom.mathlevelup;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExplanationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_explanation);

        TextView explanationText = findViewById(R.id.explanationText);
        Button bckButton = findViewById(R.id.bckButton);

        bckButton.setOnClickListener(v ->
        {
            finish();
        });


        //Get explanation from intent
        String explanation = getIntent().getStringExtra("EXPLANATION");
        explanationText.setText(explanation);

    }
}