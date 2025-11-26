package com.example.rcyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Movie> movieList;
    Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        movieList = new ArrayList<>();

        addMovies();

        adapter = new Adapter(this, movieList);


       // recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));


       //  recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));


         recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        recyclerView.setAdapter(adapter);
    }

    private void addMovies() {
        movieList.add(new Movie("Mad Max: Fury Road", R.drawable.madmax));
        movieList.add(new Movie("The Martian", R.drawable.themartian));
        movieList.add(new Movie("Shaun the Sheep", R.drawable.shaun));
        movieList.add(new Movie("Star Wars", R.drawable.starwars));
        movieList.add(new Movie("Inside Out", R.drawable.insideout));
    }
}
