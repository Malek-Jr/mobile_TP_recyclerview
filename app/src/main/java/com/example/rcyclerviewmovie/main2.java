package com.example.rcyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import java.util.ArrayList;

public class main2 extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        listView = findViewById(R.id.listView);

        ArrayList<androiv> versions = new ArrayList<>();
        versions.add(new androiv("Cupcake", "2016", R.drawable.insideout,"5"));
        versions.add(new androiv("Donut", "2017", R.drawable.madmax,"6"));
        versions.add(new androiv("Eclair", "2018", R.drawable.shaun,"7"));


        androiadapter adapter = new androiadapter(this, versions);
        listView.setAdapter(adapter);
    }
}

