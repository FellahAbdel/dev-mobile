package com.example.helloandroid;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.TextView;
import android.os.CountDownTimer;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tv = findViewById(R.id.txt_hello);

        String model = Build.MODEL;              // Modèle du téléphone
        String brand = Build.BRAND;              // Marque
        String device = Build.DEVICE;            // Nom technique
        String arch = Build.SUPPORTED_ABIS[0];   // Architecture CPU principale

        String info = "Marque : " + brand +
                "\nModèle : " + model +
                "\nDevice : " + device +
                "\nArchitecture : " + arch;

        tv.setText(info);

        Vibrator vb = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (vb != null && vb.hasVibrator()) {
            VibrationEffect effect =
                    VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE);
            vb.vibrate(effect);
        }
    }
}