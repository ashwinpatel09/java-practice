package com.app.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;
import java.util.*;

import com.app.dao.DBConnection;
import com.app.model.User;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet{
	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws ServletException, IOException {

	        HttpSession session = req.getSession();

	        List<Integer> cart = (List<Integer>) session.getAttribute("cart");
	        User user = (User) session.getAttribute("user");

	        if(cart == null || user == null) {
	            res.sendRedirect("login.jsp");
	            return;
	        }

	        try {
	            Connection con = DBConnection.getConnection();

	            // 🔥 Start transaction
	            con.setAutoCommit(false);
	            
	            // Insert into orders table
	            String orderSql = "INSERT INTO orders(user_email, total) VALUES(?,?)";
	            PreparedStatement ps1 = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

	            ps1.setString(1, user.getEmail());
	            ps1.setDouble(2, 0); // total (can improve later)

	            ps1.executeUpdate();

	            // Get generated order id
	            ResultSet rs = ps1.getGeneratedKeys();
	            int orderId = 0;

	            if(rs.next()) {
	                orderId = rs.getInt(1);
	            }
	            
	            // Insert items
	            String itemSql = "INSERT INTO order_items(order_id, food_id) VALUES(?,?)";
	            PreparedStatement ps2 = con.prepareStatement(itemSql);

	            for(Integer foodId : cart) {
	                ps2.setInt(1, orderId);
	                ps2.setInt(2, foodId);
	                ps2.executeUpdate();
	            }

	            // ✅ Commit transaction
	            con.commit();
	            // Clear cart
	            session.removeAttribute("cart");

	            res.getWriter().println("Order Placed Successfully");

	        } catch(Exception e) {
	            e.printStackTrace();
	        }
	    }
}
