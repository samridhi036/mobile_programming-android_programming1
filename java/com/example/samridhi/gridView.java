package com.example.samridhi;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class gridView extends AppCompatActivity {

    GridView gv;
    String[] names = {"First Image", "Second Image", "Third Image", "Fourth Image","Fifth Image", "Sixth Image"};
    int[] images = {
        R.drawable.litc1, R.drawable.litc2, R.drawable.litc3, R.drawable.ltit1,R.drawable.np1, R.drawable.np2
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.gridview);

        gv = findViewById(R.id.gridView);
        gridViewAdapter adapter = new gridViewAdapter(this, names, images);
        gv.setAdapter(adapter);

        gv.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(this, "You clicked: " + names[position], Toast.LENGTH_SHORT).show();
        });
    }
}
