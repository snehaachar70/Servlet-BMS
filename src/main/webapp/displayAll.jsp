<%@page import="com.dcl.bms.model.Bike"%>
<%@page import="com.dcl.bms.Repository.BikeRepository"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<Bike> bikes = (List) request.getAttribute("key");
	%>

	<table border=" ">
		<tr>
			<th>BikeId</th>
			<th>Model</th>
			<th>Brand</th>
			<th>Color</th>
			<th>Price</th>
		</tr>
		
		<%for (Bike bike: bikes){ %>
		<tr>
		<td><%=bike.getId()%></td>
		<td><%=bike.getModel()%></td>
		<td><%=bike.getBrand()%></td>
		<td><%=bike.getColor() %>
		<td><%=bike.getPrice()%></td>
		</tr>	
		<% } %>
		

	</table>
</body>
</html>