package com.example.ex07;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public Button btnImage;
    public ImageView imgView;
    public  Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnImage = findViewById(R.id.btnImage);
        imgView = findViewById(R.id.imgView);
        random = new Random();

        btnImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int number = random.nextInt(3) + 1;
                btnImage.setText(String.valueOf(number));

                if (number == 1) {
                    imgView.setImageResource(R.drawable.image1);
                } else if (number == 2) {
                    imgView.setImageResource(R.drawable.image2);
                } else {
                    imgView.setImageResource(R.drawable.image3);
                }
            }
        });
    }
}
