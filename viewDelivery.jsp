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
CustomerName: <input type="text" name="customerName"><br>
DeliveryDate: <input type="date" name="deliveryDate"><br>
<input type="hidden" name="operation" 
value="viewRecord"><br>
<input type="submit" value="View Record">
</form>

</body>
</html>