package com.facebook;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/mainss")
public class Mainss extends HttpServlet {
  @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String atm=req.getParameter("card");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthikeyadb", "root","Karthikeya@2803" );
		
		Statement pst=con.createStatement();
		
		ResultSet rs=pst.executeQuery("select * from student;");
		RequestDispatcher rd;
		int flag=0;
		User u=new User();
		while(rs.next()) {
			String datm=rs.getString("atm");
			if(datm.equals(atm)) {
				flag=1;
				u.setAtm(atm);
				u.setName(rs.getString("name"));
				u.setPhnumber(rs.getString("phnumber"));
				HttpSession s=req.getSession();
				s.setAttribute("user", u);
				resp.sendRedirect("tables.jsp");
			}
			
		}
		if(flag==0) {
			resp.setContentType("text/html");
			PrintWriter pw=resp.getWriter();
			pw.write("<h2> User not found </h2>");
//			rd=req.getRequestDispatcher("result.html");
//  			rd.include(req, resp);
		}
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
