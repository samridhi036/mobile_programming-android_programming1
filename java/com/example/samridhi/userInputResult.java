//package com.example.samridhi;
//
//import android.app.Activity;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.TextView;
//
//import androidx.annotation.Nullable;
//
//public class userInputResult extends Activity {
//    Button submitButton;
//    EditText edname, edemail, edphone, edaddress, edage;
//    TextView txtResult;
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.userinput);
//
//        submitButton = findViewById(R.id.submit);
//        edname = findViewById(R.id.nameField);
//        edemail = findViewById(R.id.emailField);
//        edphone = findViewById(R.id.phoneField);
//        edaddress = findViewById(R.id.addressField);
//        edage = findViewById(R.id.ageField);
//        txtResult = findViewById(R.id.result);
//
//        submitButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String name = edname.getText().toString();
//                String email = edemail.getText().toString();
//                int age = Integer.parseInt(edage.getText().toString());
//                String phone = edphone.getText().toString();
//                String address = edaddress.getText().toString();
//
//                txtResult.setText("Name: " + name + "\nEmail: " + email + "\nAge: " + age + "\nPhone No. :" + phone + "\nAddress: " + address);
//            }
//        });
//    }
//}
