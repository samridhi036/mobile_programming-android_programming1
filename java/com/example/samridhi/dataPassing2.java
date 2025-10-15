package com.example.samridhi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class dataPassing2 extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.datapassing2);

        Intent in = getIntent();
        String name  = in.getStringExtra("Full Name");
        String phone = in.getStringExtra("Phone No");
        String address = in.getStringExtra("Address");

        TextView txt = findViewById(R.id.resultArea);

        txt.setText("Full Name = " + name + "\n Phone No. = " + phone + "\n Address = " + address);
    }
}
