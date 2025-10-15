package com.example.samridhi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class loginResult extends Activity {
    TextView result;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.loginactivityresult);

        result = findViewById(R.id.loginresult);

        Intent in = getIntent();
        String username = in.getStringExtra("Username");
        String password = in.getStringExtra("Password");

        result.setText("Username : " + username + "\nPassword : " + password);
    }
}
