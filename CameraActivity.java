package com.example.emptyapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraProvider;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import com.google.common.util.concurrent.ListenableFuture;

import java.io.File;
import java.util.concurrent.ExecutionException;

public class CameraActivity extends AppCompatActivity {
    private static final String TAG = "CameraActivity";
    private static final int PERMISSION_REQUEST_CODE = 100;
    
    private PreviewView previewView;
    private Button captureButton;
    private ImageCapture imageCapture;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);
        
        previewView = findViewById(R.id.previewView);
        captureButton = findViewById(R.id.captureButton);
        
        // Check for camera permission
        if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            startCamera();
        } else {
            requestPermissions(new String[]{Manifest.permission.CAMERA}, PERMISSION_REQUEST_CODE);
        }
        
        captureButton.setOnClickListener(v -> takePicture());
    }
    
    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture = ProcessCameraProvider.getInstance(this);
        
        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                bindPreview(cameraProvider);
            } catch (ExecutionException | InterruptedException e) {
                Log.e(TAG, "Camera initialization failed", e);
            }
        }, ContextCompat.getMainExecutor(this));
    }
    
    private void bindPreview(@androidx.annotation.NonNull ProcessCameraProvider cameraProvider) {
        ImageCapture.Builder builder = new ImageCapture.Builder();
        
        imageCapture = builder.build();
        
        PreviewView previewView = findViewById(R.id.previewView);
        PreviewView preview = findViewById(R.id.previewView);
        
        CameraProvider cameraProvider = cameraProvider;
        CameraProvider cameraProvider1 = cameraProvider;
        
        // Create a new preview use case
        androidx.camera.core.Preview previewUseCase = new androidx.camera.core.Preview.Builder().build();
        previewUseCase.setSurfaceProvider(previewView.getSurfaceProvider());
        
        // Bind the use cases to the camera
        cameraProvider.bindToLifecycle(this, 
            androidx.camera.core.CameraSelector.DEFAULT_BACK_CAMERA, 
            imageCapture, 
            previewUseCase);
    }
    
    private void takePicture() {
        if (imageCapture == null) return;
        
        File photoFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "goose_photo.jpg");
        
        ImageCapture.OutputFileOptions outputOptions = new ImageCapture.OutputFileOptions.Builder(photoFile).build();
        
        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(this),
            new ImageCapture.OnImageSavedCallback() {
                @Override
                public void onImageSaved(@NonNull ImageCapture.OutputFileResults output) {
                    runOnUiThread(() -> {
                        Toast.makeText(CameraActivity.this, "Photo saved", Toast.LENGTH_SHORT).show();
                        // Navigate to result screen with the photo path
                        // For now, we'll just show a placeholder result
                        showResultScreen(photoFile.getAbsolutePath());
                    });
                }
                
                @Override
                public void onError(@NonNull ImageCaptureException exception) {
                    Log.e(TAG, "Photo capture failed", exception);
                }
            }
        );
    }
    
    private void showResultScreen(String imagePath) {
        // This would navigate to the result screen in a real implementation
        Toast.makeText(this, "Would show results for: " + imagePath, Toast.LENGTH_LONG).show();
    }
    
    @Override
    public void onRequestPermissionsResult(int requestCode, @androidx.annotation.NonNull String[] permissions, @androidx.annotation.NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startCamera();
            } else {
                Toast.makeText(this, "Camera permission required", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
