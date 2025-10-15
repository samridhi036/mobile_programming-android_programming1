package com.example.samridhi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class recyclerView extends AppCompatActivity {

    private RecyclerView recyclerView;
    private recyclerAdapter adapter;
    private List<recyclerItems> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recyclerview);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        itemList = new ArrayList<>();
        itemList.add(new recyclerItems("Anusha", 21, R.drawable.litc1));
        itemList.add(new recyclerItems("Anushka", 22, R.drawable.litc2));
        itemList.add(new recyclerItems("Babita", 22, R.drawable.litc3));
        itemList.add(new recyclerItems("Evana", 20, R.drawable.ltit));
        itemList.add(new recyclerItems("Nilisha", 21, R.drawable.ltit1));
        itemList.add(new recyclerItems("Samridhi", 20, R.drawable.np1));
        itemList.add(new recyclerItems("Subi", 22, R.drawable.np2));
        itemList.add(new recyclerItems("Salina", 23, R.drawable.rivalxme));

        adapter = new recyclerAdapter(itemList);
        recyclerView.setAdapter(adapter);
    }
}
