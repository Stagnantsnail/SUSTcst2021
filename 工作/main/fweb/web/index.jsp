<%@ page import="Pojo.Student" %>
<%@ page import="Service.StudentService" %>
<%@ page import="Service.Impl.StudentServiceImpl" %><%--
  Created by IntelliJ IDEA.
  User: shixi2501
  Date: 2024/10/14
  Time: 16:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Title</title>
  <style>

    div{
      float: left;
    }
    .d{
      width:70%;
      text-align: center;
      margin-left:15%;
      padding-top: 10px;
      padding-bottom: 10px;
    }
    .d1{
      width: 40%;
      text-align: right;
    }
    .d2{
      width: 60%;
      text-align: left;
    }

  </style>

  <script>

    function display() {
      alert("你好");

    }

  </script>

</head>
<body>
<div style="width: 99% ; text-align: center">
  <div class="d" style="font-size: 80px;font-weight: bold">
    村野证券登录系统
  </div>

  <div class="d" style="text-align: left; padding-left: 12%">
    个人信息(注:*为必须入力项 )
  </div>

  <form action="loginManagement" method="post">
    <div class="d" onchange="">

      <div class="d1">
        帐&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号<span>(*)</span>
      </div>

      <div class="d2">
        <input class="i" id="username"  name="username" value ="" onchange="display()">
        <span id="sname">(最多输入30位)</span>
      </div>

    </div>

    <div class="d">


      <div class="d1">
        密&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;码<span>(*)</span>
      </div>

      <div class="d2">
        <input class="i" id="password" name="password"    value ="" onblur="">
        <span id="spassword">(最多输入18位)</span>
      </div>


    </div>

    <div style="width: 100%"> <hr></div>
    <div class="d">
      <div style="width: 45%;text-align: right;float: left;padding-right: 5%">
        <button onclick="" type="reset">清    空</button>
      </div>

      <div style="width: 45%;text-align: left;float: left;padding-left: 5%">
        <button onclick="" type="submit">登   录</button>
      </div>
    </div>

  </form>

</div>

</body>
</html>
