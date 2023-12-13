package com.example.testservice;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Section 1：调用系统服务 notification
        Button btn_sendNtf = (Button)findViewById(R.id.btn_sendNtf);
        Button btn_cancelNtf = (Button)findViewById(R.id.btn_cancelNtf);

        btn_sendNtf.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                //构建Notification
                Notification.Builder builder = new Notification.Builder(MainActivity.this);
                builder.setSmallIcon(R.drawable.ic_launcher_background)
                        .setTicker("滚动提示")
                        .setWhen(System.currentTimeMillis())
                        .setContentTitle("通知标题")
                        .setContentText("通知正文")
                        .setDefaults(Notification.DEFAULT_ALL);//设置通知的提醒方式，闪灯，铃声，震动等

                //点击notification后意图执行的动作, 此处为启动之前的一个activity
                Intent intent = new Intent();
                intent.setAction("com.example.testactivity.ActivityB");
                intent.addCategory(Intent.CATEGORY_DEFAULT);

                // 延迟执行的Intent
                PendingIntent pendingintent = PendingIntent.getActivity(MainActivity.this, 0, intent, 0);
                builder.setContentIntent(pendingintent);
                builder.setContentInfo("启动ActivityB");

                //生成Notification对象
                Notification notification = builder.getNotification();
                notification.flags |= Notification.FLAG_AUTO_CANCEL;

                //获取系统服务的统一方式getSystemService(系统服务的名称常量)
                NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

                //通知ID必须唯一，根据该ID可以取消通知
                manager.notify(0x101, notification);

            }
        });
        btn_cancelNtf.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                //获取系统服务的统一方式getSystemService(系统服务的名称常量)
                NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                manager.cancel(0x101);

            }
        });
    }
    //Section3: 通过Bind/unBind起停服务
    private MyService.MyBinder myBinder;
    private ServiceConnection conn;
    public void ctrlService2(View v) {
        //todo: 设置Intent
        Intent intent = new Intent();
        intent.setAction("com.example.testservices.MyService");
        intent.setPackage("com.example.testservices");

        int id = v.getId();
        if (id == R.id.btn_bindSrv) {
            conn = new ServiceConnection() {
                @Override
                public void onServiceDisconnected(ComponentName name) {
                    // TODO Auto-generated method stub
                    Log.i("MyTest", "onServiceDisconnected");
                }

                @Override
                public void onServiceConnected(ComponentName name, IBinder service) {
                    // TODO Auto-generated method stub
                    Log.i("MyTest", "onServiceConnected");
                    //传入的Service对象就是MyServie的Onbind中的返回值，即MyBinder
                    myBinder = (MyService.MyBinder)service;

                }
            };
            //绑定服务
            bindService(intent, conn, BIND_AUTO_CREATE);
        }
        else if (id == R.id.btn_unbindSrv) {
            if (conn != null) {
                //解除服务绑定，断开MyBinder通路
                unbindService(conn);
            }
        }
        else if (id == R.id.btn_getNumber) {
            int num;
            //调用通道中的服务getNumber
            num = myBinder.getNumber();
            Toast.makeText(getApplicationContext(),
                    "当前Number: " + num,
                    Toast.LENGTH_SHORT).show();
        }
    }
}