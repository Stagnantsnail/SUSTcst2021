package com.example.testwebview;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;

public class MainActivity extends AppCompatActivity {

    private WebView wv = null;

    private String strBaseUrl = "http://192.168.108.75:8000/";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wv = (WebView)findViewById(R.id.wv);
        //设置webview允许使用Java Script
        wv.getSettings().setJavaScriptEnabled(true);
        //允许在页面上显示缩放的浮动按钮
        wv.getSettings().setBuiltInZoomControls(true);
        //WebChromeClient主要辅助WebView处理Javascript的对话框、网站图标、网站title、加载进度等
        wv.setWebChromeClient(new WebChromeClient());

        //WebViewClient主要帮助WebView处理各种通知、请求事件
        wv.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                wv.loadUrl(url);//否则打开系统浏览器来显示链接
                return true;
            }
        });

        //增加JavaScript接口类PersonService, 将Java对象 Person 暴露给JavaScript
        wv.addJavascriptInterface(new Person(), "PersonService");


    }
    //装载远程web页面
    public void onLoadWeb(View v) {
        //wv.loadUrl("http://web.usts.edu.cn");


        //wv.loadUrl(strBaseUrl + "img/0.jpg");
        wv.loadUrl("http://www.baidu.com/");
    }
    //装载本地web页面
    public void onLoadClient(View v) {
//        wv.loadData("<H1>Hello Android Web!!!</H1>", "text/html", "utf-8");

        try {
            InputStream is = getAssets().open("html/list.html");
            byte[] bytes = new byte[is.available()];
            is.read(bytes);
            is.close();
            String strHtml = new String(bytes);
            //01, 需要在html页面中静态指定 base href， （将前面更换为打开list_with_local.html
            //wv.loadData(strHtml, "text/html", "utf-8");
            //String strHtml = "<html><body>'%28' is the code for '('</body></html>";
            //String encodedHtml = Base64.encodeToString(strHtml.getBytes(), Base64.NO_PADDING);
            //wv.loadData(encodedHtml, "text/html", "base64");

            //02, 相当于在html中增加如下标签
            //<base href="http://192.168.8.8:8080/WeiXin/"/>, html中 img是以baseUrl为根目录的
            //wv.loadDataWithBaseURL(strBaseUrl, strHtml, "text/html", "utf-8", null);

            //03, 将图片资源放置在本地，以节省用户流量，此时，html中img访问的是asset中的img
            wv.loadDataWithBaseURL("file:///android_asset/", strHtml, "text/html", "utf-8", null);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    //调用web页面中的java script, (提前设置好addJavascriptInterface，load Html页面)
    public void onInvokeJs(View v) {
        //不要忘记之前需要使能webview的Java script功能
        wv.loadUrl("javascript:showContent();");
        Log.i("MyTest", "Invoke JS");
        //wv.loadDataWithBaseURL("file:///android_asset/", "javascript:showContent();", "text/html", "utf-8", null);
    }
    /*
    public void onJsInvokeJava(View v) {
        String html = "<span id=\"spname\"></span>";
        html += "<script type=\"text/javascript\">";
        //html += "var name = window.service.getName();";
        //html += "window.document.getElementById('spname').innerHTML = name;";
        html += "var manager = window.service.getManager();";
        html += "var mgrobj = eval(\"(\" + manager + \")\");";
        html += "var str = mgrobj.name + \",\" + mgrobj.sex + \",\" + mgrobj.age;";
        html += "window.document.getElementById('spname').innerHTML = str;";
        html += "</script>";
        wv.loadData(html, "text/html", "utf-8");
    }
    */
    public void onJsInvokeJava(View v) {
        Intent intent = new Intent(MainActivity.this, ActivityB.class);
        startActivity(intent);
    }
    class Person {
        @JavascriptInterface
        public String getName() {
            return "Hello, Android!";
        }
        @JavascriptInterface
        public String toString() {
            JSONObject json = new JSONObject();
            try {
                json.put("name", "CaoCao");
                json.put("sex", "male");
                json.put("age", 25);
            } catch (JSONException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            //{name:'frank',sex:'male',age:33}
            return json.toString();
        }
        @JavascriptInterface
        public void toActivityB() {
            Intent intent = new Intent(MainActivity.this, ActivityB.class);
            startActivity(intent);
        }
    }
}
