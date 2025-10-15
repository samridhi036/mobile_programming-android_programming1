package com.example.samridhi;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class listView extends AppCompatActivity {

    String[] names = {"Anusha", "Babita", "Evana", "Nilisha", "Samridhi", "Subi"};
    String[] phones = {"9823456789", "9800235748", "9754861279", "9671254830", "9832571489","9874563210"};
    int[] images = {
            R.drawable.litc1,
            R.drawable.litc2,
            R.drawable.litc3,
            R.drawable.ltit1,
            R.drawable.np1,
            R.drawable.np2
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);

        ListView listView = findViewById(R.id.listView);
        listAdapter adapter = new listAdapter(this, names, phones, images);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, "Selected: " + names[position], Toast.LENGTH_SHORT).show());
    }
}
