package com.app.dao;

import java.sql.*;
import java.util.*;
import com.app.model.Food;

public class FoodDAO {

	 public List<Food> getAllFoodItems() {
	        List<Food> list = new ArrayList<>();

	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "SELECT * FROM food_items";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();

	            while(rs.next()) {
	                Food f = new Food();
	                f.setId(rs.getInt("id"));
	                f.setName(rs.getString("name"));
	                f.setPrice(rs.getDouble("price"));
	                list.add(f);
	            }

	        } catch(Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	
}
	 
	 public Food getFoodById(int id) {
		    Food f = null;

		    try {
		        Connection con = DBConnection.getConnection();
		        String sql = "SELECT * FROM food_items WHERE id=?";
		        PreparedStatement ps = con.prepareStatement(sql);
		        ps.setInt(1, id);

		        ResultSet rs = ps.executeQuery();

		        if(rs.next()) {
		            f = new Food();
		            f.setId(rs.getInt("id"));
		            f.setName(rs.getString("name"));
		            f.setPrice(rs.getDouble("price"));
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }

		    return f;
		}
}
