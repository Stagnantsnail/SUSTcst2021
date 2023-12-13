<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title></title>
    <meta http-equiv="pragma" content="no-cache" />
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />

    <link rel="stylesheet" type="text/css" href="../js/easyui/themes/default/easyui.css">
    <link rel="stylesheet" type="text/css" href="../js/easyui/themes/icon.css">
    <link rel="stylesheet" type="text/css" href="../js/easyui/demo/demo.css">
    <script type="text/javascript" src="../js/easyui/jquery.min.js"></script>
    <script type="text/javascript" src="../js/easyui/jquery.easyui.min.js"></script>
    <script type="text/javascript" src="../js/easyui/locale/easyui-lang-zh_CN.js"></script>

</head>
<body>
<center>
    <form id="fm" method="Post" οnsubmit="return validateForm();">
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="uid" class="easyui-textbox" name="Id" type="text" style="width: 100%"
            data-options="label:'用户编号:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="uname" class="easyui-textbox" name="Name" style="width: 100%" data-options="label:'用户名:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="upassword" class="easyui-textbox" name="Password" style="width: 100%"
            data-options="label:'密码:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="email" class="easyui-textbox" name="Email" style="width: 100%" data-options="label:'电子邮箱:',required:true,validType:'email'">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="phonenumber" class="easyui-textbox" name="Phonenumber" style="width: 100%"
            data-options="label:'电话号码:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="cc1" class="easyui-combobox" name="Role" label="角色" style="width: 100%"
            data-options="valueField:'id',textField:'text',url:'/Role/RoleHandler?action=GetAll',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="cc2" class="easyui-combobox" name="JT" label="所属集团" style="width: 100%"
            data-options="valueField: 'id', textField: 'text', url: '/JT/JTHandler?action=GetAll',
                    onSelect: function(rec){
                        var url = '/GC/GCHandler?action=GetGC&jt=' + rec.id;
                        $('#cc3').combobox('reload', url);
                    },required:true" />
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="cc3" class="easyui-combobox" name="GC" label="所属工厂" style="width: 100%"
            data-options="valueField:'id',textField:'text', url: '/GC/GCHandler?action=GetAll',required:true">
    </div>
    </form>
    <div id="dlg-buttons">
        <a href="#" class="easyui-linkbutton" iconcls="icon-ok" onclick="saveUser()">保存</a>
        <a href="#" class="easyui-linkbutton" iconcls="icon-cancel" onclick="javascript:$('#dlg').dialog('close')">
            取消</a>
    </div>
</center>
    <script type="text/javascript">
        function saveUser() {
            if (getBrowserType() == "Chrome") {
                //ajax提交表单验证方式
                var validate = $("#fm").form('validate');
                if (!validate) {
                    $.messager.alert("提示", '请正确填写表单！', "", function () {
                        $("#fm").find(".validatebox-invalid:first").focus();
                    });
                    return false;
                }
                $.ajax({
                    url: '/User/UserHandler?action=Add',
                    type: "Post",
                    data: $("#fm").serialize(), //将表单序列化
                    success: function (data) {
                        data = eval('(' + data + ')');      //将一个json字符串解析成js对象
                        //ajax方式直接将后台的json字符串转换为json对象，即这里的data已经是json对象，不需要转换
                        $.messager.alert("提示", data.Message, 'info'); //显示后台信息
                        if (data.Success) {
                            location.href = '/User/Show.html';
                        }
                    },
                    error: function (XMLHttpRequest, textStatus, errorThrown) {
                        alert(XMLHttpRequest.status);
                        alert(XMLHttpRequest.readyState);
                        alert(textStatus);
                    }
 
                });
            } else {
                $('#fm').form('submit', {
                    url: '/User/UserHandler.ashx?action=Add',
                    onSubmit: function () {
                        //验证表单是否合法
                        return $(this).form('validate');
                    },
                    success: function (data) {
                        data = eval('(' + data + ')');      //将一个json字符串解析成js对象
                        $.messager.alert("操作提示", data.Message, 'info'); //提示后台错误信息
                        if (data.Success) {
                            location.href = '/User/Show.html';
                        }
                    }
                });
            }
        }

        function getBrowserType()
        {
            var userAgent = navigator.userAgent; //取得浏览器的userAgent字符串
            var isOpera = userAgent.indexOf("Opera") > -1; //判断是否Opera浏览器
            // var isIE = userAgent.indexOf("compatible") > -1 && userAgent.indexOf("MSIE") > -1 && !isOpera; //判断是否IE浏览器
            var isIE=window.ActiveXObject || "ActiveXObject" in window
            // var isEdge = userAgent.indexOf("Windows NT 6.1; Trident/7.0;") > -1 && !isIE; //判断是否IE的Edge浏览器
            var isEdge = userAgent.indexOf("Edge") > -1; //判断是否IE的Edge浏览器
            var isFF = userAgent.indexOf("Firefox") > -1; //判断是否Firefox浏览器
            var isSafari = userAgent.indexOf("Safari") > -1 && userAgent.indexOf("Chrome") == -1; //判断是否Safari浏览器
            var isChrome = userAgent.indexOf("Chrome") > -1 && userAgent.indexOf("Safari") > -1&&!isEdge; //判断Chrome浏览器

            if (isIE)
            {
                var reIE = new RegExp("MSIE (\\d+\\.\\d+);");
                reIE.test(userAgent);
                var fIEVersion = parseFloat(RegExp["$1"]);
                if(userAgent.indexOf('MSIE 6.0')!=-1){
                    return "IE6";
                }else if(fIEVersion == 7)
                { return "IE7";}
                else if(fIEVersion == 8)
                { return "IE8";}
                else if(fIEVersion == 9)
                { return "IE9";}
                else if(fIEVersion == 10)
                { return "IE10";}
                else if(userAgent.toLowerCase().match(/rv:([\d.]+)\) like gecko/)){
                    return "IE11";
                }
                else
                { return "0"}//IE版本过低
            }//isIE end

            if (isFF) { return "FF";}
            if (isOpera) { return "Opera";}
            if (isSafari) { return "Safari";}
            if (isChrome) { return "Chrome";}
            if (isEdge) { return "Edge";}
        }//myBrowser() end

    </script>
</body>
</html>