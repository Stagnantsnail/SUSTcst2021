<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>シナリオ管理</title>
    <script type="text/javascript" charset="utf-8">
        function searchScenario() {
            var scenarioGroup = document.getElementById('scenario_group').value;
            if (scenarioGroup.length > 8 || scenarioGroup.length <8) {
                alert('シナリオグループは正確入力くだい');
                return false;
            }
            if (scenarioGroup > 10001000 ) {
                alert('シナリオグループ：${scenarioGroup}存在しない、新規');
                return false;
            }
            document.forms[0].action = 'SearchServlet';
            document.forms[0].method = 'POST';
            document.forms[0].submit();
        }

        function confirmDelete() {
            if (confirm('シナリオグループ： ${scenario_no}を削除しますか？')) {
                document.forms[0].action = 'DeleteServlet';
                document.forms[0].method = 'POST';
                document.forms[0].submit();
            }
        }

        function registerScenario() {
            var scenarioIllustrate = document.getElementById('scenario_illustrate').value;
            if (scenarioIllustrate.length > 30 || scenarioIllustrate.length <5) {
                alert('シナリオNo: ${scenario_no}の文字説明正確入力くだい');
                return false;
            }
            document.forms[0].action = 'RegisterServlet';
            document.forms[0].method = 'POST';
            document.forms[0].submit();
        }

        <%--window.onload = function() {--%>
        <%--    var scenarioNo = document.getElementById('scenario_no_hidden').value;--%>
        <%--    if (scenarioNo === '' || scenarioNo === null) {--%>
        <%--        alert('シナリオグループ： ${scenario_no}存在しない、新規');--%>
        <%--    }--%>
        <%--};--%>
    </script>
</head>
<body>
<div style="align-content: center;border: black solid 1px;width: 100%;">
    <div style="margin-left: 5%;margin-top: 5%;">シナリオ管理</div>
    <div style="width: 90%;margin: 5%;background-color: darkgray">
        <div style="align-content: center;margin-left: 25%;margin-top: 5%">
            <form>
                シナリオグループ
                <input type="text" id="scenario_group" name="scenario_group" value="${param.scenario_group}">
                <input type="button" id="but" name="but" value="検索" onclick="searchScenario()">
                <div style="align-content: center;width: 50%;background-color: gainsboro;margin-bottom: 2%">
                    <div>
                        <span>シナリオNo.${scenario_no}</span>
                    </div>
                    <div>
                        <textarea id="scenario_illustrate" style="width: 96%;margin: 2%;height: 200px" placeholder="文字説明">${scenario_illustrate}</textarea>
                    </div>
                </div>
                <div style="margin-left: 25%">
                    <input type="button" value="削除" onclick="confirmDelete()">
                    <input type="button" value="登録" onclick="registerScenario()">
                </div>
                <input type="hidden" id="scenario_no_hidden" name="scenario_no_hidden" value="${scenario_no}">
            </form>
        </div>
    </div>
</div>
</body>
</html>