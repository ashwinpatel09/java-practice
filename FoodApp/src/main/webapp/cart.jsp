<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
   <%@ page import="java.util.*, com.app.dao.FoodDAO, com.app.model.Food" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Your Cart</h2>

<%
List<Integer> cart = (List<Integer>) session.getAttribute("cart");

FoodDAO dao = new FoodDAO();
double total = 0;

if(cart != null && !cart.isEmpty()) {

    for(Integer id : cart) {
        Food f = dao.getFoodById(id);
        total += f.getPrice();
%>
        <p><%= f.getName() %> - ₹<%= f.getPrice() %></p>
<%
    }
%>

<h3>Total = ₹<%= total %></h3>

<br>
<a href="placeOrder">Place Order</a>

<%
} else {
%>
<p>Cart is empty</p>
<%
}
%>
</body>
</html>