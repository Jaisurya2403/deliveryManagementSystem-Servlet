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
DeliveryPerson: <input type="text" name="deliveryPerson"><br>
CustomerName: <input type="text" name="customerName"><br>
DeliveryItem: <input type="text" name="deliveryItem"><br>
DeliveryDate: <input type="date" name="deliveryDate"><br>
Status: <input type="text" name="status"><br>
Remarks: <input type="text" name="remarks"><br>
<input type="hidden" name="operation" 
value="newRecord">
<input type="submit" value="Add Delivery">
</form>

</body>
</html>