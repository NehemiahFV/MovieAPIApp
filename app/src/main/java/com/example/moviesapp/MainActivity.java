package com.example.moviesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button reg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


    public void goToReg(View view) {
        Intent regMovie = new Intent(this, registerMovie.class);
        startActivity(regMovie);
    }



    public void goToDis(View view) {
        Intent disMovies = new Intent(this, displayMovies.class);
        startActivity(disMovies);
    }
}