package com.nt.connectionfactory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

	private static Connection con = null;
	static {
		try {
			System.out.println("Connection Created......");
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account_db", "root", "root");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		  public static Connection getCon() {
		        return con;
		    }
		
	}

