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
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class Login extends HttpServlet{
	 protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
		 String name=request.getParameter("uname");
		 String password=request.getParameter("password");
		 System.out.println("Name : "+name);
		 System.out.println("Password : "+password);
		 RequestDispatcher rd;
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	 		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/karthikeyadb","root","Karthikeya@2803");
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery("select * from student");
            int flag=0;
            while(rs.next())
            {
            	String dname=rs.getString("name");
				String dpassword=rs.getString("password");
				if(dname.equals(name) && dpassword.equals(password)) {
					 flag=1;
					 rd=request.getRequestDispatcher("mainss.html");
					 rd.forward(request, response);
				}
            }
            if(flag==0) {
             response.setContentType("text/html");
   			 PrintWriter pw=response.getWriter();
   			 pw.write("<h2 style='background-color:red'> Invalid Username or Password </h2>");
   			 rd=request.getRequestDispatcher("login.html");
   			 rd.include(request, response);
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
