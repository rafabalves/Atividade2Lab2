package com.example.atividade2lab2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.atividade2lab2.ForegroundService;
import com.example.atividade2lab2.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        }
    }

    public void iniciarServico(View view) {
        Intent intent = new Intent(this, ForegroundService.class);
        ContextCompat.startForegroundService(this, intent);
    }

    public void pararServico(View view) {
        Intent intent = new Intent(this, ForegroundService.class);
        stopService(intent);
    }
}