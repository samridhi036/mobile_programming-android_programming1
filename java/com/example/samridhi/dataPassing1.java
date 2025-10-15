package com.example.samridhi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

public class dataPassing1 extends Activity {
    Button submitBtn;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.datapassing1);

        submitBtn = findViewById(R.id.submitbtn);

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(dataPassing1.this, dataPassing2.class);
                in.putExtra("Full Name","Samridhi Adhikari");
                in.putExtra("Phone No","9823505013");
                in.putExtra("Address","Chhampi");
                startActivity(in);
            }
        });
    }
}
