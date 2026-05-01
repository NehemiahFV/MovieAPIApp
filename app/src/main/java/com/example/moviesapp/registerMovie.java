package com.example.moviesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class registerMovie extends AppCompatActivity {

    Button btnHome;
    Button btnSave;

    //edit texts
    EditText title_et;
    EditText year_et;
    EditText director_et;
    EditText actors_et;
    EditText rating_et;
    EditText review_et;

    Movies m1;







    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_movie2);


        title_et = findViewById(R.id.et_title);
        year_et = findViewById(R.id.et_year);
        director_et = findViewById(R.id.et_direct);
        actors_et = findViewById(R.id.et_actors);
        rating_et = findViewById(R.id.et_rating);
        rating_et.setFilters(new InputFilter[]{ new InputFilterMinMax("1", "10")});
        review_et = findViewById(R.id.et_review);











        btnHome = (Button) findViewById(R.id.home_btn);
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent home = new Intent(registerMovie.this, MainActivity.class);
                Toast.makeText(registerMovie.this, "here", Toast.LENGTH_SHORT).show();

                startActivity(home);
            }
        });


        btnSave = findViewById(R.id.save_btn);
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                try {
                    if(title_et.getText().toString().isEmpty() && year_et.getText().toString().isEmpty() && director_et.getText().toString().isEmpty()
                            && actors_et.getText().toString().isEmpty() && rating_et.getText().toString().isEmpty() && review_et.getText().toString().isEmpty())
                    {
                        Toast.makeText(registerMovie.this, "Fill in a fields", Toast.LENGTH_SHORT).show();
                    }

                } catch (NumberFormatException e){

                }



                try{

                    int year = Integer.valueOf(year_et.getText().toString());


                    if ( year <= 1895) {
                        Toast.makeText(registerMovie.this, "Enter a year higher then 1895", Toast.LENGTH_SHORT).show();
                        year_et.setText("");
                    } else {

                        m1 = new Movies(0, title_et.getText().toString(), Integer.parseInt(year_et.getText().toString()), director_et.getText().toString(), actors_et.getText().toString(), Integer.parseInt(rating_et.getText().toString()), review_et.getText().toString());
                        Toast.makeText(registerMovie.this, m1.toString(), Toast.LENGTH_SHORT).show();

                        DatabaseHelper movieDb = new DatabaseHelper(registerMovie.this);
                        boolean success = movieDb.addMovie(m1);
                        Toast.makeText(registerMovie.this, "Success " + success, Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception e){
                    Toast.makeText(registerMovie.this, "error", Toast.LENGTH_SHORT).show();
                }



            }
        });




    }

    private boolean validate(EditText[] fields){
        for(int i = 0; i < fields.length; i++){
            EditText currentField = fields[i];
            if(currentField.getText().toString().length() <= 0){

                return false;
            }
        }
        return true;
    }



}