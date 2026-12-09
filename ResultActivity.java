package com.example.emptyapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        
        // Get the image path from intent extras
        String imagePath = getIntent().getStringExtra("image_path");
        int confidence = getIntent().getIntExtra("confidence", 0);
        
        // Display the image and confidence
        ImageView imageView = findViewById(R.id.resultImageView);
        TextView confidenceTextView = findViewById(R.id.confidenceTextView);
        
        // For now, we'll just show a placeholder
        confidenceTextView.setText("Goose probability: " + confidence + "%");
    }
}
