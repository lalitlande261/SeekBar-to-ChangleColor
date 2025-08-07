package com.example.seekbartochanglecolor;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;


public class MainActivity extends AppCompatActivity {

    private ConstraintLayout constraintLayout;

    private SeekBar redSeek;
    private SeekBar greenSeek;
    private SeekBar blueSeek;

    private TextView redNumTxt;
    private TextView greenNumTxt;
    private TextView blueNumTxt;

    private int red=0;
    private  int green=0;
    private int blue=0;
    private int color;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initView();
        initListeners();
    }
    private  void initView(){

        constraintLayout = findViewById(R.id.constraintLayout);
        redSeek = findViewById(R.id.redSeek);
        greenSeek = findViewById(R.id.greenSeek);
        blueSeek = findViewById(R.id.blueSeek);
        redNumTxt = findViewById(R.id.redNumTxt);
        greenNumTxt = findViewById(R.id.greenNumTxt);
        blueNumTxt = findViewById(R.id.blueNumTxt);


    }



    private void initListeners(){


        redSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
               red =progress;
                redNumTxt.setText(String.valueOf(progress));
                setColor(red,green,blue);

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        greenSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                green = progress;
                greenNumTxt.setText(String.valueOf(progress));

             setColor(red,green,blue);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        blueSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                blue =progress;
                blueNumTxt.setText(String.valueOf(progress));
                setColor(red,green,blue);

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


    }
    private void setColor(int red ,int green , int blue ){
        color = Color.rgb(red,green,blue);
        constraintLayout.setBackgroundColor(color);
    }
}