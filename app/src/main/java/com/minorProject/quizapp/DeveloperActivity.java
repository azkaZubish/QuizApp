package com.minorProject.quizapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class DeveloperActivity extends AppCompatActivity {

    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developer);

        btn=(Button) findViewById(R.id.button6);

        btn.setOnClickListener((v) ->{
            Intent i= new Intent(getApplicationContext(),MainActivity.class);
            startActivity(i);
        });
    }
}