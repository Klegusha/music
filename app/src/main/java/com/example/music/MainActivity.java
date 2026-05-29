package com.example.music;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        muzyka = MediaPlayer.create(this, R.raw.music1);
        RadioGroup radioGroup = findViewById(R.id.grupa1);
        radioGroup.setOnCheckedChangeListener((group, checkedId) ->{
            //kazdy if sprawdza ktory radiobutton jest zaznaczony i wlacza piosenke z odpowiedniego pliku
            if(checkedId == R.id.utwor1){
                if(muzyka != null){
                    muzyka.stop();
                    muzyka = MediaPlayer.create(this, R.raw.music1);
                }
            }
            else if(checkedId == R.id.utwor2){
                if(muzyka != null){
                    muzyka.stop();
                    muzyka = MediaPlayer.create(this, R.raw.music2);
                }
            }
            else if(checkedId == R.id.utwor3){
                if(muzyka != null){
                    muzyka.stop();
                    muzyka = MediaPlayer.create(this, R.raw.njz);
                }
            }
        });
    }
    MediaPlayer muzyka;


    //wlacza muzyke
    public void play(View view){
        muzyka.start();
    }

    //zatrzymuje muzyke
    public void pause(View view){
        muzyka.pause();
    }
    //zatrzymuje muzyke i wraca do 0 sekundy
    public void stop(View view){
        muzyka.pause();
        muzyka.seekTo(0);
    }
    //wyczyszcza pamiec z muzyki
    @Override
    protected void onDestroy(){
        super.onDestroy();
        if(muzyka!=null){
            muzyka.release();
            muzyka = null;
        }

    }
}