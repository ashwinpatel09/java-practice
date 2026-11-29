<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
  <%@ page import="java.util.*, com.app.model.Food" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Food Menu</h2>

<%
List<Food> list = (List<Food>) request.getAttribute("foodList");

if(list != null) {
    for(Food f : list) {
%>
        <p>
            <%= f.getName() %> - ₹<%= f.getPrice() %>
            <a href="addToCart?id=<%= f.getId() %>">Add to Cart</a>
        </p>
<%
    }
} else {
%>
    <p>No data found</p>
<%
}
%>

<br>
<a href="cart.jsp">Go to Cart</a>


</body>
</html>