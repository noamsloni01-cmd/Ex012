
package com.example.ex06;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public TextView textView;
    public int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.myButton);
        textView = findViewById(R.id.myText);

        button.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v) {
                clickCount++;
                if (clickCount > 6) {
                    clickCount = 1;
                }if (clickCount >= 6) {
                    textView.setText("Enough to click. Go to new start! " + clickCount);
                } else {
                    textView.setText("This is a click number: " + clickCount);
                }
            }
        });
    }
}


