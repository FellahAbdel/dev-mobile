package com.example.helloandroid;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import android.os.CountDownTimer;


// la classe va implémenter l'interface OnTouchListener :
public class MainActivity extends AppCompatActivity implements View.OnTouchListener {
    private int touchCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tv = findViewById(R.id.txt_hello);

        tv.setText("Touchez l'écran");
        tv.setOnTouchListener(this);   // 🔗 liaison avec le toucher
    }

    // on implémente la méthode onTouch() de l'interface OnTouchListener :
    @Override
    public boolean onTouch(View view, MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_DOWN) {

            float posx = event.getX();
            float posy = event.getY();

            touchCount++;

            TextView tv = (TextView) view;
            tv.setText("X = " + posx + "\nY = " + posy + "\nTouches = " + touchCount);

            // Fermer l'application après 10 touchers
            if (touchCount >= 10) {
                finish();
            }
        }

        return true;
    }
}