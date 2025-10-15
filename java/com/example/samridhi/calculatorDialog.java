package com.example.samridhi;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class calculatorDialog extends AppCompatActivity {
    Button calcdiabtn, addbutton;
    TextView txt;
    EditText ed1, ed2;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog);

        calcdiabtn = findViewById(R.id.calculatorbtn);

        calcdiabtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CalculatorDisplay();
            }
        });
    }
    public void CalculatorDisplay(){
        AlertDialog.Builder calcBuilder = new AlertDialog.Builder(this);
        calcBuilder.setTitle("Calculator");
        calcBuilder.setCancelable(true);

        LayoutInflater layoutInflater = getLayoutInflater();
        View view = layoutInflater.inflate(R.layout.calculator_dialog,null);
        calcBuilder.setView(view);

        addbutton = view.findViewById(R.id.addbtn);
        txt = view.findViewById(R.id.resulttxt);
        ed1 = view.findViewById(R.id.ed1);
        ed2 = view.findViewById(R.id.ed2);

        addbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num1Str = ed1.getText().toString();
                String num2Str = ed2.getText().toString();

                if (num1Str.isEmpty() && num2Str.isEmpty()) {
                    txt.setText("Please enter both numbers.");
                } else {
                    int num1 = Integer.parseInt(num1Str);
                    int num2 = Integer.parseInt(num2Str);

                    int result = num1 + num2;

                    txt.setText("Result: " + result);
                }
            }
        });
        AlertDialog alertDialog = calcBuilder.create();
        alertDialog.show();
    }
}
