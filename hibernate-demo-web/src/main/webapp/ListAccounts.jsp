<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,
    com.coforge.training.hibernatewebdemo.dao.Accountdao,
    com.coforge.training.hibernatewebdemo.model.Account" %>
    <%
    Accountdao dao = new Accountdao();
    List<Account> accounts = dao.getAll(); 
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Accounts</title>
<style>
    body { font-family: Arial, sans-serif; background: #fff7ed; padding: 2rem; }
    h1 { color: #f97316; text-align: center; }
    table { width: 90%; margin: auto; border-collapse: collapse; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
    th { background: #f97316; color: #fff; padding: 12px; }
    td { padding: 10px; border-bottom: 1px solid #ddd; }
    tr:nth-child(even) td { background: #fef3c7; }
  </style>
</head>
<body>
 
</body>
</html>