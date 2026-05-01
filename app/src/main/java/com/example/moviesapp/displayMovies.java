package com.example.moviesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.List;

public class displayMovies extends AppCompatActivity {
    ListView disMovies;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_movies);

        disMovies = findViewById(R.id.lv_displayMovies);

        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        List<Movies> allMovies = databaseHelper.getAllMovies();

        ArrayAdapter movieAdapter = new ArrayAdapter<Movies>(this, android.R.layout.select_dialog_multichoice, allMovies);
        disMovies.setAdapter(movieAdapter);

//        Toast.makeText(this, allMovies.toString(), Toast.LENGTH_SHORT).show();

    }
}