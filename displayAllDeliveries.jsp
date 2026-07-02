<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.delivery.bean.DeliveryBean" %>
<%@ page import="java.util.ArrayList" %>
<% ArrayList<DeliveryBean> list=(ArrayList<DeliveryBean>)request.getAttribute("result"); %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% if(list.size()==0){ %>
<h2>No Records Available!</h2>
<%}
else{ %>
<table border="1">
<tr>
<th>deliveryID</th>
<th>DeliveryPerson</th>
<th>CustomerName</th>
<th>DeliveryItem</th>
<th>Deliverydate</th>
<th>Status</th>
<th>Remarks</th>
</tr>

<%for(DeliveryBean bean:list){%>
<tr>
<td><%=bean.getDeliveryId() %></td>
<td><%=bean.getDeliveryPerson() %></td>
<td><%=bean.getCustomerName() %></td>
<td><%=bean.getDeliveryItem() %></td>
<td><%=bean.getDeliveryDate() %></td>
<td><%=bean.getStatus() %></td>
<td><%=bean.getRemarks() %></td>
</tr>
<%} %>
</table>

<%
} %>


</body>
</html>