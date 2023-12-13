package com.example.testasyntask0;

import androidx.appcompat.app.AppCompatActivity;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ProgressBar bar = null;
    private String filename;
    private DownloadTask downloadtask = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bar = (ProgressBar) findViewById(R.id.progressBar);
    }

    public void onDownload(View v) {
        filename = "test.bmp";
        downloadtask = new DownloadTask();
        downloadtask.execute(filename);
    }
    public void onCancel(View v) {
        downloadtask.cancel(false);
    }

    //继承自纯虚类
    class DownloadTask extends AsyncTask<String, Integer, Boolean> {
        //doInBackground在后台单独的线程中执行，所以不允许直接更新UI组件
        @Override
        protected Boolean doInBackground(String... params) {
            // TODO Auto-generated method stub
            Log.i("MyTest", "开始下载文件：" + params[0]);
            for (int i = 1; i <= 100; i++) {
                if (isCancelled()) {
                    return false;
                }
                Log.i("MyTest", "下载进度：" + i);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }//模拟文件下载

                publishProgress(i); //以当前的i模拟已经下载的文件大小
            }

            return true;
        }

        @Override
        protected void onPreExecute() {
            // TODO Auto-generated method stub
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(Boolean result) {
            // TODO Auto-generated method stub
            if (result) {
                Toast.makeText(getApplicationContext(), "文件下载成功", Toast.LENGTH_LONG).show();
            }
            else {
                Toast.makeText(getApplicationContext(), "文件下载失败", Toast.LENGTH_LONG).show();
            }
            super.onPostExecute(result);
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            // TODO Auto-generated method stub
            bar.setProgress(values[0]);
            super.onProgressUpdate(values);
        }

        @Override
        protected void onCancelled(Boolean result) {
            // TODO Auto-generated method stub
            Toast.makeText(getApplicationContext(), "文件下载取消", Toast.LENGTH_SHORT).show();
            bar.setProgress(0);

            super.onCancelled(result);
        }

    }
}