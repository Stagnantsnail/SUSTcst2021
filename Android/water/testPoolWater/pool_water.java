package com.example.testpoolwater0;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private int water_count = 0;
    //阀门保存到数组中，方便控制（开关箱）
    private ArrayList<ValveThread> InputThrds = null;
    private ArrayList<ValveThread> OutputThrds = null;

    private TextView tv_numInput, tv_numOutput;
    private ProgressBar bar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bar = (ProgressBar) findViewById(R.id.progressBar);
        tv_numInput = (TextView) findViewById(R.id.tv_numInput);
        tv_numOutput = (TextView) findViewById(R.id.tv_numOutput);

        bar.setProgress(water_count);

        InputThrds = new ArrayList<ValveThread>();
        OutputThrds = new ArrayList<ValveThread>();
    }


    private Handler handler_main = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == ValveThread.WATER_INPUT) {
                water_count++;
            }
            else if (msg.what == ValveThread.WATER_OUTPUT) {
                water_count--;
            }
            bar.setProgress(water_count);
            super.handleMessage(msg);
        }

    };

    public void onCtrlValve (View v) {
        ValveThread t = null;
        switch (v.getId()) {
            case R.id.btn_incInput:
                t = new ValveThread(InputThrds.size(), 200, ValveThread.WATER_INPUT);
                //将阀门加入控制箱
                InputThrds.add(t);
                t.start();
                break;
            case R.id.btn_decInput:
                t = InputThrds.remove(InputThrds.size()-1);
                t.close();
                break;
            case R.id.btn_incOutput:
                t = new ValveThread(InputThrds.size(), 200, ValveThread.WATER_OUTPUT);
                //将阀门加入控制箱
                OutputThrds.add(t);
                t.start();
                break;
            case R.id.btn_decOutput:
                t = OutputThrds.remove(OutputThrds.size()-1);
                t.close();
                break;
        }
        //更新界面上阀门的数量
        tv_numInput.setText(InputThrds.size() + "");
        tv_numOutput.setText(OutputThrds.size() + "");
    }

    class ValveThread extends Thread {
        static final int WATER_INPUT = 1;
        static final int WATER_OUTPUT = 2;
        private int id = 0;
        private long ms = 0; //进水速度
        private int cltr_what = 0; //进水 or 出水
        boolean closed = false;


        public ValveThread(int id, long ms, int cltr_what) {
            super();
            this.id = id;
            this.ms = ms;
            this.cltr_what = cltr_what;
        }

        //关闭阀门
        public void close() {
            closed = true;
        }
        //通过线程的start，开启阀门
        @Override
        public void run() {
            // TODO Auto-generated method stub
            while (!closed) {
                Message msg = Message.obtain();
                msg.what = cltr_what;
                msg.arg1 = id;
                //对外发送进水和出水的消息
                handler_main.sendMessage(msg);

                //控制进出水的速度
                try {
                    sleep(ms);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
            super.run();
        }

    }
}