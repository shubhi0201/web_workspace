<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Embading Java code in JSP</title>
<%! 
String[] names = { "khaki", "Aqua","GreenYellow", "crimson" ,"OrangeRed","Yellow","Pink","Brown"};

%>
</head>
<body>
<h1 style ="text-align: center;"> List of Colors</h1>
<table border="1" style="margin: auto;">
<th> Name</th>
<!-- java Scriptlet -->
<%
for(int i =0; i<names.length;i++){
%>

<tr>
<!-- java expression -->
<td bgcolor = "<%=names[i] %>" width="200"> <%=names[i] %></td>
</tr>
<% 
}
%>

</table>

</body>
<div class ="footer-style"><jsp:include page="footer.jsp"></jsp:include><!-- Include Directives --></div>
</html>