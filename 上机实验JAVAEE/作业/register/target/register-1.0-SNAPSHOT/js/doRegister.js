function doRegister() {
    var username = $("#username");
    var password = $("#password");
    var repassword = $("#repassword");
    var loadingIndex = -1;

    if($.trim(username.val()) == "") {
        layer.msg("用户账号不能为空，请重新输入！", {time:1000, icon:5, shift:6}, function () {
            username.val("");
            username.focus();
        });
        return false;
    }

    if(password.val() != repassword.val()) {
        layer.msg("两次输入的密码不一致！请重新输入！", {time:1000, icon:5, shift:6}, function () {
            password.val("");
            repassword.val("");
            password.focus();
        });
        return false;
    }

    var flag = $("#rememberme")[0].checked;

    $.ajax({
        type: "post",
        data: {
            "username": username.val(),
            "password": password.val(),
            "rememberme": flag ? "1" : "0"
        },
        url: "/doRegister",
        dataType: "json",
        beforeSend: function () {
            loadingIndex = layer.msg('处理中', {icon: 16});
            return true;
        },
        success: function (result) {
            layer.close(loadingIndex);
            if (result.success) {
                layer.msg(result.message, {time: 1000, icon: 6, shift: 6});
            } else {
                layer.msg(result.message , {time: 1000, icon: 5, shift: 6});
            }
        },
        error: function () {
            layer.msg("注册失败！", {time: 1000, icon: 5, shift: 6});
        }
    });
}