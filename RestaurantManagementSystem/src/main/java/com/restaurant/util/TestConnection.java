package com.restaurant.util;


	import java.sql.Connection;
	import com.restaurant.util.DBConnection;

	public class TestConnection {

	    public static void main(String[] args) {

	        Connection con = DBConnection.getConnection();

	        if (con != null) {
	            System.out.println("MySQL Connection Successful!");
	        } else {
	            System.out.println("MySQL Connection Failed!");
	        }
	    }
	}

