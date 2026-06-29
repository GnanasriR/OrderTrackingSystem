<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="newRecord">
Enter Customer Name : <input type="text" name="customerName"/>
Enter order Item :<input type= "text" name="orderItem"/>
Enter Order Date : <input type = "date" name="orderDate"/>
Enter delivery Date : <input type = "date" name="deliveryDate"/>
Enter Status : <input type="text" name="status"/>
Enter remarks: <input type="text" name="remarks"/>
<button type="submit">ADD ORDER</button>
</form>
</body>
</html>