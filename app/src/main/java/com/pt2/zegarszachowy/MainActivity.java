package com.pt2.zegarszachowy;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button btntimer;
    TextView timer;
    TextView punkty;
    CountDownTimer countDownTimer;
    ImageView img1, img2,img3,img4,img5,img6,img7,img8,img9;
    List<ImageView> list;
    int limit = 10;
    int jablko = 4;
    int punklty = 0;
    Random random;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            return insets;

        });
        punkty = findViewById(R.id.punkt);

        img1 = findViewById(R.id.imageView1);
        img2 = findViewById(R.id.imageView2);
        img3 = findViewById(R.id.imageView3);
        img4 = findViewById(R.id.imageView4);
        img5 = findViewById(R.id.imageView5);
        img6 = findViewById(R.id.imageView6);
        img7 = findViewById(R.id.imageView7);
        img8 = findViewById(R.id.imageView8);
        img9 = findViewById(R.id.imageView9);

        random = new Random();
         list = new ArrayList<ImageView>(9);
         list.add(img1);
        list.add(img2);
        list.add(img3);
        list.add(img4);
        list.add(img5);
        list.add(img6);
        list.add(img7);
        list.add(img8);
        list.add(img9);

/*
        list.set(0, img1);
        list.set(1, img2);
        list.set(2, img3);
        list.set(3, img4);
        list.set(4, img5);
        list.set(5, img6);
        list.set(6, img7);
        list.set(7, img8);
        list.set(8, img9);
*/





        timer=findViewById(R.id.timer);
        btntimer = findViewById(R.id.timerbtn);

        btntimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                countDownTimer = new CountDownTimer(limit * 1000, 1000) {

                    @Override
                    public void onTick(long l) {
                        limit = (int) (l/1000);
                        timer.setText("Pozostaly czas:"+limit+"");
                    }

                    @Override
                    public void onFinish() {

                    }
                };
                countDownTimer.start();
            }
        });


            for(ImageView japko:list){

                japko.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(japko == list.get(jablko)){
                            list.get(jablko).setImageResource(R.drawable.blank);
                            jablko =  random.nextInt(9);
                            if(limit>0){
                                punklty++;
                            }

                            punkty.setText("Japka: "+ punklty);
                            list.get(jablko).setImageResource(R.drawable.red);
                        }
                    }
                });

            }





    }

}