package com.minorProject.quizapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText ed;
    Button startbtn;
    Button aboutbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ed = (EditText)findViewById(R.id.editTextTextPersonName);
        startbtn =(Button)findViewById(R.id.button2);
        aboutbtn =(Button)findViewById(R.id.button);

        startbtn.setOnClickListener((v) ->{
                String name=ed.getText().toString().trim();

                if(name.isEmpty() || name.length()==0 || name.equals("") || name==null){
                    Toast.makeText(MainActivity.this, "please enter your name", Toast.LENGTH_LONG).show();
                }
                else{
                    Intent intent=new Intent(getApplicationContext(),QuestionActivity.class);
                    intent.putExtra("contestantname",name);
                    startActivity(intent);
                }

        });

        aboutbtn.setOnClickListener((v) ->{
                Intent i = new Intent(getApplicationContext(),DeveloperActivity.class);
                startActivity(i);
            });
    }
}