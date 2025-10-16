package com.minorProject.quizapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class resultActivity extends AppCompatActivity {

    TextView c_ans;
    TextView w_ans;
    TextView t_marks;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        c_ans=(TextView) findViewById(R.id.textView6);
        w_ans=(TextView) findViewById(R.id.textView7);
        t_marks=(TextView) findViewById(R.id.textView8);
        btn=(Button) findViewById(R.id.button3);

        Intent i= new Intent();
        int crt= QuestionActivity.correct;
        int wr= QuestionActivity.wrong;
        int mark= QuestionActivity.marks;
        c_ans.setText("Correct Answers: "+crt);
        w_ans.setText("Wrong Answers: "+wr);
        t_marks.setText("Final Score: "+mark);

        btn.setOnClickListener((v) ->{
            Intent intent=new Intent(getApplicationContext(),MainActivity.class);
            QuestionActivity.correct=0;
            QuestionActivity.wrong=0;
            QuestionActivity.marks=0;
            startActivity(intent);
        });

    }
}