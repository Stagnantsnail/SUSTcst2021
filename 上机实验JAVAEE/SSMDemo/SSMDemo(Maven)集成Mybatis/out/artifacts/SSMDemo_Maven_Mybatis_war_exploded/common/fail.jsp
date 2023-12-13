<%--
  Created by IntelliJ IDEA.
  User: Semoon
  Date: 2020-03-07
  Time: 20:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>操作失败</title>
    <link rel="stylesheet" type="text/css" href="./js/easyui/themes/default/easyui.css">
    <link rel="stylesheet" type="text/css" href="./js/easyui/themes/icon.css">
    <link rel="stylesheet" type="text/css" href="./js/easyui/demo/demo.css">
    <script type="text/javascript" src="./js/easyui/jquery.min.js"></script>
    <script type="text/javascript" src="./js/easyui/jquery.easyui.min.js"></script>

    <link rel="stylesheet" type="text/css" href="./js/easyui/themes/gray/easyui.css">
    <link rel="stylesheet" type="text/css" href="./css/icon.css">
</head>
<body>

<div id="login" class="easyui-dialog" title="出错提示"
     data-options="modal:true,closed:false,iconCls:'icon-cancel',minimizable:false"
     style="width:300px;padding:20px 70px 20px 70px;">
    <div class="msg" style="font-size:16px;alignment: right">
        <span style="alignment: center">登录操作失败!</span><p><p></p>
        <span style="alignment: right">
            <a href="javascript:history.go(-1);" class="easyui-linkbutton"
               data-options="iconCls:'icon-ok'" style="margin-left:100px;padding:5px 0px;width:100px;">
                <span style="font-size:14px;">重新登录</span>
            </a>
        </span>
    </div>
</div>

</body>
</html>
