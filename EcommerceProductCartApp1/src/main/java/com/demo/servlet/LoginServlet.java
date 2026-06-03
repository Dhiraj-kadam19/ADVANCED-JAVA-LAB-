package com.demo.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.demo.service.loginservice;
import com.demo.service.loginserviceimpl;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String uname=request.getParameter("user");
		
		String password=request.getParameter("uname");
		
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		loginservice lservise= new loginserviceimpl();
 		
		Myuser user=lservise.validateuser(uname,password);
		
		if(user!=null && user.getRole().equals("user")) {
			HttpSession session=request.getSession();
			session.setAttribute("user",user);
			
			RequestDispatcher rd = request.getRequestDispatcher("category");
			rd.forward(request, response);
		}
		else {
			out.println("Invalid Credentials, Please Re-Login!");
			RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
			rd.include(request, response);
		}
		
	
	}

}
