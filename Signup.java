package com.facebook;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/signup")
public class Signup extends HttpServlet {
     @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	String phnumber=req.getParameter("mobile");
    	String name=req.getParameter("uname");
    	String password=req.getParameter("password");
    	String cpassword=req.getParameter("cpassword");
    	String atm=req.getParameter("atm");
    	RequestDispatcher rd;
    	if(password.equals(cpassword)) {
    		
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
	    		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthikeyadb","root","Karthikeya@2803");
	    		PreparedStatement pst=con.prepareStatement("insert into student values(?,?,?,?,?)");
	    		pst.setString(1, atm);
	    		pst.setString(2, phnumber);
	    		pst.setString(3, name);
	    		pst.setString(4, password);
	    		pst.setString(5, cpassword);
	    		int i=pst.executeUpdate();
	    		if(i!=0)
	    		{
	    			rd=req.getRequestDispatcher("login.html");
	    			rd.forward(req, resp);
	    		}

			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
    		
    	}
    	else {
    		PrintWriter pw=resp.getWriter();
    		pw.write("<h1>password didnot match");
    		rd=req.getRequestDispatcher("signup.html");
    		rd.include(req, resp);
    	}
    	
    }
}
