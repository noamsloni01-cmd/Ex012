package com.example.ex9;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button button;
    EditText editTextNumber;
    int uAnswer;
    int i =7;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        button =(Button) findViewById(R.id.button);
        editTextNumber =(EditText) findViewById(R.id.editTextNumber);
    }

    public void enter(View view) {
    String st =editTextNumber.getText().toString();
    uAnswer= Integer.parseInt(st);
    if(uAnswer != 0 &&uAnswer% i ==0){
        button.setText("BOOM!");
        }else{
        button.setText(uAnswer+"");
    }
    }
}