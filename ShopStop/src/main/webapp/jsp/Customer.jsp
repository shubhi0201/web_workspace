<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Java Bean Demo</title>
</head>
<body>
<h1> Using Java Bean(Reusable Component) in JSP</h1>
<hr>
<jsp:useBean id="cust1" scope="session"
		class="com.coforge.training.shopstop.bean.Customer"></jsp:useBean>
	<jsp:setProperty property="customerId" name="cust1" value="101" />
	<jsp:setProperty property="firstName" name="cust1" value="James" />
	<jsp:setProperty property="lastName" name="cust1" value="Gosling" />
	<jsp:setProperty property="goldCustomer" name="cust1" value="true" />
	<h2> Customer Details </h2>
	<h4> Customer Id <jsp:getProperty property="customerId" name="cust1" /></h4>
	<h4> Customer Id <jsp:getProperty property="firstName" name="cust1" /></h4>
	<h4> Customer Id <jsp:getProperty property="lastName" name="cust1" /></h4>
	<h4> Customer Id <jsp:getProperty property="goldCustomer" name="cust1" /></h4>
	<hr>
	<jsp:useBean id="cust2" scope="session"
		class="com.coforge.training.shopstop.bean.Customer"></jsp:useBean>
	<jsp:setProperty property="customerId" name="cust2" value="102" />
	<jsp:setProperty property="firstName" name="cust2" value="shubhangi" />
	<jsp:setProperty property="lastName" name="cust2" value="Tiwari" />
	<jsp:setProperty property="goldCustomer" name="cust2" value="true" />
	<h2> Customer Details </h2>
	<h4> Customer Id <jsp:getProperty property="customerId" name="cust2" /></h4>
	<h4> Customer Id <jsp:getProperty property="firstName" name="cust2" /></h4>
	<h4> Customer Id <jsp:getProperty property="lastName" name="cust2" /></h4>
	<h4> Customer Id <jsp:getProperty property="goldCustomer" name="cust2" /></h4>
</body>
</html>