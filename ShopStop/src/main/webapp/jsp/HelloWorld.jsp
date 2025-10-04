<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My first JSP</title>
<style>
h1 {
	color: blue;
	text-align: center;
}

hr {
	color: red;
}

p {
	font-size: 20px;
	font-family: Arial, Helvetica, sans-serif;
	color: green;
	text-align: center;
}



.footer-style {
    background: yellow;
    color: white;
    padding: 15px;
    text-align: center;
}
</style>
</head>
<body style= " background-color : aqua;">
<h1> Hello World from JSP</h1>  <!--  Static content -->
<hr>

<!--  Scriptlet used to generate Dynamic content -->
<%
out.print("Hello From JavaScriptlet<br>");

out.print("Your IP adress is : "+ request.getRemoteAddr());

%>
<!-- JSP expression -->
<p><strong> Today Date is "<%= new Date().toLocaleString() %>"
</strong>
</p>
<p><strong> Sum of 10 and 20 is a :  "<%= 10+20 %>"
</strong>
</p>
<p><strong> Today Date is "<%= String.valueOf("hello.jsp").toUpperCase() %>"
</strong>
</p>

<div class ="footer-style"><jsp:include page="footer.jsp"></jsp:include><!-- Include Directives --></div>

</body>
</html>