package com.minorProject.quizapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

public class QuestionActivity extends AppCompatActivity {

    TextView txt;
    TextView ques;
    Button nextbtn,quitbtn;
    RadioGroup rgrp;
    RadioButton rd1,rd2,rd3,rd4;

    String questions[] = {"Which method can be defined only once in a program?",
                           "Which keyword is used by method to refer to the current object that invoked it?",
                           "Which of these access specifiers can be used as an interface?",
                           "Which of the following is correct way of importing an entire package 'pkg'?",
                           "What is the return type of Constructors?"};

    String answers[] = {"main method","this","public","import pkg.*","None of the mentioned"};

    String options[] = {"finalize method","main method","static method","private method",
                        "import","this","catch","abstract","public","protected","private","All of the mentioned",
                        "Import pkg.","import pkg.*","Import pkg.*","import pkg.","int","float","void","None of the mentioned"};
     int flag =0;
     public static int marks=0,correct=0,wrong=0;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        final TextView score =(TextView)findViewById(R.id.textView3);
        txt =(TextView) findViewById(R.id.textView);
        Intent intent = getIntent();
        String str =intent.getStringExtra("contestantname");
        txt.setText("Hello "+str);

        nextbtn =(Button) findViewById(R.id.button5);
        quitbtn =(Button) findViewById(R.id.button4);
        ques= (TextView) findViewById(R.id.textView5);

        rgrp =(RadioGroup) findViewById(R.id.radioGroup);
        rd1 =(RadioButton) findViewById(R.id.radioButton);
        rd2 =(RadioButton) findViewById(R.id.radioButton2);
        rd3 =(RadioButton) findViewById(R.id.radioButton3);
        rd4 =(RadioButton) findViewById(R.id.radioButton4);
        ques.setText(questions[flag]);
        rd1.setText(options[0]);
        rd2.setText(options[1]);
        rd3.setText(options[2]);
        rd4.setText(options[3]);

        nextbtn.setOnClickListener((v) ->{
            
            if(rgrp.getCheckedRadioButtonId()==-1){
                Toast.makeText(this, "Please select one choice", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton ans =(RadioButton) findViewById(rgrp.getCheckedRadioButtonId());

            String anstext = ans.getText().toString();

            if(anstext.equals(answers[flag])){
                correct++;
                Toast.makeText(this, "Your answer is correct", Toast.LENGTH_SHORT).show();
            }
            else{
                wrong++;
                Toast.makeText(this, "Your answer is wrong", Toast.LENGTH_SHORT).show();
            }
            flag++;
            if(score!=null){
                score.setText(""+correct);
            }
            if(flag<questions.length) {
                ques.setText(questions[flag]);
                rd1.setText(options[flag*4]);
                rd2.setText(options[flag*4 +1]);
                rd3.setText(options[flag*4 +2]);
                rd4.setText(options[flag*4 +3]);
            }
            else{
                marks = correct;
                Intent i=new Intent(getApplicationContext(),resultActivity.class);
                startActivity(i);
            }
            rgrp.clearCheck();
        });
        quitbtn.setOnClickListener((v) ->{
            Intent in=new Intent(getApplicationContext(),resultActivity.class);
            score.setText(""+0);
            startActivity(in);
        });

    }
}