package com.example.colorchange;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.SeekBar;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SeekBar redSeekBar, greenSeekBar, blueSeekBar;
    private TextView redValueText, greenValueText, blueValueText;
    private View colorDisplay;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
        initListners();

    }


    protected void initViews() {
        redSeekBar = findViewById(R.id.Red);
        greenSeekBar = findViewById(R.id.Green);
        blueSeekBar = findViewById(R.id.Blue);
        colorDisplay = findViewById(R.id.colorDisplay);
        redValueText = findViewById(R.id.redValue);
        greenValueText = findViewById(R.id.greenValue);
        blueValueText = findViewById(R.id.blueValue);
        updateColor();

    }


    protected void initListners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };

        redSeekBar.setOnSeekBarChangeListener(listener);
        greenSeekBar.setOnSeekBarChangeListener(listener);
        blueSeekBar.setOnSeekBarChangeListener(listener);
    }


    private void updateColor() {
        int r = redSeekBar.getProgress();
        int g = greenSeekBar.getProgress();
        int b = blueSeekBar.getProgress();
        int color = Color.rgb(r, g, b);
        colorDisplay.setBackgroundColor(color);

        redValueText.setText(String.valueOf(r));
        greenValueText.setText(String.valueOf(g));
        blueValueText.setText(String.valueOf(b));
    }
}

