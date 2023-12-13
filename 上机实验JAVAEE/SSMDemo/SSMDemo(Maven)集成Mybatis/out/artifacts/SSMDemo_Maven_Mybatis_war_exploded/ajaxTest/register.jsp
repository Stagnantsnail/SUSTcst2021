<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
	String name = request.getParameter("name");
	String password = request.getParameter("passwd");	
   out.print("{\"name\":\"" + name + "\",");
   out.print("\"password\":\"" + password + "\"}");   
%>