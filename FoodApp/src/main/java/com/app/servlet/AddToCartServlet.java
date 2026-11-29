package com.app.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet{

	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws ServletException, IOException {

	        int id = Integer.parseInt(req.getParameter("id"));

	        HttpSession session = req.getSession();

	        List<Integer> cart = (List<Integer>) session.getAttribute("cart");

	        if(cart == null) {
	            cart = new ArrayList<>();
	        }

	        cart.add(id);

	        session.setAttribute("cart", cart);

	        res.sendRedirect("menu");
	    }
	
}
