package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.Utility.DBConnection;

@WebServlet("/addStudent")
public class AddStudentcontroller extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
        System.out.println("hii heloo checking !!!");
		String name = request.getParameter("name");
		String roll = request.getParameter("roll_no");
		String dept = request.getParameter("department");
		String email = request.getParameter("email");

		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn
					.prepareStatement("insert into Student(name,roll_no,department,email)values(?,?,?,?)");
			ps.setString(1, name);
			ps.setString(2, roll);
			ps.setString(3, dept);
			ps.setString(4, email);
			ps.executeUpdate();
			response.sendRedirect("view_students.jsp");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
