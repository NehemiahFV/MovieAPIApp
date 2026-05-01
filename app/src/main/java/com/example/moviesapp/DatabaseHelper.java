package com.example.moviesapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Movie;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    //database name and table name
    public static final String DATABASE_NAME = "movies2.db";
    public static final String TABLE_NAME = "movies";

    public static final String MOVIE_ID = "ID";
    //defining the columns of the database

    public static final String MOVIE_NAME = "MOVIE_NAME";
    public static final String MOVIE_YEAR = "MOVIE_YEAR ";
    public static final String MOVE_DIRECTOR = "MOVE_DIRECTOR";
    public static final String MOVIE_ACTORS = "MOVIE_ACTORS";
    public static final String MOVIE_RATING = "MOVIE_RATING";
    public static final String MOVIE_REVIEW = "MOVIE_REVIEW";




    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
        SQLiteDatabase db = this.getWritableDatabase();

    }

    @Override
    //called the first time teh database is accessed
    public void onCreate(SQLiteDatabase db) {
//        String createStatement = "CREATE TABLE  " + TABLE_NAME + "(" + MOVIE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + MOVIE_NAME + " TEXT, " + MOVIE_YEAR + "INT, " + MOVE_DIRECTOR + " TEXT, " + MOVIE_ACTORS + " TEXT, " + MOVIE_RATING + " INT, " + MOVIE_REVIEW + " TEXT)";
        String createStatement2 = "CREATE TABLE " + TABLE_NAME + " (" + MOVIE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + MOVIE_NAME + " TEXT, "
                + MOVIE_YEAR + " INT, " + MOVE_DIRECTOR + " TEXT, " + MOVIE_ACTORS + " TEXT, " + MOVIE_RATING + " INT, " + MOVIE_REVIEW + " TEXT)";


        db.execSQL(createStatement2);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {


    }

    public boolean addMovie(Movies movies){

//        String[] actors = movies.getActors();


        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(MOVIE_NAME, movies.getTitle());
        cv.put(MOVIE_YEAR, movies.getYear());
        cv.put(MOVE_DIRECTOR, movies.getDirector());

//        for(int i = 0; i < actors.length; i++){
//            cv.put(MOVIE_ACTORS, actors[i]);
//        }
        cv.put(MOVIE_ACTORS, movies.getActors());

        cv.put(MOVIE_RATING, movies.getRating());
        cv.put(MOVIE_REVIEW, movies.getReview());

        long insert = db.insert(TABLE_NAME, null, cv);
        if (insert == -1){
            return false;
        } else{
            return true;
        }




    }

    public List<Movies> getAllMovies(){

        List<Movies> returnList = new ArrayList<>();

        //sql query to get all records from the movie table
        String queryString = "SELECT * FROM " + TABLE_NAME + " ORDER BY " + MOVIE_NAME;

        SQLiteDatabase db = this.getReadableDatabase();
        //a cursor is the return type of the raw query
        //cursor is the result of the query
        Cursor cursor = db.rawQuery(queryString, null);

        if(cursor.moveToFirst()){
            //loop through the results, then put it into the return list
            do {

                int movieID = cursor.getInt(0);
                String movieName = cursor.getString(1);
                int movieYear = cursor.getInt(2);
                String movieDirector = cursor.getString(3);
                String movieActors = cursor.getString(4);
                int movieRating = cursor.getInt(5);
                String movieReview = cursor.getString(6);

                Movies newMovie = new Movies(movieID, movieName,movieYear, movieDirector, movieActors, movieRating,movieReview);
                returnList.add(newMovie);

            } while (cursor.moveToNext());

        } else{
//no results to return

        }
        cursor.close();
        db.close();
        return  returnList;
    }

}
