package com.example.testservice;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

import java.util.Date;

public class MyService extends Service {
    private int number = 0;
    private boolean flag = true;
    //创建数据通道的实例
    private IBinder myBinder = new MyBinder();

    private Thread worker = new Thread(){

        @Override
        public void run() {
            // TODO Auto-generated method stub
            while (flag) {
                try {
                    //休眠3000ms，释放CPU的控制权，使得其他线程有机会得到调度
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }//block thread 1000ms
                number++;
                Log.i("MyTest", "worker wakeup " + new Date().toString());
            }
            //super.run();
        }
    };
    public MyService() {
    }
    //构建数据通道对象
    class MyBinder extends Binder {
        //数据通道对外提供的服务
        public int getNumber() {
            return number;
        }
    }
    @Override
    public IBinder onBind(Intent intent) {
        Log.i("MyTest", "MyService onBind");
        //启动工作线程
        worker.start();
        //返回一个binder通道
        return myBinder;
    }
    @Override
    public boolean onUnbind(Intent intent) {
        // TODO Auto-generated method stub
        Log.i("MyTest", "MyService onUnbind");
        flag = false;
        return super.onUnbind(intent);
    }
}
