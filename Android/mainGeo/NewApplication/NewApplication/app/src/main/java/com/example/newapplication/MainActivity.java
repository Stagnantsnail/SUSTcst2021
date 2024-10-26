package com.example.newapplication;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.newapplication.AnswerActivity;
import com.example.newapplication.ExitActivity;

public class MainActivity extends AppCompatActivity {
    private Button mTrueButton;
    private Button mFalseButton;
    private Button mNextButton;
    private Button mPrevButton;
    private TextView mQuestionText;
    private Button mAnswerButton;

    private static final String TAG = "QuizActivity";

    private Boolean[] IsAnswered;
    private int rightCount = 0;
    private int wrongCount = 0;
    private int mCurrentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.i(TAG, "onCreate() called");

        String[] Answers = getResources().getStringArray(R.array.answers);
        String[] Questions = getResources().getStringArray(R.array.questions);
        int QuestionCount = Questions.length;
        IsAnswered = new Boolean[QuestionCount];

        mTrueButton = findViewById(R.id.btnTrue);
        mFalseButton = findViewById(R.id.btnFalse);
        mQuestionText = findViewById(R.id.tvQuestion);
        mNextButton = findViewById(R.id.btnNext);
        mPrevButton = findViewById(R.id.btnPrev);
        mAnswerButton = findViewById(R.id.btnAnswer);

        for (int i = 0; i < QuestionCount; i++) {
            IsAnswered[i] = false;
        }

        //判断题目为正确的按钮
        mTrueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String answer = Answers[mCurrentIndex];
                IsAnswered[mCurrentIndex] = true;
                if (answer.equals("true")) {
                    Toast.makeText(MainActivity.this,
                            "回答正确",
                            Toast.LENGTH_SHORT).show();
                    rightCount++;
                } else {
                    Toast.makeText(MainActivity.this,
                            "回答错误",
                            Toast.LENGTH_SHORT).show();
                    wrongCount++;
                }
                initButtonStatus();
            }
        });

        //判断题目为错误的按钮
        mFalseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (IsAnswered[mCurrentIndex])
                    return;
                String answer = Answers[mCurrentIndex];
                IsAnswered[mCurrentIndex] = true;
                if (answer.equals("true")) {
                    Toast.makeText(MainActivity.this,
                            "回答错误",
                            Toast.LENGTH_SHORT).show();
                    wrongCount++;
                } else {
                    Toast.makeText(MainActivity.this,
                            "回答正确",
                            Toast.LENGTH_SHORT).show();
                    rightCount++;
                }
                initButtonStatus();
            }
        });

        //题目显示
        mQuestionText.setText(Questions[mCurrentIndex]);

        //选择下一题的按钮
        mNextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mCurrentIndex = mCurrentIndex + 1;
                if (mCurrentIndex == QuestionCount) {
                    mCurrentIndex = mCurrentIndex - 1;
                    if (rightCount + wrongCount == QuestionCount) {
                        String result = "共答对了" + rightCount + "题\n" +
                                "答错了" + wrongCount + "题\n" +
                                "正确率为：" + (float) rightCount / QuestionCount * 100 +
                                "%";

                        Toast.makeText(MainActivity.this,
                                result,
                                Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(MainActivity.this, ExitActivity.class);
                        intent.putExtra("TrueFalseAcc", result);
                        startActivity(intent);

                        finish();
                    }
                }
                mQuestionText.setText(Questions[mCurrentIndex]);
                initButtonStatus();
            }
        });

        //选择上一题的按钮
        mPrevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mCurrentIndex = (mCurrentIndex - 1);
                if (mCurrentIndex < 0)
                    mCurrentIndex = 0;
                mQuestionText.setText(Questions[mCurrentIndex]);
                initButtonStatus();
            }

        });

        //查看答案的按钮
        mAnswerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //取出题目和答案
                String answer = Answers[mCurrentIndex];
                String question = Questions[mCurrentIndex];
                //创建QuizActivity类和AnswerActivity类的连接信封
                Intent intent = new Intent(MainActivity.this, AnswerActivity.class);
                //在intent连接信封中附加消息
                intent.putExtra("QuestionAnswer", question + "\n答案为: " + answer);
                startActivity(intent);
                Toast.makeText(MainActivity.this,
                        "答案:" + answer,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    //按钮状态不可使用(灰色)
    private void initButtonStatus() {
        mTrueButton.setEnabled(!IsAnswered[mCurrentIndex]);
        mFalseButton.setEnabled(!IsAnswered[mCurrentIndex]);
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.i(TAG, "onStart() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(TAG, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(TAG, "onPause() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(TAG, "onResume() called");
    }
}

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        // 在这里处理横屏和竖屏切换时的逻辑
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        // 在这里保存你的状态信息到 outState
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        // 在这里还原你之前保存的状态信息
    }
