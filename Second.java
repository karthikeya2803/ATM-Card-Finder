package com.facebook;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/second")
public class Second extends HttpServlet  {
       @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	   String user=req.getParameter("user");
    	 	PrintWriter pw=resp.getWriter();
    	 	pw.write("<h1>welcome back user : "+user+"</h1>");
    }   
}
