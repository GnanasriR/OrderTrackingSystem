<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.order.bean.OrderBean" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String message = (String)request.getAttribute("message");
if(message != null){
%>
<h3><%= message %></h3>
<%}else{
	List<OrderBean> orderList = (List<OrderBean>)request.getAttribute("orderList");
%>
<table border ="1">
<tr>
	<th>ORDER ID</th>
	<th>CUSTOMER NAME</th>
	<th>ORDER ITEM</th>
	<th>ORDER DATE</th>
	<th>DELIVERY ITEM</th>
	<th>STATUS</th>
	<th>REMARKS</th>
</tr>
<% for(OrderBean Orderbean : orderList){ %>
<tr>
	<td><%= Orderbean.getOrderId() %></td>
	<td><%= Orderbean.getCustomerName() %></td>
	<td><%= Orderbean.getOrderItem() %></td>
	<td><%= Orderbean.getOrderDate() %></td>
	<td><%= Orderbean.getDeliveryDate() %></td>
	<td><%= Orderbean.getStatus() %></td>
	<td><%= Orderbean.getRemarks() %></td>
</tr>
<%}
 
 }%>

</body>
</html>