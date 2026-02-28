package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@SuppressWarnings("serial")
@WebServlet("/fs")
public class FirstServlet_pro1 extends GenericServlet
{

	public void service(ServletRequest req,ServletResponse res) throws ServletException,IOException
	{
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		String user_name=req.getParameter("uname");
		String user_password=req.getParameter("upwd");//in html inside name what u write that name copy and past here
//		System.out.println("Username :"+user_name);
//		System.out.println("Userpassword :"+user_password);
		pw.println("<center><h1>");
		pw.println("<u> Data Retriving from index.html page</u><br><br>");
		pw.println("UserName :"+user_name+"<br><br>");
		pw.println("Password :"+user_password+"<br><br>");
		pw.println("</h1></center>");
		
//		pw.write("<b>User NAme:<b>"+user_name+"<br>");
		//pw.write("<b>PAss:<b>"+user_password);
	}

}
