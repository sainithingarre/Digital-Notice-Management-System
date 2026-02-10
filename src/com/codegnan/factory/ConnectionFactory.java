package com.codegnan.factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
	static final String jdbcurl = "jdbc:mysql://localhost:3306/ADVANCEJAVA";
	static final String username ="root";
	static final String password ="N9t89N@mysqL";

	 public static Connection getConnection() {
	        Connection con = null;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection(jdbcurl, username, password);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return con;
	    }
	}


