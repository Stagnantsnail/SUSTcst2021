<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
	String webSite = request.getParameter("webSite");
	String url = request.getParameter("url");	
   out.println("{\"网站名\":\"" + webSite + "\";");
   out.println("\"URL地址\":\"" + url + "\"}");   
%>