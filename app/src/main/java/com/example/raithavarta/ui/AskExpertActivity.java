package com.example.raithavarta.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.raithavarta.R;

public class AskExpertActivity extends AppCompatActivity {
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ask_expert);

        statusText = findViewById(R.id.statusText);
        Button sendPhotoButton = findViewById(R.id.sendPhotoButton);
        Button backButton = findViewById(R.id.backButton);

        sendPhotoButton.setOnClickListener(view -> statusText.setText(R.string.expert_sent_status));
        backButton.setOnClickListener(view -> finish());
    }
}
