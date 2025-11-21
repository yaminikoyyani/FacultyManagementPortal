package com.Utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	public static Connection getConnection() {

		final String URL = "jdbc:mysql://localhost:3306/college_portal";
		final String USER = "root";
		final String PASS = "root";

		// Loading the driver
		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establishing the connection
			System.out.println("form connection class ");
			conn = DriverManager.getConnection(URL, USER, PASS);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return conn;

	}
}
