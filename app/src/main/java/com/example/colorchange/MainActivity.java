package com.example.colorchange;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.colorchange.R;

public class MainActivity extends AppCompatActivity {

    private LinearLayout backgroundlayout;
    private SeekBar seekbarred;

    private SeekBar seekbargreen;

    private SeekBar seekbarblue;

    private TextView textred;

    private TextView textgreen;
    private TextView textblue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        backgroundlayout = findViewById(R.id.backgroundlayout);
        seekbarred = findViewById(R.id.Red);
        seekbargreen = findViewById(R.id.Green);
        seekbarblue = findViewById(R.id.Blue);

        textred = findViewById(R.id.textred);
        textgreen = findViewById(R.id.textgreen);
        textblue = findViewById(R.id.textblue);

        SeekBar.OnSeekBarChangeListener colorchanger = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateBackGround();

                if (seekBar == seekbarred) {
                    textred.setText(String.valueOf(progress));
                } else if (seekBar == seekbargreen){
                    textgreen.setText(String.valueOf(progress));
                } else if (seekBar == seekbarblue){
                    textblue.setText(String.valueOf(progress));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        };
        seekbarred.setOnSeekBarChangeListener(colorchanger);
        seekbargreen.setOnSeekBarChangeListener(colorchanger);
        seekbarblue.setOnSeekBarChangeListener(colorchanger);
    }

    private void updateBackGround() {
        int red = seekbarred.getProgress();
        int green = seekbargreen.getProgress();
        int blue = seekbarblue.getProgress();

        int color = Color.rgb(red, green, blue);
        backgroundlayout.setBackgroundColor(color);
        //    backgroundlayout.setBackgroundColor(color);
}
}
