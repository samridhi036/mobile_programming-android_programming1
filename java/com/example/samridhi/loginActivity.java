package com.example.samridhi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

public class loginActivity extends Activity {
    Button loginBtn;
    EditText edusername, edpassword;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        loginBtn = findViewById(R.id.login);
        edusername = findViewById(R.id.usernameField);
        edpassword = findViewById(R.id.passwordField);

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edusername.getText().toString();
                String password = edpassword.getText().toString();

                Intent in = new Intent(loginActivity.this, loginResult.class);
                in.putExtra("Username", username);
                in.putExtra("Password", password);
                startActivity(in);
            }
        });
    }
}
