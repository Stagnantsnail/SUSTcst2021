<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="util.ScenarioDAO" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="java.sql.SQLException" %>
<html>
<head>
  <title>シナリオ管理</title>
  <script>
    function confirmDelete() {
      return confirm("本当に削除しますか？");
    }
  </script>
</head>
<body>
<div style="align-content: center;border: black solid 1px;width: 100%;">
  <div style="margin-left: 5%;margin-top: 5%;">シナリオ管理</div>
  <div style="width: 90%;margin: 5%;background-color: darkgray">
    <div style="align-content: center;margin-left: 25%;margin-top: 5%">
      <form action="" method="post">
        シナリオグループ
        <input type="text" id="scenario_group" name="scenario_group">
        <input type="button" id="but" name="but" value="検索" onclick="searchScenario()">
        <div style="align-content: center;width: 50%;background-color: gainsboro;margin-bottom: 2%">
          <div>
            <span>シナリオ</span>
            <input type="text" id="scenario_no" name="scenario_no" readonly>
          </div>
          <div>
            <textarea id="scenario_illustrate" style="width: 96%;margin: 2%;height: 200px" placeholder="文字説明"></textarea>
          </div>
        </div>
        <div style="margin-left: 25%">
          <input type="reset" value="削除" onclick="return confirmDelete()">
          <input type="submit" value="登録" onclick="return saveScenario()">
        </div>
      </form>
    </div>
  </div>
</div>

<%
  String scenarioGroup = request.getParameter("scenario_group");
  String scenarioNo = "";
  String scenarioIllustrate = "";

  if (scenarioGroup != null && !scenarioGroup.isEmpty()) {
    try {
      ResultSet rs = ScenarioDAO.getScenarioByGroup(scenarioGroup);
      if (rs.next()) {
        scenarioNo = rs.getString("SCENARIO_NO");
        scenarioIllustrate = rs.getString("SCENARIO_ILLUSTRATE");
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  if ("POST".equalsIgnoreCase(request.getMethod())) {
    String action = request.getParameter("but");
    if ("削除".equals(action)) {
        try {
          if (ScenarioDAO.deleteScenario(scenarioGroup)) {
            out.println("<script>alert('删除成功');</script>");
          } else {
            out.println("<script>alert('删除失败');</script>");
          }
        } catch (SQLException e) {
          e.printStackTrace();
        }
    } else if ("登録".equals(action)) {
      try {
        if (ScenarioDAO.updateScenario(scenarioGroup, scenarioNo, scenarioIllustrate)) {
          out.println("<script>alert('更新成功');</script>");
        } else {
          out.println("<script>alert('更新失败');</script>");
        }
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }
%>

<script>
  function searchScenario() {
    var scenarioGroup = document.getElementById('scenario_group').value;
    window.location.href = '?scenario_group=' + encodeURIComponent(scenarioGroup);
  }

  function saveScenario() {
    document.forms[0].submit();
    return false;
  }
</script>
</body>
</html>