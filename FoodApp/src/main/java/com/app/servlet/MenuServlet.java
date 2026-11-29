package com.app.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.*;

import com.app.dao.FoodDAO;
import com.app.model.Food;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws ServletException, IOException {

	        FoodDAO dao = new FoodDAO();
	        List<Food> list = dao.getAllFoodItems();

	        req.setAttribute("foodList", list);
	        req.getRequestDispatcher("menu.jsp").forward(req, res);
	
}
}
