package com.example.ex05;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btn;
    int Cuont =0;
    boolean flag = true;

    for(int i=0;i>=6;i++){
        public void clicked (View view){
            Cuont++;
            btn.settext("This is a click number:" + Count);
        }
    }
    btn.settext("Enough to click. Go to new start!");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn = findViewById(R.id.btn);
    }
    //public void clicked(View view) {
        //if (flag) {
          //  btn.setText("oh, yea,I've been clicked");
        //} else {
          //  btn.setText("Click me !");
        //}
        //flag = !flag;
   // }
}