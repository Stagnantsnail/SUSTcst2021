package com.example.testprocess0;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import java.util.Date;

public class MainActivity extends AppCompatActivity {
    static final int SHOW_TIME = 1;
    static final int SHOW_COUNT = 2;

    TextView tv_time;
    TextView tv_count;

    TimerThread thread_timer;
    CountThread thread_count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tv_time = (TextView) findViewById(R.id.tv_time);
        tv_count = (TextView) findViewById(R.id.tv_count);
    }

    public void onStartTimer(View v) {
        //Step2、主线程负责创建子线程，并要求子线程使用Handler传递消息Message
        thread_timer = new TimerThread();
        thread_timer.start();

        thread_count = new CountThread();
        thread_count.start();

    }

    @Override
    protected void onDestroy() {
        thread_timer.interrupt();
        thread_count.interrupt();

        super.onDestroy();
    }
    class MyHandler extends Handler {
        @Override
        public void handleMessage(@NonNull Message msg) {
            // TODO Auto-generated method stub
            switch (msg.what) {
                case SHOW_TIME:
                    Log.i("MyTest", "主线程: "
                            + Thread.currentThread().getId()
                            + " 收到 SHOW_TIME 消息");
                    tv_time.setText((String)msg.obj);
                    break;
                case SHOW_COUNT:
                    Log.i("MyTest", "主线程: "
                            + Thread.currentThread().getId()
                            + " 收到 SHOW_COUNT 消息");
                    tv_count.setText(msg.arg1 + "");
            }
            super.handleMessage(msg);
        }
    }
    //Step1 主线程需要创建用于处理子线程的处理器Handler
    Handler handler_main = new MyHandler();
    //计时线程
    class TimerThread extends Thread {
        int count = 0;
        @Override
        public void run() {
            // TODO Auto-generated method stub
            while(true) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                String str_time = new Date().toString();
                //不允许在子线程中更行视图组件，否则会报异常
                //android.view.ViewRootImpl$CalledFromWrongThreadException: Only the original thread that created a view hierarchy can touch its views.
                //tv_time.setText(str_time);

                //Step3、子线程只能通过发送消息Message通知主线程更新界面
                //通过handler发送消息到主线程
                //Message msg = new Message();
                //通过Obtain的方式效率更高
                Message msg = Message.obtain();
                msg.what = SHOW_TIME;
                msg.obj = str_time;
                //将msg发送到handler接管的线程中
                handler_main.sendMessage(msg);
                //也可以通过sendToTarget的方式发送
                //msg.setTarget(handler_main);
                //msg.sendToTarget();
                Log.i("MyTest", "子线程: " 
                + Thread.currentThread().getId() 
                + "向主线程发送 SHOW_TIME 消息");

                //Section 2: 向CountThread发送消息
                if ((count % 5) == 0) {
                    Message msg_count = Message.obtain();
                    //Message msg_count = new Message();
                    msg_count.what = SHOW_COUNT;
                    msg_count.arg1 = count;
                    //通过Bundle可以传递跟多的消息
                    Bundle data = new Bundle();
                    data.putString("count_msg", "给你个好玩的");
                    msg_count.setData(data);
                    //发送消息到CountThread
                    msg_count.setTarget(thread_count.handler_count);
                    msg_count.sendToTarget();
                }
                count++;
            }
        }
    }
    class CountThread extends Thread {
        public CountHandler handler_count;
        private int count_recv;
        private String str_recv;

        @Override
        public void run() {
            //一个线程只能有1个Looper，1个Handler
            Looper.prepare();
            handler_count = new CountHandler();
            Looper.loop();//相当于TimerThread的while循环
        }

        //处理消息的Handler，和main中的立即类的写法同样效果。
        class CountHandler extends Handler {

            @Override
            public void handleMessage(Message msg) {
                // TODO Auto-generated method stub
                switch (msg.what) {
                    case SHOW_COUNT:
                        //解析消息
                        count_recv = msg.arg1;
                        str_recv = msg.getData().getString("count_msg");
                        Log.i("MyTest", "CountThread: " + Thread.currentThread().getId() +
                                " 收到 SHOW_COUNT消息 :\n" +
                                "count: " + count_recv + "\n" +
                                "msg: " + str_recv);

                        //再想main发送count+1的消息
                        Message msg2 = Message.obtain();
                        msg2.what = SHOW_COUNT;
                        msg2.arg1 = msg.arg1 + 1;
                        msg2.setTarget(handler_main);
                        msg2.sendToTarget();

                }
                super.handleMessage(msg);
            }
        }
    }
}