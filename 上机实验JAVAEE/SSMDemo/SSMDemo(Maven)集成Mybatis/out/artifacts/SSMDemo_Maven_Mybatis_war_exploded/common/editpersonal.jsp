<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>个人资料维护</title>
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

<div id="login" class="easyui-window" title="个人资料维护"
     data-options="modal:true,closed:false,iconCls:'Lockgo',minimizable:false,closable : false,maximizable : false"
     style="width:450px;padding:20px 70px 20px 70px;">
    <form id="fm" method="Post" οnsubmit="return validateForm();">
    <div style="margin-bottom: 20px; width: 300px; display: none">
        <input id="uid" class="easyui-textbox" name="Id" type="text" style="width: 100%"
            data-options="label:'用户编号:',required:false,readonly:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="uname" class="easyui-textbox" name="userName" style="width: 100%" data-options="label:'用户名:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="rname" class="easyui-textbox" name="realName" style="width: 100%" data-options="label:'真实姓名:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="upassword" class="easyui-textbox" name="password" style="width: 100%"
            data-options="label:'密码:',required:true">
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="phonenumber" class="easyui-textbox" name="telephone" style="width: 100%"
            data-options="label:'电话号码:',prompt:'请输入正确的手机号码',required:true,validType:'telNum'"/>

    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="province" class="easyui-combobox" name="province" label="省市" style="width: 100%"
            data-options="valueField:'id',textField:'text',url:'./ProvinceCity/ProvinceHandler?action=GetAll',
                    onSelect: function(rec){
                        var url = './ProvinceCity/ProvinceHandler?action=GetCity&province=' + rec.id;
                        $('#cc2').combobox('reload', url);
                    },required:true" />
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="cc2" class="easyui-combobox" name="City" label="市(区)" style="width: 100%"
            data-options="valueField: 'id', textField: 'text',required:true" />
    </div>
    <div style="margin-bottom: 20px; width: 300px;">
        <input id="cc3" class="easyui-combobox" name="GC" label="所属部门" style="width: 100%"
            data-options="valueField:'id',textField:'text', url: '/Department/DPHandler?action=GetAll',required:true">
    </div>
    </form>
    <div id="dlg-buttons" style="margin-bottom: 20px; width: 300px;">
        <div style="text-align:center;padding:10px">
            <a href="javascript:void(0)" class="easyui-linkbutton" iconcls="icon-ok" onclick="saveUser()">保存</a>&nbsp;&nbsp;
            <a href="javascript:void(0)" class="easyui-linkbutton" iconcls="icon-cancel" onclick="$('#dlg').dialog('close')">
                取消</a>
        </div>
    </div>
</div>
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

        function submitForm(){
            $('#fm').form('submit');
        }
        function clearForm(){
            $('#fm').form('clear');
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
        }//getBrowserType() end

        $.extend($.fn.validatebox.defaults.rules, {
            phoneNum: { //验证手机号
                validator: function(value, param){
                    return /^1[3-8]+\d{9}$/.test(value);
                },
                message: '请输入正确的手机号码。'
            },
            telNum:{ //既验证手机号，又验证座机号
                validator: function(value, param){
                    return /(^(0[0-9]{2,3}\-)?([2-9][0-9]{6,7})+(\-[0-9]{1,4})?$)|(^(()|(\d{3}\-))?(1[358]\d{9})$)/.test(value);
                },
                message: '请输入正确的电话号码。'
            }
        });

    </script>
</body>
</html>