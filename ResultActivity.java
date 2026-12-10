package com.example.emptyapp;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
        
        // Display the image
        ImageView imageView = findViewById(R.id.resultImageView);
        TextView confidenceTextView = findViewById(R.id.confidenceTextView);
        
        if (imagePath != null) {
            // Load and display the captured image
            Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
            imageView.setImageBitmap(bitmap);
            
            // For now, we'll show a placeholder confidence value
            // In a real implementation, this would come from the ML model
            confidenceTextView.setText("Goose probability: 85%");
        } else {
            confidenceTextView.setText("No image found");
        }
    }
}
