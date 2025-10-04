<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.time.LocalDateTime"
    info="created by Shubhangi during jsp Training"
    buffer="16kb"
    errorPage="myerrorPage.jsp"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page Derictive Demo</title>
</head>
<body>
<h1> Page Directive Attributes Demo</h1>

<p> Today is : <%= LocalDateTime.now() %> </p>

<p> <%= 100/10 %></p>
<p> <%=100/20 %></p>
<p> <%=getServletInfo() %></p>
<p> Buffer Size is : <%= pageContext.getResponse().getBufferSize() %> bytes</p>
<p> Character Encoding is : <%= pageContext.getResponse().getCharacterEncoding() %> bytes</p>
<p> Content Type is : <%= pageContext.getResponse().getContentType() %> bytes</p>
</body>
</html>