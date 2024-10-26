package com.example.newapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class AnswerActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_answer);
        //获得intent引用
        Intent intent = getIntent();
        //根据KEY取出value
        String message = intent.getStringExtra("QuestionAnswer");
        //获得文本框引用，设置文字
        TextView mAnswerText = findViewById(R.id.tvAnswer);
        mAnswerText.setText(message);
    }
}