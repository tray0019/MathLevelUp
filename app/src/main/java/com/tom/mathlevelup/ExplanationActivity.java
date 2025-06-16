package com.tom.mathlevelup;

import android.os.Bundle;
import android.text.Html;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tom.mathlevelup.controller.QuizManager;

public class ExplanationActivity extends AppCompatActivity {


    private TextView questionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explanation);

        TextView explanationText = findViewById(R.id.explanationText);
        Button bckButton = findViewById(R.id.bckButton);
        questionText = findViewById(R.id.questionText);

        String explanation = getIntent().getStringExtra("EXPLANATION");
        String question = getIntent().getStringExtra("QUESTION");

        questionText.setText(question);
        explanationText.setText(Html.fromHtml(explanation, Html.FROM_HTML_MODE_LEGACY));


        //explanationText.setText(explanation);

        bckButton.setOnClickListener(v ->
        {
            finish();
        });


    }
}