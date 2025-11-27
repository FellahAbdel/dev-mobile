package com.example.helloandroid;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.os.CountDownTimer;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tv = findViewById(R.id.txt_hello);
        new CountDownTimer(5000, 1000) { // 5 secondes, tick toutes les secondes
            public void onTick(long millisUntilFinished) {
                tv.setText("Décompte : " + (millisUntilFinished / 1000));
            }
            public void onFinish() {
                tv.setText("Hello Aziz !");
                finish(); // ferme l'activité
            }
        }.start();
    }
}